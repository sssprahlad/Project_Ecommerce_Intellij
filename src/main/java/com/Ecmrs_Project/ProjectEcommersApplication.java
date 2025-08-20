//package com.Ecmrs_Project;
//
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.boot.autoconfigure.domain.EntityScan;
//import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
//
//@SpringBootApplication
//@EntityScan(basePackages = "com.Ecmrs_Project.model")
//@EnableJpaRepositories(basePackages = "Ecmrs_Project.repositories")
//public class ProjectEcommersApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(ProjectEcommersApplication.class, args);
//	}
//
//}


package com.Ecmrs_Project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.Ecmrs_Project")
public class ProjectEcommersApplication {
	public static void main(String[] args) {
		SpringApplication.run(ProjectEcommersApplication.class, args);
	}
}

