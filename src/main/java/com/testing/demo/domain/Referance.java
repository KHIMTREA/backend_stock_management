package com.testing.demo.domain;

public enum Referance {
    PO("In"),
    SO("Out"),
    ADJUST("Adjust");

    private final String displayName; // field to store the string

    // constructor
    Referance(String displayName) {
        this.displayName = displayName;
    }

    // getter
    public String getDisplayName() {
        return displayName;
    }
}
