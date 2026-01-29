package com.bank.service;

import org.springframework.stereotype.Service;

@Service
public class HealthServiceImpl implements HealthService{
    @Override
    public String getStatus() {
        return "Application Running Successfully";
    }
}
