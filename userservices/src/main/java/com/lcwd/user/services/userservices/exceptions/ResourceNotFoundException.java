package com.lcwd.user.services.userservices.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    
      public ResourceNotFoundException(){
        super("Resource not found on server!!");
      }  
      
      public ResourceNotFoundException(String message){
        super(message);
      }
}
