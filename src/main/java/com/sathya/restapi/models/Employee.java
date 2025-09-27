package com.sathya.restapi.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

@Entity
@Table(name = "EmployeeDetails")
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long id;

	@Column(name ="Name", nullable = false)
	@NotBlank(message = "Name is mandatory")
    @Size(min = 2, max = 50, message = "Name must be between 2–50 characters")
    private String name;
    
    @NotNull(message = "Salary is mandatory")
    @Positive(message = "Salary must be greater than 0")
    private Double salary;
    
    @NotBlank(message = "Department is mandatory")
    @Size(max = 30, message = "Department cannot exceed 50 characters")
    private String department;
    
    @NotBlank(message = "Gender is mandatory")
    @Pattern(regexp = "Male|Female|Other", message = "Gender must be Male, Female, or Other")
    private String gender;
}
