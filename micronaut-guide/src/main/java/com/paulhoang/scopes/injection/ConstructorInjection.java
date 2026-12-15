package com.paulhoang.scopes.injection;

import jakarta.inject.Inject;
import jakarta.inject.Singleton;

@Singleton
public class ConstructorInjection {

    private final Entity entity;
    private NonManagedEntity entity2;

    @Inject
    public ConstructorInjection(Entity entity) {
        this.entity = entity;
    }

    public ConstructorInjection(Entity entity, NonManagedEntity entity2) {
        this.entity = entity;
        this.entity2 = entity2;
    }

    public Entity getEntity() {
        return entity;
    }

    public NonManagedEntity getEntity2() {
        return entity2;
    }
}
