package swtp.dbpractice.model.dbaccess;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import swtp.dbpractice.model.User;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Collection;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class DBAccessTest {
    @Autowired
    private DBAccess dbAccess;

    private static int createdUserId;

    @BeforeAll
    static void initDB(@Autowired DataSource dataSource) throws SQLException{
        try (Connection con = dataSource.getConnection()){
            Statement stmt = con.createStatement();
            stmt.executeUpdate("DELETE FROM bids");
            stmt.executeUpdate("DELETE FROM offers");
            stmt.executeUpdate("DELETE FROM users");
        }
    }
    @AfterAll
    static void clearDB(@Autowired DataSource dataSource) throws SQLException{
        try (Connection connection = dataSource.getConnection()){
            Statement stmt = connection.createStatement();
            stmt.executeUpdate("DELETE FROM bids");
            stmt.executeUpdate("DELETE FROM offers");
            stmt.executeUpdate("DELETE FROM users");

        }
    }


    @Test
    @Order(1)
    void createUser() {
        User user = dbAccess.createUser("Khaled","8642","Khaled@test.de");
        assertEquals("Khaled",user.getUsername());
        assertEquals("Khaled@test.de",user.getEmail());
        assertNotNull(dbAccess.findUserById(user.getUserid()));
        createdUserId = user.getUserid();
    }

    @Test
    @Order(2)
    void findUserById() {
        User user = dbAccess.findUserById(createdUserId);
        assertNotNull(user);
        assertEquals("Khaled", user.getUsername());
        assertEquals("Khaled@test.de", user.getEmail());

        assertNull(dbAccess.findUserById(-1));
    }

    @Test
    @Order(3)
    void getAllUsers() {
        Collection<User> users = dbAccess.getAllUsers();
        assertNotNull(users);
        assertFalse(users.isEmpty());
        assertTrue(users.stream().anyMatch(u -> u.getUsername().equals("Khaled")));
    }

    @Test
    @Order(4)
    void findUserByUsername() {
        User user = dbAccess.findUserByUsername("Khaled");
        assertNotNull(user);
        assertEquals("Khaled", user.getUsername());
        assertEquals("Khaled@test.de", user.getEmail());

        assertNull(dbAccess.findUserByUsername("nonExistentUser"));
    }

    @Test
    @Order(5)
    void findUserByNameAndPassword() {
        User user = dbAccess.findUserByNameAndPassword("Khaled", "8642");
        assertNotNull(user);
        assertEquals("Khaled", user.getUsername());

        assertNull(dbAccess.findUserByNameAndPassword("Khaled", "wrongPassword"));
        assertNull(dbAccess.findUserByNameAndPassword("nonExistentUser", "8642"));
    }

    @Test
    @Order(6)
    void deleteUser() {
        dbAccess.deleteUser(createdUserId);
        assertNull(dbAccess.findUserById(createdUserId));
    }
}