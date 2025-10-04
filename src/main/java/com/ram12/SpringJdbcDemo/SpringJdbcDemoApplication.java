package com.ram12.SpringJdbcDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.ram12.SpringJdbcDemo.Repo.AlienRepo;
import com.ram12.SpringJdbcDemo.model.Alien;

@SpringBootApplication
public class SpringJdbcDemoApplication {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(SpringJdbcDemoApplication.class, args);
		Alien alien = context.getBean(Alien.class);
		alien.setId(1);
		alien.setName("Ram");
		alien.setTech("Java");
		
		AlienRepo repo = context.getBean(AlienRepo.class);
		repo.save(alien);
		System.out.println(repo.findAll());
	}

}
