package com.paulhoang.controllers;

import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Produces;

@Controller("/cors")
public class CorsController {

    //Used by the static html file that attempts to get data from this endpoint
    @Get
    @Produces(MediaType.TEXT_PLAIN)
    String cors() {
        return "CORS is enabled!";
    }
}
