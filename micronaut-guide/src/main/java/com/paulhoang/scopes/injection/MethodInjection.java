package com.paulhoang.scopes.injection;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class MethodInjection {

    private Entity entity;

    public Entity getEntity() {
        return entity;
    }

    @Inject
    public void setEntity(Entity entity) {
        this.entity = entity;
    }
}
