package com.Employee.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.Employee.GlobalExceptionHandler.AgeNotFoundException;
import com.Employee.GlobalExceptionHandler.NameNotFoundException;
import com.Employee.GlobalExceptionHandler.SalaryNotFoundException;
import com.Employee.Repository.EmployeeRepository;
import com.Employee.entity.EmployeeEntity;

@Repository
public class EmployeeDao {
	
	@Autowired
	EmployeeRepository er;
	
	//SaveAll()
	public String PostObj(@RequestBody List<EmployeeEntity>e) {
	 er.saveAll(e);
	 return "Saved Successfully";
	}
	
	//FindAll
	public List<EmployeeEntity>getObj(){
	  return er.findAll();
	}
	
	public EmployeeEntity getId(Integer s){
		return er.findById(s).orElse(null);
	}
	
	//changing values of a particular one
	public String getUpdate(EmployeeEntity m,Integer b) {
		EmployeeEntity x=er.findById(b).get();
		x.setName(m.getName());
		x.setSalary(m.getSalary());
		x.setAge(m.getAge());
		x.setSalary(m.getSalary());
		x.setExperience(m.getExperience());
		er.save(x);
		return "saved Successfully";	
	}
	
	//deleting values of a particular one
	public String getDel(EmployeeEntity m,Integer c) {
		EmployeeEntity v=er.findById(c).get();
		er.delete(v);
		return "Deleted Successfully";
	}
	
	//changing values of a particular  field in one only eg:employee1
	
	public String getAdd(EmployeeEntity m,Integer d) {
		EmployeeEntity n=er.findById(d).get();
		n.setAge(m.getAge());
		er.save(n);
		return "Value Added Successfully";
	}
	
	//deleteAll
	public String delAll(@RequestBody List<EmployeeEntity>f) {
	 er.deleteAll(f);
	return "Deleted Successfully";
	}
	
	//Exception
	public List<EmployeeEntity>getName(String a)throws NameNotFoundException {
		return er.getName(a);
	}

	public List<EmployeeEntity>getAge(Integer b) throws AgeNotFoundException {
		return er.getAge(b);
	}
	
	public List<EmployeeEntity>getSalary(Integer c)throws SalaryNotFoundException {
		return er.getSalary(c);
	}
	}

	
