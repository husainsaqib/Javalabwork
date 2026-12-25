
package com.DAO;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.Entity.Emp;
import com.Util.HibernateUtil;

public class EmployeeDAOImpl implements EmployeeDao {

    // INSERT EMPLOYEE
    @Override
    public void saveEmp(Emp e) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        session.persist(e);

        tx.commit();
        session.close();
    }

    // FETCH EMPLOYEE BY ID
    @Override
    public Emp getEmployoeById(int empid) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Emp e = session.get(Emp.class, empid);

        session.close();

        return e;
    }

    // FETCH ALL EMPLOYEES
    @Override
    public List<Emp> getAllStudents() {

        Session session = HibernateUtil.getSessionFactory().openSession();

        List<Emp> list = session
                .createQuery("FROM Emp", Emp.class)
                .list();

        session.close();

        return list;
    }

    // UPDATE EMPLOYEE
    @Override
    public void updateStudent(Emp e) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        session.merge(e);

        tx.commit();
        session.close();
    }

    // DELETE EMPLOYEE
    @Override
    public void deleteStudent(int id) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        Emp e = session.get(Emp.class, id);

        if (e != null) {
            session.remove(e);
        }

        tx.commit();
        session.close();
    }
}
