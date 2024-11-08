package fr.univ_lyon1.info.m1.microblog.model.dao;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import fr.univ_lyon1.info.m1.microblog.model.Message;

import java.io.*;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/**
 * Represent the MessageDao.
 */
public class MessageDao {

    private ArrayList<Message> messages = new ArrayList<>();

    public MessageDao() throws IOException {
        this.readJson();
    }

    public void readJson() {
        ObjectMapper mapper = new ObjectMapper();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEE MMM dd HH:mm:ss zzz yyyy", Locale.ENGLISH);
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("message.json")) {
            if (inputStream == null) {
                System.err.println("FIle message.json not found");
                return;
            }

            JsonNode arrayNode = mapper.readTree(inputStream);
            for (JsonNode rootNode : arrayNode) {
                String content = rootNode.path("content").asText();
                String idUser = rootNode.path("idUser").asText();
                String date = rootNode.path("date").asText();
                int idMessage = rootNode.path("idMessage").asInt();

                ZonedDateTime zonedDateTime = ZonedDateTime.parse(date, formatter);
                Date parsedDate = Date.from(zonedDateTime.toInstant());

                messages.add(new Message(content, idUser, parsedDate, idMessage));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Create the message with content for the user.
     */
    public Message createMessage(final String content, final String user) {
        Message message = new Message(content, user, this.getNextId());
        messages.add(message);
        addMessageJson(message);
        return message;
    }

    public void addMessageJson (Message message) {
        ObjectMapper mapper = new ObjectMapper();
        ObjectNode newMessageJson = mapper.createObjectNode();
        newMessageJson.put("content", message.getContent());
        newMessageJson.put("idUser", message.getIdUser());
        newMessageJson.put("date", message.getDate().toString());
        newMessageJson.put("idMessage", message.getIdMessage());
        writeJson(newMessageJson);
    }

    public void writeJson(JsonNode newMessageJson) {
        ObjectMapper mapper = new ObjectMapper();
        try {
            JsonNode rootNode = mapper.readTree(new File("src/main/resources/message.json"));
            if (rootNode.isArray()) {
                ArrayNode arrayNode = (ArrayNode) rootNode;
                arrayNode.add(newMessageJson);
                mapper.enable(SerializationFeature.INDENT_OUTPUT);
                mapper.writeValue(new File("src/main/resources/message.json"), arrayNode);
            } else {
                System.err.println("error");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int getNextId() {
        int maxId = 0;
        for (Message message : messages) {
            if (message.getIdMessage() > maxId) {
                maxId = message.getIdMessage();
            }
        }
        return maxId + 1;
    }

    public ArrayList<Message> getAllMessages() {
        return messages;
    }
}
