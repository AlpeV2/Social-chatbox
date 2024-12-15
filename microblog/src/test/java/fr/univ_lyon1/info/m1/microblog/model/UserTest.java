package fr.univ_lyon1.info.m1.microblog.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * The class of test for User.
 */
class UserTest {

    private User userTest = new User("userTest");

    /**
     * test if the hashcode return the right code.
     */
    @Test
    void testHashCode() {
        assertEquals(userTest.hashCode(), "userTest".hashCode());
        assertNotEquals(3606498, userTest.hashCode());
    }

    /**
     * set multiples users, and verify if they are equals.
     */
    @Test
    void testEquals() {
        User userTest2 = new User("userTest");
        User userTest3 = new User("userTest2");
        User userTest4 = new User(null);
        User userTest5 = new User(null);
        String testString = "test";
        assertTrue(userTest.equals(userTest2));
        assertTrue(userTest2.equals(userTest));
        assertTrue(userTest4.equals(userTest5));

        assertFalse(userTest.equals(testString));
        assertFalse(userTest.equals(userTest3));
        assertFalse(userTest.equals(null));
        assertFalse(userTest4.equals(userTest));
    }

    /**
     * get the id of the user, and verify if is the right id.
     */
    @Test
    void getId() {
        assertEquals("userTest", userTest.getId());
        assertNotEquals("pas", userTest.getId());
    }

    @Test
    void sortMessages() {
    }

    /**
     * set the id of the user and verify if is right id.
     */
    @Test
    void setId() {
        userTest.setId("userTest2");
        assertEquals("userTest2", userTest.getId());
    }
}
