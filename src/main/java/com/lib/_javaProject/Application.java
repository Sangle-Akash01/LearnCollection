package com.lib._javaProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class Application {
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		Greeting g = new Greeting(1,"Akash Sangle");
		System.out.println(g.id()+" "+g.content());
		System.out.println("hello Akash Sangle patole tal sinnar dist nashik");
	}

//	@GetMapping("/hello")
//	public String hello(@RequestParam(defaultValue = "Akash") String name){
//		return String.format("Hello %s",name);
//	}

}