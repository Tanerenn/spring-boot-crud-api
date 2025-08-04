package com.taner.config;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.taner.model.Employee;

@Configuration
public class AppConfig {
	
	@Bean
	public List<Employee> EmployeeList(){
		List<Employee> employeeList = new ArrayList<>();
		employeeList.add(new Employee("1","ali", "veli"));
		employeeList.add(new Employee("2","ayse", "fatma"));
		employeeList.add(new Employee("3","nimet", "eray"));
		
		return employeeList;
	}

}
