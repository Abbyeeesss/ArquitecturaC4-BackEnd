
package com.tuempresa.consultas;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class ConsultaSriApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConsultaSriApplication.class, args);
    }
}
