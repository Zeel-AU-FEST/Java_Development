package com.zeel.SpringBootProject1;

import com.zeel.SpringBootProject1.Beans.Car;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringBootProject1Application {

	public static void main(String[] args) { 

		ApplicationContext context = SpringApplication.run(SpringBootProject1Application.class, args);
		Car bean = context.getBean(Car.class);
		bean.m1();
		System.out.println(bean.buytime());

	}

}
