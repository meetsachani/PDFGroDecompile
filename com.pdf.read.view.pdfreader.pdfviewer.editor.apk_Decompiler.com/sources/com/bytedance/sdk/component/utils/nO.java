package com.bytedance.sdk.component.utils;

import java.io.Closeable;

public class nO {
    public static void Is(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }
}
