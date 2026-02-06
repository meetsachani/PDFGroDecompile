package com.bytedance.sdk.openadsdk.utils;

import java.io.Closeable;

public class vZ {
    public static void Is(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
