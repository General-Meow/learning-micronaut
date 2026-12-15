package com.paulhoang.scopes.refresh;

import io.micronaut.core.annotation.NonNull;
import io.micronaut.http.HttpRequest;
import io.micronaut.runtime.context.scope.Refreshable;
import io.micronaut.runtime.http.scope.RequestAware;
import io.micronaut.runtime.http.scope.RequestScope;

import java.util.Objects;
import java.util.UUID;

@Refreshable
public class Robot {

    @NonNull
    private String serialNumber;

    public Robot() {
        this.serialNumber = UUID.randomUUID().toString();
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }
}
