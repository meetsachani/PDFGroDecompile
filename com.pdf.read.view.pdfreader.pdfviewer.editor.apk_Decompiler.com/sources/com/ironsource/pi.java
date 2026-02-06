package com.ironsource;

import android.graphics.drawable.Drawable;
import android.webkit.URLUtil;
import java.io.File;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class pi implements qi {
    @NotNull
    private final w8 a;

    public pi() {
        this((w8) null, 1, (C8263OyIbF7L6XB) null);
    }

    private final Object b(String str) {
        Exception exc;
        File file = new File(str);
        if (!file.exists()) {
            exc = new Exception("file does not exists");
        } else {
            Drawable createFromPath = Drawable.createFromPath(file.getPath());
            if (createFromPath != null) {
                return Result.m4391constructorimpl(createFromPath);
            }
            exc = new Exception("failed to create a drawable");
        }
        return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(exc));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002b, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002c, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x002f, code lost:
        throw r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final java.lang.Object c(java.lang.String r3) {
        /*
            r2 = this;
            com.ironsource.w8 r0 = r2.a
            java.io.InputStream r0 = r0.a(r3)
            java.io.File r1 = new java.io.File     // Catch:{ all -> 0x0029 }
            r1.<init>(r3)     // Catch:{ all -> 0x0029 }
            java.lang.String r3 = r1.getName()     // Catch:{ all -> 0x0029 }
            android.graphics.drawable.Drawable r3 = android.graphics.drawable.Drawable.createFromStream(r0, r3)     // Catch:{ all -> 0x0029 }
            r1 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1)
            if (r3 != 0) goto L_0x0024
            java.lang.Exception r3 = new java.lang.Exception
            java.lang.String r0 = "failed to create a drawable"
            r3.<init>(r0)
            kotlin.Result$Failure r3 = kotlin.Wja3o2vx62.HISPj7KHQ7(r3)
        L_0x0024:
            java.lang.Object r3 = kotlin.Result.m4391constructorimpl(r3)
            return r3
        L_0x0029:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x002b }
        L_0x002b:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.pi.c(java.lang.String):java.lang.Object");
    }

    private final boolean d(String str) {
        return URLUtil.isHttpsUrl(str);
    }

    @NotNull
    public Object a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "url");
        try {
            return d(str) ? c(str) : b(str);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(e));
        }
    }

    public pi(@NotNull w8 w8Var) {
        C8255OooO0o0.OooOOO0(w8Var, "connectionFactory");
        this.a = w8Var;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pi(w8 w8Var, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? ka.a : w8Var);
    }
}
