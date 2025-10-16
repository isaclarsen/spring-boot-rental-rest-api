package org.isaclarsen.jd24webservicefulkopingsuthyrningisaclarsen;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
TODO:
-Kolla om det behövs mer logik för dubbelbokning
-API nyckel
-Säkerställ att att sakerna som hyrs ut inte kan hyras ut till flera personer på samma gång. Det är viktigt
att kunna se vem som har hyrt en sak historiskt utifall det visar sig att den har blivit skadad.
 */

@SpringBootApplication
public class Jd24WebserviceFulkopingsuthyrningIsaclarsenApplication {

    public static void main(String[] args) {
        SpringApplication.run(Jd24WebserviceFulkopingsuthyrningIsaclarsenApplication.class, args);
    }

}
