package com.paulhoang.configuration;

import io.micronaut.context.ApplicationContext;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConfigurationControllerTest {


    @Test
    void getConfigurationTest() {

        Map<String, Object> items = new HashMap<>();
        items.put("features.payment.endpoint", "visa-dev");
        items.put("features.payment.currency", "USD");
        items.put("features.payment.refunds", "DISABLED");

        ApplicationContext ctx = ApplicationContext.run(items); //
        PaymentConfiguration config = ctx.getBean(PaymentConfiguration.class);
        assertEquals("visa-dev", config.getEndpoint());
        assertEquals("USD", config.getCurrency());
        assertEquals("DISABLED", config.getRefunds());

        ctx.close();
    }
}