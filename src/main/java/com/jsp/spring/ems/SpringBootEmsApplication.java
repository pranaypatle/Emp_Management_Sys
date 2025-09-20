package com.jsp.spring.ems;

import java.lang.ModuleLayer.Controller;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootEmsApplication {

	public static void main(String[] args) {
		ApplicationContext ac=SpringApplication.run(SpringBootEmsApplication.class, args);
		Controller c=ac.getBean(Controller.class);
		
	}

}
