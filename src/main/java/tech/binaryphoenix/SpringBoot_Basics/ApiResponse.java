package tech.binaryphoenix.SpringBoot_Basics;

import org.springframework.http.HttpStatus;

public class ApiResponse<T> {
    // String status;
    HttpStatus status; // 200 500
    String message;
    T data; // genric 
    public ApiResponse(HttpStatus status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
    }
    public HttpStatus getStatus() {
        return status;
    }
    public void setStatus(HttpStatus status) {
        this.status = status;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }

}
