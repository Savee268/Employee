package com.Employee.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Employee.GlobalExceptionHandler.AgeNotFoundException;
import com.Employee.GlobalExceptionHandler.NameNotFoundException;
import com.Employee.GlobalExceptionHandler.SalaryNotFoundException;
import com.Employee.Service.EmployeeService;
//import com.Employee.Service.*;
import com.Employee.entity.EmployeeEntity;

 @RestController
 @RequestMapping(value="/Emp/api")
 
 public class EmployeeController {
	 @Autowired
	 EmployeeService es;
	
	 //SaveAll()
	 @PostMapping(value="/Postvalue")	
	 
	 public String PostObj(@RequestBody List<EmployeeEntity> e) {
		 return es.PostObj(e);
	 }
	 
	 //findAll()
	 @GetMapping(value="/Emps")
	 
	 public List<EmployeeEntity>getObj(){
	 return es.getObj();
	 }
	 
	 //findById()
	 @GetMapping(value="/findId/{s}")
	 
	 public EmployeeEntity getId(@RequestBody List<EmployeeEntity>m,@PathVariable Integer s){
		return es.getId(s);
	 }
	 
	 //changing value(all value of a particular one eg:employee1)using id
     @PutMapping(value="/getId/{b}")
       public String getUpdate(@RequestBody EmployeeEntity m,@PathVariable  Integer b) {
    	 return es.getUpdate(m,b);
     }
     
    //deleting a particular one fully eg:employee2(using id)
     @DeleteMapping(value="/getDelId/{c}")
       public String getDel(@RequestBody EmployeeEntity m,@PathVariable Integer c) {
    	 return es.getDel(m, c);
     }
     
     //changing a particular field value in a particular one(eg: changing "name":priya" in employee1)
     @PatchMapping(value="/addValue/{d}")
     public String getAdd(@RequestBody EmployeeEntity m,@PathVariable Integer d) {
    	 return es.getAdd(m,d);
     }
     
     //Deleting All Value
     @DeleteMapping(value="/DeleteAll")
      
     public String delAll(@RequestBody List<EmployeeEntity>f) {
    	 return es.delAll(f);
     }
     
     //Exception
     @GetMapping(value="/getNameException/{a}")
     public List<EmployeeEntity>getName(@PathVariable String a)throws  NameNotFoundException {
    	 return es.getName(a);
     }
     
     @GetMapping(value="/getAgeException/{b}")
     public List<EmployeeEntity>getAge(@PathVariable Integer b)throws AgeNotFoundException {
    	 return es.getAge(b);
    	 
     }
     
     @GetMapping(value="/getSalaryException/{c}")
     public List<EmployeeEntity>getSalary(@PathVariable Integer c)throws SalaryNotFoundException {
    	 return es.getSalary(c);
     }
}
