package com.testing.demo.domain;

public enum MovementType {

    //enum constant
    IN("In"),
    OUT("Out"),
    ADJUST("Adjust");

    private final String displayName; // field to store the string

    // constructor
    MovementType(String displayName) {
        this.displayName = displayName;
    }

    // getter
    public String getDisplayName() {
        return displayName;
    }
}
