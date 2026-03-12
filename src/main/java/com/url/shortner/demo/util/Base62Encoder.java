package com.url.shortner.demo.util;

public class Base62Encoder {

    private static final String BASE62 =
            "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    public static String encode(long id) {

        StringBuilder result = new StringBuilder();

        while (id > 0) {
            result.append(BASE62.charAt((int)(id % 62)));
            id /= 62;
        }

        return result.reverse().toString();
    }
}
