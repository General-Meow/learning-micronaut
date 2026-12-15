package com.paulhoang.scopes.injection;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class FieldInjection {

    @Inject
    private Entity entity;

    public Entity getEntity() {
        return entity;
    }
}
