package com.zeel.SpringBootProject1.Beans;

import com.zeel.SpringBootProject1.Configuration.timeanddate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class Car {
    @Autowired
    Petrol petrol;
    @Autowired
    timeanddate  timeanddate1;
    public void m1() {
        petrol.engine();
    }
    public LocalDateTime buytime()
    {
        return timeanddate1.purchasetime();
    }
}
