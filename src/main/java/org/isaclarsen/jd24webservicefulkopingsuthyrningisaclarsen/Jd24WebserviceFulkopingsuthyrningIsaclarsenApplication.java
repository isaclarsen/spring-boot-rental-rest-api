package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.UserDetailsServiceAutoConfiguration;

/*
TODO:
-Kolla om det behövs mer logik för dubbelbokning
-API nyckel
-Säkerställ att att sakerna som hyrs ut inte kan hyras ut till flera personer på samma gång. Det är viktigt
att kunna se vem som har hyrt en sak historiskt utifall det visar sig att den har blivit skadad.
 */

@SpringBootApplication(exclude = {SecurityAutoConfiguration.class, UserDetailsServiceAutoConfiguration.class})
//Authentication swagger för att kunna göra anrop i docs.
@SecurityScheme(
        name = "apiKeyAuth",
        type = SecuritySchemeType.APIKEY,
        in = SecuritySchemeIn.HEADER,
        paramName = "API_KEY"
)
@OpenAPIDefinition(
        info = @Info(title = "Fulköpings Uthyrning API", version = "v1"),
        security = @SecurityRequirement(name = "apiKeyAuth")
)
public class Jd24WebserviceFulkopingsuthyrningIsaclarsenApplication {

    public static void main(String[] args) {
        SpringApplication.run(Jd24WebserviceFulkopingsuthyrningIsaclarsenApplication.class, args);
    }

}
