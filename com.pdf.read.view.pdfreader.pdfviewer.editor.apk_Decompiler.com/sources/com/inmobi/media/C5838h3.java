package com.inmobi.media;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.h3  reason: case insensitive filesystem */
public class C5838h3 extends C6072x5 {
    public final StackTraceElement[] g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5838h3(Thread thread, Throwable th) {
        super("crashReporting", "CrashEvent", Xc.a(thread, th));
        C8255OooO0o0.OooOOO0(thread, "thread");
        C8255OooO0o0.OooOOO0(th, "error");
        StackTraceElement[] stackTrace = th.getStackTrace();
        C8255OooO0o0.OooOO0o(stackTrace, "getStackTrace(...)");
        this.g = stackTrace;
    }

    public C5838h3(String str) {
        super(OooOOO0.cWbN6pumKk("toString(...)"), "crashReporting", "CatchEvent", str);
    }
}
