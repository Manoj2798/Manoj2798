package com.techninja.projects.module1Introduction;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Arrays;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

    private PaymentService paymentService;

    @Autowired
    private ApplicationContext applicationContext;

    @Autowired
    public Module1IntroductionApplication(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

	public static void main(String[] args) {
		ConfigurableApplicationContext context =
                SpringApplication.run(Module1IntroductionApplication.class, args);

        context.getBeanDefinitionNames();

        // This is a perfect example of a tightly coupled system
        // here if we want to use another impl of PaymentService then we need to make changes here and re-compile the code.
        /*
            PaymentService paymentService = new PaymentService();
            paymentService.pay();
        */
	}

    @Override
    public void run(String... args) throws Exception {

        System.out.println("Starting Application...");
        paymentService.pay();
    }

    @PostConstruct
    public void check() {
        String[] beanNames = applicationContext.getBeanNamesForType(PaymentService.class);
        System.out.println("Got: " + Arrays.toString(beanNames));
    }
}
