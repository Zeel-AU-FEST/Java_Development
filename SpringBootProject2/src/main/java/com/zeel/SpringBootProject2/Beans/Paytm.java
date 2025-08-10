package com.zeel.SpringBootProject2.Beans;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

@Component
@Lazy
public class Paytm implements Partner{
    Paytm()
    {
     System.out.println("Paytm");
    }

    @Override
    public void payment(int amount) {
        System.out.println("Paytm did payment of"+amount);
    }
}
