package com.emirhankose.starter;

import com.emirhankose.dto.DtoEmployee;
import com.emirhankose.service.IEmployeeService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@SpringBootTest(classes = ExceptionManagementStarter.class)
class ExceptionManagementApplicationTests {

	@Autowired
	private IEmployeeService employeeService;

	@BeforeEach
	public void beforeEach(){
		System.out.println("BeforeEach çalıştı...");
	}

	@Test
	public void testFindEmployeeById(){
		DtoEmployee employee = employeeService.findEmployeeById(1L);
		assertNotNull(employee);
	    if(employee != null){
	    	System.out.println("İsim: " + employee.getName());
	    }
	}

	@AfterEach
	public void afterEach(){
		System.out.println("AfterEach çalıştı...");
	}


}
