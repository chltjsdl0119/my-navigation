package com.seungwonnavi;

public record Location(
        double latitude,
        double longitude
) {

    public String toCommaString() {
        return longitude + "," + latitude;
    }
}
