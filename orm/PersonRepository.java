package com.example.orm;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.transaction.Transactional;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class PersonRepository {

    @PersistenceContext
    private final EntityManager entityManager;


    public List<Person> getPersonsByCity(String city) {
        String jpql = "SELECT p FROM Person p WHERE p.cityOfLiving = :city";
        TypedQuery<Person> query = entityManager.createQuery(jpql, Person.class);
        query.setParameter("city", city);
        return query.getResultList();
    }


    @Transactional
    public Person save(Person person) {
        if (person.getId() == null) {
            entityManager.persist(person);
            return person;
        } else {
            return entityManager.merge(person);
        }
    }


    public Person findById(Long id) {
        return entityManager.find(Person.class, id);
    }


    public List<Person> findAll() {
        TypedQuery<Person> query = entityManager.createQuery("SELECT p FROM Person p", Person.class);
        return query.getResultList();
    }


    @Transactional
    public void deleteById(Long id) {
        Person person = findById(id);
        if (person != null) {
            entityManager.remove(person);
        }
    }


    @Transactional
    public void deleteAll() {
        entityManager.createQuery("DELETE FROM Person").executeUpdate();
    }
}