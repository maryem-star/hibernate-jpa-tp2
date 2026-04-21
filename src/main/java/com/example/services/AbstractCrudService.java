package com.example.services;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.List;

public abstract class AbstractCrudService<T> {
    protected static EntityManagerFactory emf = Persistence.createEntityManagerFactory("hibernate-demo");
    protected Class<T> clazz;

    public AbstractCrudService(Class<T> clazz) {
        this.clazz = clazz;
    }

    public void save(T o) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(o);
        em.getTransaction().commit();
        em.close();
    }

    public void update(T o) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.merge(o);
        em.getTransaction().commit();
        em.close();
    }

    public void delete(T o) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.remove(em.merge(o));
        em.getTransaction().commit();
        em.close();
    }

    public T findById(Long id) {
        EntityManager em = emf.createEntityManager();
        T o = em.find(clazz, id);
        em.close();
        return o;
    }

    public List<T> findAll() {
        EntityManager em = emf.createEntityManager();
        List<T> list = em.createQuery("from " + clazz.getName(), clazz).getResultList();
        em.close();
        return list;
    }
}
