//package com.parking.manager.service;
//
//import com.parking.manager.model.Ticket;
//import com.parking.manager.model.User;
//import jakarta.enterprise.context.ApplicationScoped;
//import jakarta.inject.Inject;
//import jakarta.persistence.EntityManager;
//import jakarta.transaction.Transactional;
//import jakarta.ws.rs.NotFoundException;
//
//import java.util.List;
//
//@ApplicationScoped
//public class ExampleService {
//
//    @Inject
//    EntityManager em;
//
//    public double calc(int a, int b) {
//        return a - (a * ((double) b / 100));
//    }
//
//    @Transactional
//    public void save(ExampleEntity e) {
//        em.persist(e);
//    }
//
//    public ExampleEntity find(Long id) {
//        return em.find(ExampleEntity.class, id);
//    }
//
//    public List<ExampleEntity> list() {
//        return em.createQuery("from ExampleEntity", ExampleEntity.class).getResultList();
//
//    }
//
//    public List<ExampleEntity> findByName(String name) {
//        return em.createQuery("from ExampleEntity where name= :name", ExampleEntity.class).setParameter("name", name).getResultList();
//    }
//
//    @Transactional
//    public void saveUser(User e) {
//        em.persist(e);
//    }
//
//    @Transactional
//    public void tieTicketUser(Long id, Ticket t) {
//        User e = em.find(User.class, id);
//        t.user = e;
//        em.persist(e);
//
//    }
//
//    public User findUser(Long id) {
//        if (em.find(User.class, id) == null) {
//            throw new NotFoundException();
//        }
//        return em.find(User.class, id);
//    }
//
//
//}
