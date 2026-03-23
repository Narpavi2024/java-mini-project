package com.example.springboot_Mysql.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@ResponseStatus(value = HttpStatus.NOT_FOUND)
public class ResourceNotFoundException extends RuntimeException{

    private static final long serialVersionUID = 1L;
    private String resourcename;
    private String fieldnaame;
    private Object fieldvalue;
    public ResourceNotFoundException(String resourcename, String fieldnaame, Object fieldvalue) {
        super(String.format("%s not found with %s : '%s'", resourcename, fieldnaame, fieldvalue));
        this.resourcename = resourcename;
        this.fieldnaame = fieldnaame;
        this.fieldvalue = fieldvalue;
    }

    public String getResourcename() {
        return resourcename;
    }

    public String getFieldnaame() {
        return fieldnaame;
    }

    public Object getFieldvalue() {
        return fieldvalue;
    }
}
