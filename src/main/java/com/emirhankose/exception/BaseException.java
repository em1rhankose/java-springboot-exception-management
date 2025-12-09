package com.emirhankose.exception;

public class BaseException extends RuntimeException{

    public BaseException(String message){

    }

    public BaseException(ErrorMessage errorMessage){
        super(errorMessage.prepareErrorMessage());
    }




}
