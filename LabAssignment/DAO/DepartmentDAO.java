package com.DAO;

import java.util.List;

import com.Entity.Dept;

public interface DepartmentDAO {
	void saveDept(Dept e);

	Dept getDepartmentById(int deptid);

	List<Dept> getAllStudents();

	void updateStudent(Dept e);

	void deleteStudent(int id);
}
