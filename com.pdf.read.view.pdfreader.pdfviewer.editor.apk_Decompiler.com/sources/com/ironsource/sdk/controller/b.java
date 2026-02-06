package com.ironsource.sdk.controller;

import android.webkit.JavascriptInterface;
import com.ironsource.sdk.controller.v;
import com.ironsource.sdk.utils.Logger;
import java.lang.reflect.Method;
import java.security.AccessControlException;

class b {

    /* renamed from: b  reason: collision with root package name */
    private static final String f5134b = "b";
    private final v.r a;

    public b(v.r rVar) {
        this.a = rVar;
    }

    public void a(String str) {
        v.r rVar = this.a;
        if (rVar != null) {
            rVar.c(str);
        }
    }

    public void b(String str) {
        v.r rVar = this.a;
        if (rVar != null) {
            rVar.d(str);
        }
    }

    public synchronized void a(String str, String str2) throws Exception {
        if (this.a == null) {
            Logger.e(f5134b, "!!! nativeAPI == null !!!");
            return;
        }
        Method declaredMethod = v.r.class.getDeclaredMethod(str, new Class[]{String.class});
        if (declaredMethod.isAnnotationPresent(JavascriptInterface.class)) {
            declaredMethod.invoke(this.a, new Object[]{str2});
            return;
        }
        throw new AccessControlException("Trying to access a private function: " + str);
    }
}
