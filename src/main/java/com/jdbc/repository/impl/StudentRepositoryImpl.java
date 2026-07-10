package com.jdbc.repository.impl;

import com.jdbc.config.DataBaseConfig;
import com.jdbc.entity.Student;
import com.jdbc.repository.StudentRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class StudentRepositoryImpl implements StudentRepository {

    private static final SessionFactory sessionFactory= DataBaseConfig.getSessionFactory();

    @Override
    public Student findStudent(int id) {
        try(Session session=sessionFactory.openSession()) {
            return session.find(Student.class,id);
        }
    }

    @Override
    public void saveStudent(Student student) {
        try (Session session= sessionFactory.openSession()){
            session.beginTransaction();
            session.persist(student);
            session.getTransaction().commit();
        }
    }

    @Override
    public void updateCourseDetails(int studentid, String courseName) {
        try(Session session=sessionFactory.openSession()){
            Transaction t = session.beginTransaction();
            Student student=session.find(Student.class,studentid);
            student.getCourse().setCourseName(courseName);
            session.merge(student);
            t.commit();
        }
    }

    @Override
    public void deleteStudent(int studentid) {
        try(Session session=sessionFactory.openSession()){
            Transaction t= session.beginTransaction();
            Student student=session.find(Student.class,studentid);
            session.remove(student);
            t.commit();
        }
    }
}
