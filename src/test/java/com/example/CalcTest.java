package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
public class CalcTest{
static Calc calc=null;
    
    @BeforeAll
    static void テスト前処理(){
        calc = new Calc();
    }
    @Test
    void addテスト_異常(){
        assertEquals(calc.add(1,3),4);
        assertThat(calc.add(1,3))
        .as("加算結果の確認")
        .isEqualTo(3);
    }
        @Test
    void subテスト_正常(){
        assertEquals(calc.sub(3,1),2);
        assertThat(calc.sub(3,1))
        .as("加算結果の確認")
        .isEqualTo(2);
    }
        @Test
    void divテスト_正常(){
        assertEquals(calc.div(4,2),2);
        assertThat(calc.div(4,2))
        .as("加算結果の確認")
        .isEqualTo(2);
    }
        @Test
    void multテスト_正常(){
        assertEquals(calc.add(2,2),4);
        assertThat(calc.add(2,2))
        .as("加算結果の確認")
        .isEqualTo(4);
    }

    @AfterAll 
    static void テスト後処理(){
        calc = null;
    }
}