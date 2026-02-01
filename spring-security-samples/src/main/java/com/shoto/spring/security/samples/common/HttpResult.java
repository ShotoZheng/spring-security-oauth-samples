package com.shoto.spring.security.samples.common;

import lombok.Data;
import lombok.ToString;

@Data
@ToString
public class HttpResult<T> {
    private static final Integer SUCCESS = 200;
    private static final Integer FAIL = 500;
    private static final String SUCCESS_MSG = "success";
    private static final String FAIL_MSG = "fail";

    private T data;
    private Integer code;
    private String msg;

    private HttpResult() {

    }

    private HttpResult(T entity) {
        this.data = entity;
    }

    private HttpResult(T entity, Integer code, String msg) {
        this.data = entity;
        this.code = code;
        this.msg = msg;
    }

    private HttpResult(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }


    public static <T> HttpResult<T> success(T entity) {
        return new HttpResult<>(entity, SUCCESS, SUCCESS_MSG);
    }

    public static <T> HttpResult<T> success(T entity, String msg) {
        return new HttpResult<>(entity, SUCCESS, msg);
    }

    public static <T> HttpResult<T> fail() {
        return new HttpResult<>(FAIL, FAIL_MSG);
    }

    public static <T> HttpResult<T> fail(String msg) {
        return new HttpResult<>(FAIL, msg);
    }
}
