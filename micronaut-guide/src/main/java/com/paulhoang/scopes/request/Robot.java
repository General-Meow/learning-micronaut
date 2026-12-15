package com.paulhoang.scopes.request;

import io.micronaut.context.annotation.Prototype;
import io.micronaut.core.annotation.NonNull;

import java.util.UUID;

@Prototype
public class Robot {

    @NonNull
    private final String serialNumber;

    public Robot() {
        this.serialNumber = UUID.randomUUID().toString();
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }
}
