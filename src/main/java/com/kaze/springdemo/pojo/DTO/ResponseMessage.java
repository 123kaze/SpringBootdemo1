package com.kaze.springdemo.pojo.DTO;

public class ResponseMessage<T> {
    private String message;
    private Integer code;
    private T data;

    public ResponseMessage(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public Integer getCode() {
        return code;
    }
    public void setCode(Integer code) {
        this.code = code;
    }
    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }
    // 接口请求成功调用
    public static<T> ResponseMessage <T> success() {
        return new ResponseMessage<T>(200, "success", null);
    }
}
