package com.techninja.projects.module1Introduction;

import org.springframework.stereotype.Component;

//@Component is a stereotype annotation which tells that the class or any component annotated with this
//annotation is being managed by Spring IOC from now on.
//Annotations are nothing but extra metadata or information to tell the Compiler.
@Component
public class PaymentService {

    void pay() {
        System.out.println("Paying...");
    }
}
