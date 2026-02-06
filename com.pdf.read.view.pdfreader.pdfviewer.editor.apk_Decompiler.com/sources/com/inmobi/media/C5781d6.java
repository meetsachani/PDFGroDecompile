package com.inmobi.media;

import android.content.Context;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.d6  reason: case insensitive filesystem */
public abstract class C5781d6 {
    public static C5796e6 a(Context context, String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "fileKey");
        String concat = "com.im.keyValueStore.".concat(str);
        C5796e6 e6Var = (C5796e6) C5796e6.f4488b.get(concat);
        if (e6Var != null) {
            return e6Var;
        }
        C5796e6 e6Var2 = new C5796e6(context, concat);
        C5796e6 e6Var3 = (C5796e6) C5796e6.f4488b.putIfAbsent(concat, e6Var2);
        return e6Var3 != null ? e6Var3 : e6Var2;
    }
}
