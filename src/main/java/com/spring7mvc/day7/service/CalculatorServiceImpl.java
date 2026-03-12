package com.spring7mvc.day7.service;

import org.springframework.stereotype.Service;
@Service
public class CalculatorServiceImpl implements CalculatorService{


    @Override
    public int add(int a, int b) {
        return a+b;
    }
}
