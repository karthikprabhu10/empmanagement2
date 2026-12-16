package com.jsp.empmanagement.util;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ResponseStructure<T> {
    private int statusCode;
    private LocalDateTime dateTime;
    private  String message;
    private T data;

    public ResponseStructure(){
        this.dateTime = LocalDateTime.now();
    }
}
