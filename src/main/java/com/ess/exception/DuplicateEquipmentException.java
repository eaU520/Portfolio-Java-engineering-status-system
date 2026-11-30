package com.ess.exception;

public class DuplicateEquipmentException extends RuntimeException {
    
    public DuplicateEquipmentException(String message){
        super(message);
    }
}