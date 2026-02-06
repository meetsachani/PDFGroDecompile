package com.bytedance.adsdk.Is.Is;

public class vDE extends RuntimeException {
    public vDE(String str, Throwable th) {
        super("Unable to parse expression:".concat(String.valueOf(str)), th);
    }
}
