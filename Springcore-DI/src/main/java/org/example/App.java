package org.example;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;

public class App {
    public static void main(String[] args) {
//        ApplicationContext context=new ClassPathXmlApplicationContext("Beans.xml");
//        Car car =context.getBean(Car.class);

        BeanFactory factory=new XmlBeanFactory(new ClassPathResource("Beans.xml"));
        Car car= factory.getBean(Car.class);

    }
}