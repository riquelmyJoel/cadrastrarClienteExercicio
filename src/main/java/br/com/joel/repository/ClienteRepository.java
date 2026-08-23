package br.com.joel.repository;

import br.com.joel.entity.Cliente;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class ClienteRepository {

    private static final EntityManagerFactory FACTORY =
            Persistence.createEntityManagerFactory("projeto-clientes");

    public void salvar(Cliente cliente) {

        EntityManager entityManager = FACTORY.createEntityManager();

        try {

            entityManager.getTransaction().begin();

            entityManager.persist(cliente);

            entityManager.getTransaction().commit();

        } catch (Exception e) {

            if (entityManager.getTransaction().isActive()) {
                entityManager.getTransaction().rollback();
            }

            throw e;

        } finally {

            entityManager.close();
        }
    }
}