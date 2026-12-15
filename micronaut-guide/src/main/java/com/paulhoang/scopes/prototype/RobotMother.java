package com.paulhoang.scopes.prototype;

import jakarta.inject.Singleton;

@Singleton
public class RobotMother {

    private Robot child;

    public RobotMother(Robot child) {
        this.child = child;
    }

    public Robot getChild() {
        return child;
    }
}
