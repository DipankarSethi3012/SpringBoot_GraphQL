package com.example.demo.helper;

public class ExceptionHandler {
    public static RuntimeException throwResourceNotFoundException() {
        return new RuntimeException("Resource Not found!!");
    }
}
