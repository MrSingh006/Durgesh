package com.lcwd.user.service.configurations;

import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration
public class MyConfig {

    @Bean
    @LoadBalanced  // Writing it for using ServiceName in restTemplate
    public RestTemplate restTemplate()
    {
        return new RestTemplate();
    }
}
