package fr.univ_lyon1.info.m1.microblog.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class UserTest {

    private User userTest = new User("test");

    @Test
    void testHashCode() {
        assertEquals(userTest.hashCode(), "test".hashCode());
        assertNotEquals(3606498, userTest.hashCode());
    }

    @Test
    void testEquals() {

        User userTest2 = new User("test");
        User userTest3 = new User("test2");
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

    @Test
    void getId() {
        assertEquals("test", userTest.getId());
        assertNotEquals("pas", userTest.getId());
    }

    @Test
    void sortMessages() {
    }

    @Test
    void setId() {
        userTest.setId("test2");
        assertEquals("test2", userTest.getId());
    }
}
