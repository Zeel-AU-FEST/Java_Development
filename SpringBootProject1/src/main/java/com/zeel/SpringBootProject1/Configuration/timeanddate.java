package com.zeel.SpringBootProject1.Configuration;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.time.LocalDateTime;

@Configuration
public class timeanddate {
    @Bean
    public LocalDateTime purchasetime()
    {
        return LocalDateTime.now();
    }
}
