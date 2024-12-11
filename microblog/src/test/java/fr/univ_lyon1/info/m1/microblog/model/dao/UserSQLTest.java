package fr.univ_lyon1.info.m1.microblog.model.dao;

import fr.univ_lyon1.info.m1.microblog.model.User;

import org.junit.jupiter.api.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.BeforeEach;

import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.util.ArrayList;

class UserSQLTest {

    private UserSQL mockDaoTest;

    @BeforeEach
    void setUp() {
        mockDaoTest = mock(UserSQL.class);
    }


    @Test
    void createUser() {
        String userTest = "userTest";
        String passwordTest = "passwordTest";

        User userMock = new User(userTest);

        when(mockDaoTest.createUser(userTest, passwordTest)).thenReturn(userMock);

        User resultUser = mockDaoTest.createUser(userTest, passwordTest);
        assertThat(resultUser, is(userMock));
        verify(mockDaoTest, times(1)).createUser(userTest, passwordTest);

    }

    @Test
    void getUserById() {
        String userTest = "userTest";

        User userMock = new User(userTest);
        when(mockDaoTest.getUserById(userTest)).thenReturn(userMock);
        User resultUser = mockDaoTest.getUserById(userTest);
        assertThat(resultUser, is(userMock));
        verify(mockDaoTest, times(1)).getUserById(userTest);
    }

    @Test
    void getUserByIdAndPassword() {
        String userTest = "userTest";
        String passwordTest = "passwordTest";

        User userMock = new User(userTest);
        when(mockDaoTest.getUserByIdAndPassword(userTest, passwordTest)).thenReturn(userMock);

        User resultUser = mockDaoTest.getUserByIdAndPassword(userTest, passwordTest);
        assertThat(resultUser, is(userMock));
        verify(mockDaoTest, times(1)).getUserByIdAndPassword(userTest, passwordTest);


    }

    @Test
    void getAllUsers() {
        String userTest = "userTest";
        String testUser2 = "userTest2";

        User userTest1 = new User(userTest);
        User userTest2 = new User(testUser2);
        ArrayList<User> userList = new ArrayList<>();
        userList.add(userTest1);
        userList.add(userTest2);

        when(mockDaoTest.getAllUsers()).thenReturn(userList);
        ArrayList<User> resultUsers = mockDaoTest.getAllUsers();

        assertThat(resultUsers.size(), is(2));
        assertThat(resultUsers.get(0), is(userTest1));
        assertThat(resultUsers.get(1), is(userTest2));
        verify(mockDaoTest, times(1)).getAllUsers();

    }

    @Test
    void deleteUserById() {
        String userTest = "userTest";
        User userTest1 = new User(userTest);
        doNothing().when(mockDaoTest).deleteUserById(userTest);
        mockDaoTest.deleteUserById(userTest);
        verify(mockDaoTest, times(1)).deleteUserById(userTest);
    }
}
