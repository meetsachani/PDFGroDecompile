package com.inmobi.media;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.lang.Thread;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.g3  reason: case insensitive filesystem */
public final class C5823g3 extends C6098z3 implements Thread.UncaughtExceptionHandler {

    /* renamed from: b  reason: collision with root package name */
    public final Thread.UncaughtExceptionHandler f4496b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5823g3(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, A3 a3) {
        super(a3);
        C8255OooO0o0.OooOOO0(a3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f4496b = uncaughtExceptionHandler;
    }

    public final void a() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public final void b() {
        Thread.setDefaultUncaughtExceptionHandler(this.f4496b);
    }

    public final void uncaughtException(Thread thread, Throwable th) {
        C8255OooO0o0.OooOOO0(thread, "t");
        C8255OooO0o0.OooOOO0(th, "e");
        this.a.a(new C5838h3(thread, th));
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f4496b;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        }
    }
}
