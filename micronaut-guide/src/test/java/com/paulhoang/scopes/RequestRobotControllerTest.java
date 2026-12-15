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
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

@MicronautTest
class RequestRobotControllerTest {

    @Inject
    @Client("/")
    private HttpClient httpClient;

    @ValueSource(strings = {"/request"})
    @ParameterizedTest
    void testSingleton(String paths) {
        HttpRequest<Object> request1 = HttpRequest.GET(paths).header("UUID", UUID.randomUUID().toString());
        List<String> result1 = httpClient.toBlocking().retrieve(request1, Argument.listOf(String.class));

        assertEquals(2, result1.size());
        assertEquals(result1.get(0), result1.get(1));

        HttpRequest<Object> request2 = HttpRequest.GET(paths).header("UUID", UUID.randomUUID().toString());
        List<String> result2 = httpClient.toBlocking().retrieve(request2, Argument.listOf(String.class));
        assertEquals(2, result2.size());
        assertEquals(result2.get(0), result2.get(1));

        assertNotEquals(result1.get(0), result2.get(0));

    }
}