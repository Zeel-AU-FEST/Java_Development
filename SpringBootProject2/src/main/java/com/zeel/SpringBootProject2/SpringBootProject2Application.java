package com.zeel.SpringBootProject2;

import com.zeel.SpringBootProject2.Beans.Flipkart;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class SpringBootProject2Application {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(SpringBootProject2Application.class, args);
		Flipkart bean = context.getBean(Flipkart.class);
		bean.paymentgateway();
        System.out.println();

	}

}
