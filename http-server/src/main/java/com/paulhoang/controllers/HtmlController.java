package com.paulhoang.controllers;

import io.micronaut.http.HttpRequest;
import io.micronaut.http.HttpResponse;
import io.micronaut.http.MediaType;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Produces;
import io.micronaut.views.ModelAndView;

import java.util.Collections;
import java.util.Map;

@Controller("/html-controller")
public class HtmlController {

    @Get
    @Produces({MediaType.TEXT_HTML, MediaType.APPLICATION_JSON})
    HttpResponse<?> index(HttpRequest<?> request) {
        Map<String, Object> model = Collections.singletonMap("message", "Hello World!");
        Object body = null;
        if(request.getHeaders().accept().stream()
                .anyMatch(it -> it.getName().contains(MediaType.TEXT_HTML_TYPE))) {
            body = new ModelAndView<>("message.html", model);
        } else {
            body = model;
        }
        return HttpResponse.ok(body);

    }
}
