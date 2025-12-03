package com.gwyne.StudentEval.security;

public enum Role {
    STUDENT("STUDENT"),
    PROFESSOR("PROFESSOR"),
    ADMIN("ADMIN");

    private final String ROLE_STRING;

    Role(String role) {
        this.ROLE_STRING = role;
    }

    @Override
    public String toString() {
        return this.ROLE_STRING;
    }
}
