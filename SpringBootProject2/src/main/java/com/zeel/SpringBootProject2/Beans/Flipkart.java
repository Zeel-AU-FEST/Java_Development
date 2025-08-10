package com.zeel.SpringBootProject2.Beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
@Component
public class Flipkart {
   @Autowired
//   @Qualifier("jusPay")
    Partner Pay;

   @Value("${jdbc.url}")
   private String url;

   public void paymentgateway()
   {
       Pay.payment(1000);
       System.out.println(url);
   }
}
