package com.example.spring.debug.bean;

import org.springframework.stereotype.Component;

@Component
public class User {

	private String name;

	public User() {
		System.out.println("User non args construct");
	}

	public User(String name) {
		this.name = name;
		System.out.println("User construct name=" + name);
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
