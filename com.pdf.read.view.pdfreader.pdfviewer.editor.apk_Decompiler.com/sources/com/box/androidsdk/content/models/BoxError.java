package com.box.androidsdk.content.models;

import com.facebook.internal.NativeProtocol;

public class BoxError extends BoxJsonObject {
    public String a() {
        return g("code");
    }

    public String b() {
        String g = g("error");
        return g == null ? a() : g;
    }

    public String c() {
        return g(NativeProtocol.BRIDGE_ARG_ERROR_DESCRIPTION);
    }
}
