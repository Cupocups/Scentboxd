package com.example.scentboxd.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    // ---------- Konstruktor ----------

    @Test
    void constructor_setsAllFieldsCorrectly() {
        User u = new User(1, "harun", "hash123", "harun@example.com");

        assertEquals(1, u.getId());
        assertEquals("harun", u.getUsername());
        assertEquals("hash123", u.getPasswordHash());
        assertEquals("harun@example.com", u.getEmail());
    }

    @Test
    void constructor_throws_whenIdNegative() {
        assertThrows(IllegalArgumentException.class,
                () -> new User(-1, "harun", "hash123", "harun@example.com"));
    }

    @Test
    void constructor_throws_whenUsernameInvalid() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new User(1, null, "hash123", "harun@example.com")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new User(1, "   ", "hash123", "harun@example.com"))
        );
    }

    @Test
    void constructor_throws_whenPasswordHashInvalid() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new User(1, "harun", null, "harun@example.com")),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new User(1, "harun", "   ", "harun@example.com"))
        );
    }

    @Test
    void constructor_throws_whenEmailInvalid() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new User(1, "harun", "hash123", null)),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new User(1, "harun", "hash123", "invalidMail"))
        );
    }

    // ---------- setId ----------

    @Test
    void setId_acceptsZeroOrPositive() {
        User u = new User(1, "harun", "hash", "harun@example.com");

        u.setId(0);
        assertEquals(0, u.getId());

        u.setId(55);
        assertEquals(55, u.getId());
    }

    @Test
    void setId_throws_whenNegative() {
        User u = new User(1, "harun", "hash", "harun@example.com");

        assertThrows(IllegalArgumentException.class, () -> u.setId(-10));
    }

    // ---------- setUsername ----------

    @Test
    void setUsername_trimsWhitespace() {
        User u = new User(1, "harun", "hash", "harun@example.com");

        u.setUsername("   Neo   ");
        assertEquals("Neo", u.getUsername());
    }

    @Test
    void setUsername_throws_whenNullOrBlank() {
        User u = new User(1, "harun", "hash", "harun@example.com");

        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> u.setUsername(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> u.setUsername("   "))
        );
    }

    // ---------- setPasswordHash ----------

    @Test
    void setPasswordHash_trimsWhitespace() {
        User u = new User(1, "harun", "hash", "harun@example.com");

        u.setPasswordHash("   abc123   ");
        assertEquals("abc123", u.getPasswordHash());
    }

    @Test
    void setPasswordHash_throws_whenNullOrBlank() {
        User u = new User(1, "harun", "hash", "harun@example.com");

        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> u.setPasswordHash(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> u.setPasswordHash(" "))
        );
    }

    // ---------- setEmail ----------

    @Test
    void setEmail_trimsWhitespace() {
        User u = new User(1, "harun", "hash", "harun@example.com");

        u.setEmail("   test@mail.com   ");
        assertEquals("test@mail.com", u.getEmail());
    }

    @Test
    void setEmail_throws_whenNullOrMissingAt() {
        User u = new User(1, "harun", "hash", "harun@example.com");

        assertAll(
                () -> assertThrows(IllegalArgumentException.class, () -> u.setEmail(null)),
                () -> assertThrows(IllegalArgumentException.class, () -> u.setEmail("nomail.com"))
        );
    }

    // ---------- toString ----------

    @Test
    void toString_returnsExpectedFormat() {
        User u = new User(1, "harun", "hash", "harun@example.com");

        assertEquals("harun (harun@example.com)", u.toString());
    }
}
