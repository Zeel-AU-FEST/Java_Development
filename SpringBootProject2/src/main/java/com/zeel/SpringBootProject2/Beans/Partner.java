package com.zeel.SpringBootProject2.Beans;

import org.springframework.stereotype.Component;

@Component
public interface Partner {
    public void payment(int amount);
}
