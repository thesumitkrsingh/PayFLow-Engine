package com.example.payflowengine.exception;

public class DublicateTransactionException extends RuntimeException{
    public DublicateTransactionException(String message){
        super(message);
    }
}
