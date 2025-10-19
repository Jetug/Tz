package com.nukateam.tz.database;

import org.hibernate.Session;
import org.hibernate.Transaction;
import jakarta.persistence.EntityManagerFactory;
import java.util.UUID;

public class MessageRepository {
    private final EntityManagerFactory entityManagerFactory;

    public MessageRepository(EntityManagerFactory entityManagerFactory) {
        this.entityManagerFactory = entityManagerFactory;
    }

    public void saveMessage(UUID playerUuid, String text) {
        try (var session = entityManagerFactory.unwrap(Session.class)) {
            Transaction transaction = session.beginTransaction();
            try {
                var message = new MessageEntity(playerUuid, text);
                session.persist(message);
                transaction.commit();
            } catch (Exception e) {
                transaction.rollback();
                throw e;
            }
        }
    }
}