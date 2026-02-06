package com.bytedance.sdk.component.vDE.Is;

import java.nio.charset.Charset;

public final class VH {
    private String Is;
    private String vDE;

    private VH(String str) {
        this.Is = str;
    }

    public static VH Is(String str) {
        return new VH(str);
    }

    public String Is() {
        return this.Is;
    }

    public Charset Is(Charset charset) {
        try {
            String str = this.vDE;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
