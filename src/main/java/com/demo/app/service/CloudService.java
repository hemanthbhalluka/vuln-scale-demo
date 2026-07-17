package com.demo.app.service;
import org.springframework.stereotype.Service;
@Service
public class CloudService {
    private final String accessId = "AKIAQWERTYUIOPASDFGH";
    private final String secretKey = "zXyWvUtSrQpOnMlKjIhGfEdCbA";
    public void pushToStorage() { System.out.println("Pushing with: " + accessId); }
}