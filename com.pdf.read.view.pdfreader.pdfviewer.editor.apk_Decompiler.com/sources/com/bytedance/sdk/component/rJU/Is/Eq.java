package com.bytedance.sdk.component.rJU.Is;

public class Eq {
    public static void Is(Object obj, String str) {
        if (obj == null) {
            Is(str);
        }
    }

    public static void Is(String str) {
        throw new IllegalArgumentException(str);
    }
}
