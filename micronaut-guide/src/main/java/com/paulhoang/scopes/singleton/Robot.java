package com.paulhoang.scopes.singleton;

import io.micronaut.core.annotation.NonNull;
import jakarta.inject.Singleton;

import java.util.UUID;

@Singleton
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
