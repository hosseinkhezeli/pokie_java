package com.dokie.pokie;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@OpenAPIDefinition(
        info = @Info(
                title = "My API",
                version = "v1",
                description = "Project description"
        )
)
@SpringBootApplication
public class PokieApplication {

    public static void main(String[] args) {
        SpringApplication.run(PokieApplication.class, args);
    }

}
