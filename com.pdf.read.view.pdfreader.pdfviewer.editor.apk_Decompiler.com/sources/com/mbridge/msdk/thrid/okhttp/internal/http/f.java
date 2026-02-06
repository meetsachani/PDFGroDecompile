package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.ironsource.ko;

public final class f {
    public static boolean a(String str) {
        return !str.equals(ko.a) && !str.equals("HEAD");
    }

    public static boolean b(String str) {
        return !str.equals("PROPFIND");
    }

    public static boolean c(String str) {
        return str.equals("PROPFIND");
    }

    public static boolean d(String str) {
        return str.equals(ko.f4878b) || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }
}
