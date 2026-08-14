package com.example.webcrawlercopliot;

import com.example.webcrawlercopliot.sellenium.SeleniumApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WebcrawlerCopliotApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebcrawlerCopliotApplication.class, args);

        SeleniumApplication.teste();
    }

}
