package com.bytedance.sdk.component.Is;

class VH {
    private static boolean Is;

    public static void Is(RuntimeException runtimeException) {
        if (Is) {
            throw runtimeException;
        }
    }
}
