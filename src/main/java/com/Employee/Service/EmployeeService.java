package com.Employee.Service;

import java.util.List;

import javax.security.auth.login.AccountNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.Employee.Dao.EmployeeDao;
import com.Employee.GlobalExceptionHandler.AgeNotFoundException;
import com.Employee.GlobalExceptionHandler.NameNotFoundException;
import com.Employee.GlobalExceptionHandler.SalaryNotFoundException;
import com.Employee.entity.EmployeeEntity;


@Service
public class EmployeeService {
	@Autowired
	EmployeeDao ed;
	
	//SaveAll()
	public String PostObj(@RequestBody List<EmployeeEntity>e) {
		return ed.PostObj(e);
	}
	
	//findAll()
	public List<EmployeeEntity>getObj(){
		return ed.getObj();
	}
	
	//findById()
	public EmployeeEntity getId(Integer s){
		return ed.getId(s);
	}
	
	//changing values of a particular One
	public String getUpdate(EmployeeEntity m,Integer b) {
		return ed.getUpdate(m,b);
	}
	
	//deleting values of a particular one
	public String getDel(EmployeeEntity m,Integer c) {
		return ed.getDel(m,c);
	}
	
	//changing the values of a particular field
	public String getAdd(EmployeeEntity m,Integer d) {
		return ed.getAdd(m,d);
	}
	
	//deleting All the values 
	public String delAll(@RequestBody List<EmployeeEntity>f) {
		return ed.delAll(f);
	}

	public List<EmployeeEntity> getName(String a) throws NameNotFoundException {
		if(ed.getName(a).isEmpty()) {
			throw new NameNotFoundException("Name Not Found");
		}
		else {
		return ed.getName(a);
	}
	}

	 public List<EmployeeEntity> getAge(Integer b) throws AgeNotFoundException {
		 if(ed.getAge(b).isEmpty()) {
			 throw new AgeNotFoundException("Age Not Found ");
		 }
		 else {
			 return ed.getAge(b);
		 }
	 }

	 public List<EmployeeEntity> getSalary(Integer c) throws SalaryNotFoundException  {
		 if(ed.getSalary(c).isEmpty()) {
			 throw new SalaryNotFoundException("Salary Not Found ");
		 }
		 else {
			 return ed.getSalary(c);
		 }
	 }}

	
