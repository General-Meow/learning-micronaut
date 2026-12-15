package com.paulhoang;

import io.micronaut.context.annotation.Property;
import io.micronaut.core.type.Argument;
import io.micronaut.core.util.StringUtils;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import jakarta.inject.Inject;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Collections;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

@Property(name = "endpoints.refresh.enabled", value = StringUtils.TRUE) //
@Property(name = "endpoints.refresh.sensitive", value = StringUtils.FALSE) //
@MicronautTest
class RefreshRobotControllerTest {

    @Inject
    @Client("/")
    private HttpClient httpClient;

    @ValueSource(strings = {"/refreshable"})
    @ParameterizedTest
    void testSingleton(String paths) {
        HttpRequest<Object> request1 = HttpRequest.GET(paths);
        List<String> result1 = httpClient.toBlocking().retrieve(request1, Argument.listOf(String.class));

        assertEquals(2, result1.size());
        assertEquals(result1.get(0), result1.get(1));

        HttpRequest<Object> request2 = HttpRequest.GET(paths);
        List<String> result2 = httpClient.toBlocking().retrieve(request2, Argument.listOf(String.class));
        assertEquals(2, result2.size());
        assertEquals(result2.get(0), result2.get(1));

        assertEquals(result1.get(0), result2.get(0));

        //refresh the beans
        HttpRequest<Object> refreshRequest = HttpRequest.POST("refresh", Collections.singletonMap("force", "true"));
        httpClient.toBlocking().retrieve(refreshRequest);

        HttpRequest<Object> request3 = HttpRequest.GET(paths);
        List<String> result3 = httpClient.toBlocking().retrieve(request3, Argument.listOf(String.class));
        assertEquals(2, result2.size());
        assertEquals(result2.get(0), result2.get(1));

        assertNotEquals(result1.get(0), result3.get(0));

    }
}