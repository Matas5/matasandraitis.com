package com.matasandraitis.backend.healthCheck;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.time.Instant;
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

    public List<HealthCheckEntity> findAllRecentData(Instant oldestNeededRecord) {
        return em
                .createQuery("select h from HealthCheckEntity h where h.timestamp > :oldestNeededRecord order by h.timestamp asc",
                        HealthCheckEntity.class)
                .setParameter("oldestNeededRecord", oldestNeededRecord)
                .getResultList();
    }

    @Transactional
    public boolean deleteAllHealthChecks() {
        try {
            em.createQuery("delete from HealthCheckEntity").executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
}
