package com.codeWithJamshed.A6_OrderAPI_FC.exception;

public class ResourceNotFound extends RuntimeException{

    public ResourceNotFound(String msg){
        super(msg);
    }
}
