package com.matasandraitis.backend.healthCheck;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class HealthCheckRepository {

    @PersistenceContext
    private EntityManager em;

    @Transactional
    public boolean databaseHealthCheck(){
        System.out.println("Got to database health check 3");
        if(em.createQuery("Select 1").getSingleResult() != null){
            return true;
        }
        return false;
    }

    @Transactional
    public void create(HealthCheckEntity healthCheckEntity) {
        em.persist(healthCheckEntity);
    }

    public List<HealthCheckEntity> findAll() {
        return em
                .createQuery("select h from HealthCheckEntity h", HealthCheckEntity.class)
                .getResultList();
    }
}
