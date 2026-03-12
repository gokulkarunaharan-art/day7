package com.spring7mvc.day7;

import com.spring7mvc.day7.service.CalculatorService;

public class Calculator {


    CalculatorService service;

    public Calculator(CalculatorService service){
        this.service = service;
    }


    public int add(int a, int b){
       return service.add(a,b);
    }
}
