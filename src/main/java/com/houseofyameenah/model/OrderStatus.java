package com.houseofyameenah.model;

public enum OrderStatus {
    QUEUED("Queued"),
    IN_PROGRESS("In progress"),
    PACKAGED("Packaged"),
    ON_HOLD("On hold"),
    DELIVERED("Delivered");

    private final String label;

    OrderStatus(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
