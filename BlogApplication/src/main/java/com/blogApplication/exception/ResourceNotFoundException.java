package com.blogApplication.exception;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ResourceNotFoundException extends RuntimeException{
    private String resource;
    private String resourceName;
    private String resourceValue;

    public ResourceNotFoundException(String resource, String resourceName, String resourceValue) {
        super(String.format("%s not found with %s : %s",resource,resourceName,resourceValue));
        this.resource = resource;
        this.resourceName = resourceName;
        this.resourceValue = resourceValue;
    }
}
