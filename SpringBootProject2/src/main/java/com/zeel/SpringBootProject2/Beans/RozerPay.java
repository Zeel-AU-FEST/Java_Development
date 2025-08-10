package com.zeel.SpringBootProject2.Beans;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;
@Component
@Lazy
public class RozerPay implements Partner{
    RozerPay()
    {
        System.out.println("RozerPay");
    }
    @Override
    public void payment(int amount) {
        System.out.println("RozerPay did payment of"+amount);
    }
}
