package com.spring7mvc.day7;

import com.spring7mvc.day7.service.CalculatorService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@DisplayName("Calculator")
@ExtendWith(MockitoExtension.class)
class CalculatorTest {
    @Mock
    CalculatorService calculatorService;

    @InjectMocks
    Calculator calculator;



    @DisplayName("addition")
    @Test
    public void testAdd(){
        when(calculatorService.add(2,3)).thenReturn(5);
        int calculatedValue = calculator.add(2,3);
        assertEquals(5,calculatedValue);
    }

}