package com.codegym;

public class TaxiFoundException extends RuntimeException{
    public TaxiFoundException(String message){
        System.out.println(message);
    }
}
