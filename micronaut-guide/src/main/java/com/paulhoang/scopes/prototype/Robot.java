package com.paulhoang.scopes.prototype;

import io.micronaut.context.annotation.Prototype;
import io.micronaut.core.annotation.NonNull;
import io.micronaut.http.HttpRequest;
import io.micronaut.runtime.http.scope.RequestAware;
import io.micronaut.runtime.http.scope.RequestScope;
import jakarta.inject.Singleton;

import java.util.Objects;
import java.util.UUID;

@RequestScope
public class Robot implements RequestAware {

    @NonNull
    private String serialNumber;

    @NonNull
    @Override
    public void setRequest(HttpRequest<?> request) {
        this.serialNumber = Objects.requireNonNull(request.getHeaders().get("UUID"));
    }

    public String getSerialNumber() {
        return this.serialNumber;
    }
}
