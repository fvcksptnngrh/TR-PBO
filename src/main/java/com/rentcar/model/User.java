package com.rentcar.model;
public record User(int id, String username, String password, String nama, String role) {
    public boolean isAdmin() { return "ADMIN".equals(role); }
    @Override public String toString() { return nama + " (" + role + ")"; }
}
