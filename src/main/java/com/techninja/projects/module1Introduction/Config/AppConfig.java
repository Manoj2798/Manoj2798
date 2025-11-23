package com.techninja.projects.module1Introduction.Config;

import com.techninja.projects.module1Introduction.PaymentService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean("myPaymentService")
    public PaymentService paymentService() {
        return new PaymentService();
    }
}
