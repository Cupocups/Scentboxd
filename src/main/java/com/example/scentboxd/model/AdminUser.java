package com.example.scentboxd.model;

public class AdminUser extends User {

    public AdminUser(int id, String username, String passwordHash, String email) {
        super(id, username, passwordHash, email);
    }

    public AdminUser(String username, String passwordHash, String email) {
        super(username, passwordHash, email);
    }

    /**
     * Anzeige in der UI überschreiben.
     */
    @Override
    public boolean canEditPerfumes() {
        return true;
    }

    @Override
    public String getDisplayName() {
        return "[ADMIN] " + super.getDisplayName();
    }
}