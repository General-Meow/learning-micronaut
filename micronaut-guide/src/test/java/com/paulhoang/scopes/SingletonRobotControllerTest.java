package com.paulhoang.scopes;

import io.micronaut.core.type.Argument;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@MicronautTest
class SingletonRobotControllerTest {

    @Inject
    @Client("/")
    private HttpClient httpClient;

    @ValueSource(strings = {"/singleton"})
    @ParameterizedTest
    void testSingleton(String paths) {
        HttpRequest<String> request = HttpRequest.GET(paths);
        List<String> result = httpClient.toBlocking().retrieve(request, Argument.listOf(String.class));

        assertEquals(2, result.size());
        assertEquals(result.get(0), result.get(1));
    }
}