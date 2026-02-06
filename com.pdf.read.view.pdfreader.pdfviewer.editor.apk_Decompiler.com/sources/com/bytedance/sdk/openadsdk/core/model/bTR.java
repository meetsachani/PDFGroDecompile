package com.bytedance.sdk.openadsdk.core.model;

public class bTR {
    public static int Is(int i) {
        if (i <= 0) {
            return 0;
        }
        return i >= 11 ? i - 10 : i;
    }
}
