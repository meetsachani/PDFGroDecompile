package com.ironsource;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public abstract class ks implements Runnable {
    public abstract void a() throws Exception;

    public void a(@NotNull Throwable th) {
        C8255OooO0o0.OooOOO0(th, "t");
        av.a(th);
    }

    public void run() {
        try {
            a();
        } catch (Throwable th) {
            q9.d().a(th);
        }
    }
}
