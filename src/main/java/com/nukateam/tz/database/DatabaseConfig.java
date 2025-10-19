package com.nukateam.tz.database;

import jakarta.persistence.EntityManagerFactory;
import org.hibernate.cfg.Environment;
import org.hibernate.jpa.HibernatePersistenceProvider;
import org.jetbrains.annotations.Nullable;

import java.util.HashMap;

public class DatabaseConfig {

    @Nullable
    private static EntityManagerFactory emf;

    public static void initialize() {
        try {
            var settings = new HashMap<String, Object>();

            settings.put(Environment.DRIVER, "org.postgresql.Driver");
            settings.put(Environment.URL, "jdbc:postgresql://localhost:5432/minecraft");
            settings.put(Environment.USER, "postgres");
            settings.put(Environment.PASS, "12qq21");
            settings.put(Environment.HBM2DDL_AUTO, "update");
            settings.put(Environment.SHOW_SQL, "true");
            settings.put("hibernate.bytecode.provider", "none");

            emf = new HibernatePersistenceProvider().createContainerEntityManagerFactory(new SimplePersistenceUnit("tz-unit", settings), settings);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static EntityManagerFactory getEntityManagerFactory() {
        return emf;
    }
}
