package com.paulhoang.configuration;

import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;

@Controller("/configuration")
public class ConfigurationController {

    final PaymentConfiguration paymentConfiguration;

    public ConfigurationController(PaymentConfiguration paymentConfiguration) {
        this.paymentConfiguration = paymentConfiguration;
    }

    @Get
    public PaymentConfiguration getConfiguration() {
        return paymentConfiguration;
    }

}
