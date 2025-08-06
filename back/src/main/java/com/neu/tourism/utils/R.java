package com.neu.tourism.utils;

import lombok.Data;

@Data
public class R<T> {

    private String msg;
    private int code = 200;
    private Long total;
    private T data;
    private T Da;

    public static R error(String msg){
        R r = new R();
        r.setCode(500);
        r.setMsg(msg);
        return r;
    }

    public static R success(String msg){
        R r = new R();
        r.setCode(200);
        r.setMsg(msg);
        return r;
    }

    public static <T> R<T> success(String msg,T t){
        R<T> r = new R<T>();
        r.setCode(200);
        r.setMsg(msg);
        r.setData(t);
        return r;
    }
    public static <T> R<T> success(String msg,T t,T y){
        R<T> r = new R<T>();
        r.setCode(200);
        r.setMsg(msg);
        r.setData(t);
        r.setDa(y);
        return r;
    }

    public static <T> R<T> success(String msg,T t,long total){
        R<T> r = new R<T>();
        r.setCode(200);
        r.setMsg(msg);
        r.setData(t);
        r.setTotal(total);
        return r;
    }

}