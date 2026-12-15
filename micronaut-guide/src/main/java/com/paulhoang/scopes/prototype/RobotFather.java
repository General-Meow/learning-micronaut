package com.paulhoang.scopes.prototype;

import jakarta.inject.Singleton;

@Singleton
public class RobotFather {

    private Robot child;

    public RobotFather(Robot child) {
        this.child = child;
    }

    public Robot getChild() {
        return child;
    }
}
