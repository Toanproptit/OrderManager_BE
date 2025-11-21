package org.example.table;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EnvConfig {

    static {
        Dotenv dotenv = Dotenv.load();

        String user = dotenv.get("DB_USERNAME");
        String pass = dotenv.get("DB_PASSWORD");

        System.setProperty("DB_USERNAME", user);
        System.setProperty("DB_PASSWORD", pass);

        System.out.println("DEBUG DB_USERNAME = " + user);
        System.out.println("DEBUG DB_PASSWORD = " + pass);
    }
}
