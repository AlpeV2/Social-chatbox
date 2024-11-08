package fr.univ_lyon1.info.m1.microblog.model.dao;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represent the MessageDataDao.
 */
public class MessageDataDao {

    private ArrayList<MessageData> messageData = new ArrayList<>();

    public MessageDataDao(ArrayList<Message> messages) {
        this.readJson(messages);
    }

    public void readJson (ArrayList<Message> messages){
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("messageData.json")) {
            if (inputStream == null) {
                System.err.println("File messageData.json not found");
                return;
            }
            JsonNode arrayNode = mapper.readTree(inputStream);
            for (JsonNode rootNode : arrayNode) {
                String idUser = rootNode.path("idUser").asText();
                int idMessage = rootNode.path("idMessage").asInt();
                boolean isBookmarked = rootNode.path("isBookmarked").asBoolean();
                int score = rootNode.path("score").asInt();
                messageData.add(new MessageData(findMessageById(messages,idMessage),idUser,isBookmarked,score));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public Message findMessageById (ArrayList<Message> messages, int idMess){
        for (Message message : messages) {
            if (message.getIdMessage() == idMess) {
                return message;
            }
        }
        return null;
    }

    /**
     * Add the message on the DAO.
     * param message the message
     */
    public void createMessageData(final Message message, final String userId) {
        MessageData messageD = new MessageData(message, userId);
        messageData.add(messageD);
        addMessageDataJson(messageD);
    }

    public void addMessageDataJson (MessageData messageD) {
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode newMessageJson = mapper.createObjectNode();
        newMessageJson.put("idUser", messageD.getUserId());
        newMessageJson.put("idMessage", messageD.getMessage().getIdMessage());
        newMessageJson.put("isBookmarked", 0);
        newMessageJson.put("score", -1);
        writeJson(newMessageJson);
    }

    public void writeJson(JsonNode newMessageJson) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            JsonNode rootNode = mapper.readTree(new File("src/main/resources/messageData.json"));
            if (rootNode.isArray()) {
                ArrayNode arrayNode = (ArrayNode) rootNode;
                arrayNode.add(newMessageJson);
                mapper.enable(SerializationFeature.INDENT_OUTPUT);
                mapper.writeValue(new File("src/main/resources/messageData.json"), arrayNode);
            } else {
                System.err.println("error");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Get the message for the userID.
     * return the message for user
     */
    public List<MessageData> getMessageDataForUser(final String id) {
        List<MessageData> userMessages = new ArrayList<>();
        for (MessageData data : messageData) {
            if (data.getUserId().equals(id)) {
                userMessages.add(data);
            }
        }
        return userMessages;
    }

    /**
     * return one message.
     */
    public Optional<MessageData> getOneMessageData(final Message message,
                                                   final String userId) {
        return messageData.stream()
                .filter(data -> data.getUserId().equals(userId)  && data.getMessage() == message)
                .findFirst();
    }

    public void  setBookmarked (MessageData md, final boolean bookmarked){
        ObjectMapper mapper = new ObjectMapper();
        File jsonFile = new File("src/main/resources/messageData.json");

        try {
            // Lire le fichier JSON existant
            JsonNode rootNode = mapper.readTree(jsonFile);

            if (rootNode.isArray()) {
                ArrayNode arrayNode = (ArrayNode) rootNode;
                boolean found = false;

                // Parcourir les éléments du fichier JSON pour trouver le bon message
                for (JsonNode node : arrayNode) {
                    String idUser = node.path("idUser").asText();
                    int idMessage = node.path("idMessage").asInt();

                    // Vérifier si cet élément correspond à notre `MessageData`
                    if (idUser.equals(md.getUserId()) && idMessage == md.getMessage().getIdMessage()) {
                        ((ObjectNode) node).put("isBookmarked", bookmarked);
                        found = true;
                        break;
                    }
                }

                if (found) {
                    // Sauvegarder les modifications dans le fichier JSON
                    mapper.enable(SerializationFeature.INDENT_OUTPUT);
                    mapper.writeValue(jsonFile, arrayNode);
                    System.out.println("Le champ isBookmarked a été mis à jour.");
                } else {
                    System.err.println("MessageData non trouvé pour mise à jour.");
                }
            } else {
                System.err.println("Le fichier JSON n'est pas au format attendu.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
