package com.DAO;

import java.util.List;

import com.Entity.Emp;

public interface EmployeeDao {

void saveEmp(Emp e);

Emp getEmployoeById(int empid);

List<Emp> getAllStudents();

void updateStudent(Emp e);

void deleteStudent(int id);

}
