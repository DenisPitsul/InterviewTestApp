package org.example.api.emun;

public enum Role {
    SUPERVISOR("supervisor"), ADMIN("admin"), USER("user");

    private final String value;

    private Role(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
