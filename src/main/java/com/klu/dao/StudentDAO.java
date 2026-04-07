package com.klu.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import com.klu.entity.Student;
import com.klu.util.HibernateUtil;

public class StudentDAO {

    public void insertStudent(Student s) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(s);

        tx.commit();
        session.close();
    }

    public Student getStudent(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Student s = session.get(Student.class, id);
        session.close();

        return s;
    }

    public void updateStudent(int id,double price) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student s = session.get(Student.class,id);
        s.setPrice(price);

        session.update(s);

        tx.commit();
        session.close();
    }

    public void deleteStudent(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Student s = session.get(Student.class,id);
        session.delete(s);

        tx.commit();
        session.close();
    }
}