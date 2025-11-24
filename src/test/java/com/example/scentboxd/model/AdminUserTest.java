package com.example.scentboxd.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AdminUserTest {

    @Test
    void normalUser_cannotEditPerfumes() {
        User user = new User("alice", "hashedPw123", "alice@example.com");

        assertFalse(user.canEditPerfumes(),
                "Normale User sollten keine Parfums bearbeiten dürfen");
    }

    @Test
    void adminUser_canEditPerfumes() {
        AdminUser admin = new AdminUser("admin", "hashedPw123", "admin@example.com");

        assertTrue(admin.canEditPerfumes(),
                "AdminUser sollte Parfums bearbeiten dürfen");
    }

    @Test
    void adminUser_getDisplayName_hasAdminPrefix() {
        AdminUser admin = new AdminUser("admin", "hashedPw123", "admin@example.com");

        String displayName = admin.getDisplayName();

        assertEquals("[ADMIN] admin", displayName,
                "Admin-DisplayName sollte [ADMIN] + Username sein");
    }

    @Test
    void normalUser_getDisplayName_isUsername() {
        User user = new User("alice", "hashedPw123", "alice@example.com");

        String displayName = user.getDisplayName();

        assertEquals("alice", displayName,
                "DisplayName eines normalen Users sollte der Username sein");
    }

    @Test
    void polymorphism_userReferenceToAdmin_stillBehavesLikeAdmin() {
        User adminAsUser = new AdminUser("boss", "hashedPw123", "boss@example.com");

        assertTrue(adminAsUser.canEditPerfumes(),
                "Auch als User-Referenz muss Admin bearbeiten dürfen");

        assertEquals("[ADMIN] boss", adminAsUser.getDisplayName(),
                "getDisplayName() muss zur Laufzeit die Admin-Variante aufrufen");
    }

    @Test
    void adminConstructorWithId_setsIdCorrectly() {
        AdminUser admin = new AdminUser(42, "admin", "hash", "admin@example.com");

        assertEquals(42, admin.getId(), "AdminUser mit ID-Konstruktor soll die ID übernehmen");
        assertEquals("[ADMIN] admin", admin.getDisplayName());
    }
}