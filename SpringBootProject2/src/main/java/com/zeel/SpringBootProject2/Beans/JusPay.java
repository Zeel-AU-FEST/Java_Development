package com.zeel.SpringBootProject2.Beans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
@Component
@Primary
public class JusPay implements Partner{

    JusPay()
    {
      System.out.println("JusPay");
    }
    @Override
    public void payment(int amount) {
    System.out.println("juspay did payment of"+amount);
    }
}
