package com.ironsource;

import java.lang.Thread;

public class o9 implements Thread.UncaughtExceptionHandler {
    private Thread.UncaughtExceptionHandler a;

    public o9(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.a = uncaughtExceptionHandler;
    }

    public void uncaughtException(Thread thread, Throwable th) {
        p9 p9Var = new p9(th);
        if (p9Var.d()) {
            String b2 = p9Var.b();
            new mc(b2, "" + System.currentTimeMillis(), "Crash").a();
        }
        this.a.uncaughtException(thread, th);
    }
}
