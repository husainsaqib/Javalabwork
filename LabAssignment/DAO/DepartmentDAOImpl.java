package com.DAO;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.Entity.Dept;
import com.Util.HibernateUtil;

public class DepartmentDAOImpl implements DepartmentDAO {

	 // INSERT EMPLOYEE
    @Override
    public void saveDept(Dept e) {

        Session session = HibernateUtil.getSessionFactory().openSession();

        Transaction tx = session.beginTransaction();

        session.persist(e);

        tx.commit();
        session.close();
    }

	 @Override
	 public Dept getDepartmentById(int deptid) {
		// TODO Auto-generated method stub
		return null;
	 }

	 @Override
	 public List<Dept> getAllStudents() {
		// TODO Auto-generated method stub
		return null;
	 }

	 @Override
	 public void updateStudent(Dept e) {
		// TODO Auto-generated method stub
		
	 }

	 @Override
	 public void deleteStudent(int id) {
		// TODO Auto-generated method stub
		
	 }

   
}
