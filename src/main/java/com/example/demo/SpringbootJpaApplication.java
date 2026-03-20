package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;

import com.example.demo.dao.UserRepository;
import com.example.demo.entities.User;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SpringbootJpaApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SpringbootJpaApplication.class, args);
		
		UserRepository userRepository = context.getBean(UserRepository.class);
		
//		User user = new User();
//		user.setName("Akash");
//		user.setCity("Delhi");
//		user.setStatus("Frontend Devloper");
//		
//		
//		User user2 = new User();
//		user2.setName("Ansh");
//		user2.setCity("Noida");
//		user2.setStatus("javascript Devloper");
//		
//		List<User> users = List.of(user ,user2);
//		
//		Iterable<User> result = userRepository.saveAll(users);
//		
//		System.out.println(result);
		
		//Update 
//		Optional<User> optional = userRepository.findById(2);
//		
//		User user = optional.get();
//				
//		user.setName("Shibu Yadav");
//		user.setCity("Siwan");
//		user.setStatus("Fronted Devloper");
//		
//		User result = userRepository.save(user);
//		
//		System.out.println(result);
		
		//Get The All data
//		Iterable<User> itr = userRepository.findAll();
//		
//		itr.forEach(user->{System.out.println(user);});
		
		//Deleting the user
//		userRepository.deleteById(102);
//		System.out.println("Deleted");
		
		//Custom Finder Methods
		//https://docs.spring.io/spring-data/jpa/reference/jpa/query-methods.html -----------PADHANE KE LIYE---------------
		List<User> users = userRepository.findByName("Akash");
		users.forEach(e->{System.out.println(e);});
		
		List<User> user = userRepository.findByNameAndCity("shibu", "Delhi");
		user.forEach(e->{System.out.println(e);});
	}

}
