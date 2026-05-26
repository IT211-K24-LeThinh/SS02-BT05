package com.re.ss02bt05.entity;

import com.fasterxml.jackson.annotation.JsonValue;

public enum WishStatus {
    GRANTED("granted"),
    REJECTED("rejected");

    private final String value;

    WishStatus(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
