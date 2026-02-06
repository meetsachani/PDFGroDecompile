package com.bykv.vk.openvk.preload.geckox.logger;

import android.util.Log;
import com.bykv.vk.openvk.preload.geckox.c.b;

class DefaultLogger implements Logger {
    public void d(String str, Object... objArr) {
        if (objArr == null) {
            Log.d(str, "null");
            return;
        }
        try {
            Log.d(str, b.a().b().a((Object) objArr));
        } catch (Throwable unused) {
        }
    }

    public void e(String str, String str2, Throwable th) {
        Log.e(str, str2, th);
    }

    public void w(String str, String str2, Throwable th) {
        Log.w(str, str2, th);
    }

    public void w(String str, String str2) {
        if (str2 == null) {
            str2 = "";
        }
        Log.w(str, str2);
    }
}
