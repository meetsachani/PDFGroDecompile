package com.bytedance.adsdk.Is.vDE.eV;

public class Is {
    public static boolean EM(char c) {
        return '+' == c || '-' == c || '*' == c || '/' == c || '%' == c || '=' == c || '>' == c || '<' == c || '!' == c || '&' == c || '|' == c || '?' == c || ':' == c;
    }

    public static boolean Eq(char c) {
        return c >= '0' && c <= '9';
    }

    public static boolean Is(char c) {
        return c == ' ';
    }

    public static boolean vDE(char c) {
        if (c < 'A' || c > 'Z') {
            return c >= 'a' && c <= 'z';
        }
        return true;
    }
}
