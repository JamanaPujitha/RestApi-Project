package com.sathya.restapi.service;


import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.sathya.restapi.exceptions.EmployeNotFoundException;
import com.sathya.restapi.exceptions.EmployeeControllerAdvice;
import com.sathya.restapi.exceptions.IlligalDepartmentArgumentException;
import com.sathya.restapi.models.Employee;
import com.sathya.restapi.repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired

    EmployeeRepository employeeRepository;

    public Employee saveEmployeeData(Employee employee) {
    	// 1. Department validation
        String dept = employee.getDepartment();
        if (!(dept.equals("HR") || dept.equals("Developer") || dept.equals("Tester"))) {
            throw new IlligalDepartmentArgumentException("Dept is Invalid Please check the department");
        }
        
     

        // 2. Department first letter capital check
        if (!Character.isUpperCase(dept.charAt(0))) {
            throw new RuntimeException("Dept must start with capital letter");
        }
        
        
        // 3. Salary rules
        double salary = employee.getSalary();

        // Bonus 10% if salary > 30,000
        if (salary > 30000) {
            salary += salary * 0.10;
        }

        // Deduct PF (5%)
        double pf = salary * 0.05;
        salary -= pf;

        // Deduct Tax (30%)
        double tax = salary * 0.30;
        salary -= tax;

        employee.setSalary(salary);
        
        
     // 4. Gender check (M / F)
        String gender = employee.getGender();
        if (!(gender.equalsIgnoreCase("M") || gender.equalsIgnoreCase("F"))) {
            throw new RuntimeException("Gender must be M or F");
        }
        employee.setGender(gender.toUpperCase());
        
        
        
        //save the data
		return employeeRepository.save(employee);
		
	
		
		
    }
    
    
    //GET ALL EMPLOYEES
	public List<Employee> getallemployee() {
		List<Employee> employee = employeeRepository.findAll();
	
		return employee;
	}

	//GET ELEMENT BY ID
	public Employee getempbyid(Long id) {
		Optional<Employee> optionalemp = employeeRepository.findById(id);
		return optionalemp.orElseThrow(( ) ->  new EmployeNotFoundException("Employee with id "+id +"does not exist"));
	
	}
	


	//DELETE BY ID
	public void deleteById(Long id) {
	    if (employeeRepository.existsById(id)) {
	        employeeRepository.deleteById(id);
	    } else {
	        throw new EmployeNotFoundException("Data with id " + id + " not found");
	    }
	}


	

	public Employee updateEmpById(Long id, Employee updateempbyid) {
		    // Get the employee based on id
		    Optional<Employee> optionalEmp = employeeRepository.findById(id);
		    Employee existingEmployee = optionalEmp.orElseThrow( () -> new EmployeNotFoundException("Employee with id " + id + " does not exist"));

		    // Update the existing employee with updated employee
		    existingEmployee.setName(updateempbyid.getName());
		    existingEmployee.setDepartment(updateempbyid.getDepartment());
		    existingEmployee.setSalary(updateempbyid.getSalary());
		    existingEmployee.setGender(updateempbyid.getGender());

		    // Save updated employee
		    return employeeRepository.save(existingEmployee);
		}


	


	public Employee updateSpecificDetails(Long id, Map<String, Object> updateSpecificEmp) {
	    // Get employee by id
	    Employee existingEmp = employeeRepository.findById(id)
	            .orElseThrow(() -> new EmployeNotFoundException("Data with id " + id + " does not exist"));
	    
	    // Update specific fields dynamically
	    updateSpecificEmp.forEach((k, v) -> {
	        switch (k) {
	            case "name":
	                existingEmp.setName((String) v);
	                break;
	            case "salary":
	              
	                    existingEmp.setSalary((Double) v); 
	                    break;
	            case "department":
	                      existingEmp.setDepartment((String) v);
	                       break;
	            case "gender":
	                       existingEmp.setGender((String) v);
	                        break;
	            default:
	                throw new IllegalArgumentException("Data with the argument does not exist " + k);
	        }
	    });

	    // Save and return updated employee
	    return employeeRepository.save(existingEmp);
	}


	public List<Employee> updateEmpDetails(List<Employee> employees) {
		return employeeRepository.saveAll(employees);
		
		
	}




	public Long getEmpCount() {
		
		return employeeRepository.count();
	}


	public void deleteempdetails() {
		employeeRepository.deleteAll();
		
	}


		

	}





	

