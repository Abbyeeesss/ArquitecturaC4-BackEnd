
package com.tuempresa.consultas.integration.ant;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Component;

import java.util.concurrent.Callable;

@Component
public class ResiliencyManager {

    @CircuitBreaker(name = "antService")
    public <T> T ejecutar(Callable<T> callable) throws Exception {
        return callable.call();
    }
}
