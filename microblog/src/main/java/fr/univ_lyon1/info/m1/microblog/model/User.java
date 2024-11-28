package fr.univ_lyon1.info.m1.microblog.model;

import fr.univ_lyon1.info.m1.microblog.model.strategy.SortingDate;
import fr.univ_lyon1.info.m1.microblog.model.strategy.SortingStrategy;

import java.util.List;

/**
 * User of the application.
 */
public class User {
    /**
     * The id.
     */
    private String id;

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        User other = (User) obj;
        if (id == null) {
            if (other.id != null) {
                return false;
            }
        } else if (!id.equals(other.id)) {
            return false;
        }
        return true;
    }

    /**
     * Default constructor for User.
     *
     * @param ide must be a unique identifier.
     */
    public User(final String ide) {
        this.id = ide;
    }

    /**
     * The get of id.
     *
     * @return the id
     */
    public String getId() {
        return id;
    }


    /**
     * Sort the list of messages for the user.
     */
    public List<MessageData> sortMessages(final List<MessageData> messageDataList,
                                          final List<Message> messageList,
                                          final SortingStrategy sortingStrategy) {
        /*new BookmarkScoring().computeScores(messageDataList, messageList);
        return messageDataList.stream().sorted(MessageData::compare).collect(Collectors.toList())
                .reversed();*/
        return sortingStrategy.sortMessages(messageDataList, messageList);
    }

    /**
     * The set of id.
     *
     * @param ide the id of user
     */
    public void setId(final String ide) {
        this.id = ide;
    }
}
