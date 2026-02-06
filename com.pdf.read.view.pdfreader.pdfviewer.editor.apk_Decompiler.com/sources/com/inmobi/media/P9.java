package com.inmobi.media;

import android.content.Context;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class P9 {
    public static final boolean a(Context context, String str) {
        C8255OooO0o0.OooOOO0(str, "permission");
        if (context == null) {
            return false;
        }
        try {
            return context.checkCallingOrSelfPermission(str) == 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
