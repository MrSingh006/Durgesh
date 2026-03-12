package com.lcwd.user.service.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceNotFoundException extends RuntimeException{
    private String resourceName;
    private String resourceField;
    private String resourceValue;

    public ResourceNotFoundException(String resourceName,String resourceField,String resourceValue)
    {
        super(String.format("%s not found with %s : %s",resourceName,resourceField,resourceValue));
        this.resourceName = resourceName;
        this.resourceField = resourceField;
        this.resourceValue = resourceValue;
    }

}
