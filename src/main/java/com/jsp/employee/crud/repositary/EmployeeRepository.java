package com.jsp.employee.crud.repositary;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.employee.crud.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>  {

}
