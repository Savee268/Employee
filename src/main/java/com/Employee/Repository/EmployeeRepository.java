package com.Employee.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Employee.entity.EmployeeEntity;

public interface EmployeeRepository extends JpaRepository<EmployeeEntity,Integer> {
	
	//Exception:
	@Query(value="SELECT e FROM EmployeeEntity e WHERE name=?1")
	public List<EmployeeEntity>getName(String a);
	
	@Query(value="SELECT e FROM EmployeeEntity e WHERE age=?1 ")
	public List<EmployeeEntity>getAge(Integer b);
	
	@Query(value="SELECT e FROM EmployeeEntity e WHERE salary=?1 ")
	public List<EmployeeEntity>getSalary(Integer c);
}
