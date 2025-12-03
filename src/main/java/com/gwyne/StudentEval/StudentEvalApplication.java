package com.gwyne.StudentEval;

import com.gwyne.StudentEval.security.PrincipalService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentEvalApplication implements CommandLineRunner {
	private PrincipalService principalService;

	public StudentEvalApplication(PrincipalService principalService) {
		this.principalService = principalService;
	}
	
	public static void main(String[] args) {
		SpringApplication.run(StudentEvalApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		principalService.initializeAdminPrincipal();
	}
}
