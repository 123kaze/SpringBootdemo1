package com.kaze.springdemo.exception;


import com.kaze.springdemo.pojo.DTO.ResponseMessage;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice  // 专门做统一处理的
public class GlovalExceptionHandlerAdvice {
    public Logger log = LoggerFactory.getLogger(GlovalExceptionHandlerAdvice.class);
    @ExceptionHandler({Exception.class}) // 为所有的异常都统一处理，对所有异常的父类
    public ResponseMessage<Object> handleException(Exception e, HttpServletRequest request, HttpServletResponse response) {
        //记录日志查看异常
        log.error("统一异常处理：",e);
        return new ResponseMessage<Object>(500,"error",null);
    }
}
