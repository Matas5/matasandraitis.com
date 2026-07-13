package com.matasandraitis.backend.user;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository // class handles db access
public class UserRepository {

    @PersistenceContext
    private EntityManager em; // interactina su paciais entities

    @Transactional
    public void create(UserEntity user) {
        em.persist(user);
    }

    @Transactional
    public void deleteById(Long id) {
        UserEntity user = em.find(UserEntity.class, id);
        em.remove(user);
    }

    @Transactional
    public void update(UserEntity user) {
        em.merge(user);
    }

    //tuomet update darome service klasej, ten keiciame kaip veikia musu useriai, cia tik db access Later gal :p
    public UserEntity findById(Long id) {
        return em.find(UserEntity.class, id);
    }

    public List<UserEntity> findAll() {
        return em
                .createQuery("Select u from UserEntity u", UserEntity.class)
                .getResultList();
    }
}
