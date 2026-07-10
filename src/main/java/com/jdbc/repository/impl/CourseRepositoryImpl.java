package com.jdbc.repository.impl;

import com.jdbc.config.DataBaseConfig;
import com.jdbc.entity.Course;
import com.jdbc.repository.CourseRepository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class CourseRepositoryImpl implements CourseRepository {
    private static final SessionFactory sessionFactory= DataBaseConfig.getSessionFactory();

    @Override
    public void saveCourse(Course course) {
        try (Session session= sessionFactory.openSession()){
            session.beginTransaction();
            session.persist(course);
            session.getTransaction().commit();
        }
    }
}
