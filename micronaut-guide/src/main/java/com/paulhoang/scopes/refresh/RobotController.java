package com.paulhoang.scopes.refresh;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

import java.util.Arrays;
import java.util.List;

@Controller("/refreshable")
public class RobotController {

    private RobotMother mother;
    private RobotFather father;

    public RobotController(RobotMother mother, RobotFather father) {
        this.mother = mother;
        this.father = father;
    }

    @Get
    public List<String> children(){
        return Arrays.asList(mother.getChild().getSerialNumber(), father.getChild().getSerialNumber());
    }
}
