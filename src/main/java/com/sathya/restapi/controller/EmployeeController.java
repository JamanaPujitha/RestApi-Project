package com.sathya.restapi.controller;



import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.models.Employee;
import com.sathya.restapi.repository.EmployeeRepository;
import com.sathya.restapi.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private  EmployeeRepository employeeRepository;
	@Autowired
	EmployeeService employeeService;

    EmployeeController(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }
	 
	@GetMapping("/greet")
	public  String greeting() {
		return "Welcome to REST API's";
		
	}
	//SEND THE DATA
			@PostMapping("/save")
			public ResponseEntity<Employee> saveEmployee (@RequestBody @Valid Employee employee) {
				Employee saveEmployee = employeeService.saveEmployeeData(employee);
				return  ResponseEntity.status(HttpStatus.CREATED)
			                          .header("info","Data Saved Successfully")
			                          .body(saveEmployee);
			}

		//GET THE EMPLOYEE DETAILS
		@GetMapping("/getall")
		public ResponseEntity<List<Employee>> getAllEmployee() {
		    List<Employee> employees = employeeService.getallemployee();
		    return ResponseEntity.status(HttpStatus.OK)
		                         .header("info", "Data Retrieved successfully")
		                         .body(employees);
		}
		
		
		//GET THE EMP BASED ON ID
		@GetMapping("/getbyid/{id}")
		public ResponseEntity<Employee> getempbyid(@PathVariable Long id) {
		    Employee employee = employeeService.getempbyid(id);
		    return ResponseEntity.ok(employee);
		}

		

		//DELETE THE EMP BASED ON ID
		@DeleteMapping("/delete/{id}")
		public ResponseEntity<Void> deleteById(@PathVariable Long id) {
		    employeeRepository.deleteById(id);
		    return ResponseEntity.noContent().build(); // returns 204 No Content
		}
		
		
		//Update the emp details based on id
		@PutMapping("/{id}")
		public ResponseEntity<Employee> updatebyid(@PathVariable Long id, @RequestBody Employee updateempbyid){
			 Employee emp = employeeService.updateEmpById(id,updateempbyid);
			 return ResponseEntity.status(HttpStatus.OK)
					              .header("info", "data updated successfully")
					              .body(emp);
		}
		
		
		// UPDATING SPECIFIC DATA
		@PatchMapping("/{id}")
		public ResponseEntity<Employee> updateSpecificEmp(@PathVariable Long id, @RequestBody Map<String, Object> updateSpecificEmp) {

		    Employee employee = employeeService.updateSpecificDetails(id, updateSpecificEmp);

		    return ResponseEntity.status(HttpStatus.OK)
		                         .header("info", "Data updated successfully")
		                         .body(employee);
		}

		 
		
		//Post Bulk data
		@PostMapping("/saveAll")
		public ResponseEntity<List<Employee>> updateallemps(@RequestBody List<Employee> employees){
			                List<Employee> allemployees =   employeeService.updateEmpDetails(employees);
			                   return  ResponseEntity.status(HttpStatus.CREATED)
			                		                  .header("Info", "Data updated successfully")
			                		                  .body(allemployees);
			            
		}
		
		
		
		//Count Number of Employees
		@GetMapping("/count")
		public ResponseEntity<Long> countemps(){
			Long empcount =  employeeService.getEmpCount();
			  return  ResponseEntity.status(HttpStatus.CREATED)
	                  .header("Info", "Data updated successfully")
	                  .body(empcount);
			
		}
		
		@DeleteMapping("/deleteall")
		public ResponseEntity<Void> deleteemps(){
			employeeService.deleteempdetails();
			return ResponseEntity.noContent().build();
			
			
		}
    	   
       }
       
       
		

