package com.example.spring.debug;

import com.example.spring.debug.bean.User;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ClassPathXmlApplicationContextTest {

	public static void main(String[] args) {

		// 设置 spring 容器的环境变量
		System.setProperty("spring.profile.active", "test");

		ClassPathXmlApplicationContext application = new ClassPathXmlApplicationContext("my_application_${spring.profile.active}_context.xml");
		User user = (User) application.getBean("user");
		System.out.println("user=" + user);
	}

}
