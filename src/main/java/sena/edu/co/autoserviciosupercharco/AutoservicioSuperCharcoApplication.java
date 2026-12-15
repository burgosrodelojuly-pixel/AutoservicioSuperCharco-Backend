package sena.edu.co.autoserviciosupercharco;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
    "sena.edu.co.autoserviciosupercharco",
    "controller",
    "service",
    "repository",
    "model"
})
public class AutoservicioSuperCharcoApplication {

    public static void main(String[] args) {
        SpringApplication.run(AutoservicioSuperCharcoApplication.class, args);
    }

}