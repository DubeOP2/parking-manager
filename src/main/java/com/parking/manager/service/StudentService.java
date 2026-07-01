package com.parking.manager.service;

import com.parking.manager.model.Student;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class StudentService {

    @Inject
    EntityManager el;

    public boolean exists(Long id) {
        return el.find(Student.class, id) != null;
    }

    public Student getStudent(Long id) {
        return el.find(Student.class, id);
    }

    @Transactional
    public void updateStudent(Student student) {
        el.merge(student);
    }

    @Transactional
    public void saveStudent(Student student) {
        el.persist(student);
    }
}
