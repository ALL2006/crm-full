package com.zpark.crm.common;

import com.alibaba.fastjson2.JSON;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 通用前端数据返回类型
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class R<T> {
    /**
     * 状态码,消息,数据
     * - 状态码 0 失败
     * - 状态码 1 成功
     * - 状态码 -1 错误
     */
    private Integer code;
    private String msg;
    private T data;

    /**
     * 成功返回,默认状态码1,消息Success,数据null
     * @return
     * @param <T>
     */
    public static <T> String ok(){
        R<T> result = new R<>(1,"Success",null);
        return JSON.toJSONString(result);
    }

    /**
     * 成功返回,默认状态码1,消息Success,数据data
     * @param data
     * @return
     * @param <T>
     */
    public static <T> String ok(T data){
        R<T> result = new R<>(1,"Success",data);
        return JSON.toJSONString(result);
    }

    /**
     * 失败返回,默认状态码0,消息Fail,数据null
     * @return
     * @param <T>
     */
    public static <T> String fail(){
        R<T> result = new R<>(0,"Fail",null);
        return JSON.toJSONString(result);
    }


}
