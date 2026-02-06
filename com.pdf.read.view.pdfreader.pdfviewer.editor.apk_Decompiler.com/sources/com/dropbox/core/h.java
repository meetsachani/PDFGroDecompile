package com.dropbox.core;

public class h extends Exception {
    private final String a;

    public h(String str, String str2) {
        super(str2);
        this.a = str;
    }

    public h(String str, String str2, Throwable th) {
        super(str2, th);
        this.a = str;
    }

    public h(String str, Throwable th) {
        this((String) null, str, th);
    }
}
