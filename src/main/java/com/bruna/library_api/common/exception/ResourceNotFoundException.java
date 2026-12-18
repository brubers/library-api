package com.bruna.library_api.common.exception;

public class ResourceNotFoundException extends RuntimeException{ //class inheritances RuntimeException
    public ResourceNotFoundException(String message){ //allows to receive altered message
        super(message); //stores message through superclass
    }
}
