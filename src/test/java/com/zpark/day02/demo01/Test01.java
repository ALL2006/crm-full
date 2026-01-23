package com.zpark.day02.demo01;

import com.mysql.cj.util.StringUtils;
import sun.security.provider.MD5;

public class Test01 {

    public static void main(String[] args) {
        String str = "";
        System.out.println(str == null || str.isEmpty());

        System.out.println(StringUtils.isNullOrEmpty(str));

        MD5 md5 = new MD5();
    }
}
