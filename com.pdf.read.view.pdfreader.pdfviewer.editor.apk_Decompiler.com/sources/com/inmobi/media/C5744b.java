package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.b  reason: case insensitive filesystem */
public final class C5744b extends C6098z3 {

    /* renamed from: b  reason: collision with root package name */
    public final long f4461b;
    public final C5729a c = new C5729a(this);
    public final AtomicBoolean d = new AtomicBoolean(false);
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final Handler f = new Handler(Looper.getMainLooper());
    public ScheduledExecutorService g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5744b(long j, A3 a3) {
        super(a3);
        C8255OooO0o0.OooOOO0(a3, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.f4461b = j;
    }

    public static final StackTraceElement[] a(C5744b bVar) {
        bVar.getClass();
        return Looper.getMainLooper().getThread().getStackTrace();
    }

    public static final void b(C5744b bVar) {
        C8255OooO0o0.OooOOO0(bVar, "this$0");
        if (!bVar.d.getAndSet(true)) {
            ScheduledExecutorService scheduledExecutorService = bVar.g;
            if (scheduledExecutorService == null || scheduledExecutorService.scheduleAtFixedRate(bVar.c, 0, bVar.f4461b, TimeUnit.MILLISECONDS) == null) {
                ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new C5960p5("ANRWatchDog"));
                bVar.g = newSingleThreadScheduledExecutor;
                if (newSingleThreadScheduledExecutor != null) {
                    newSingleThreadScheduledExecutor.scheduleAtFixedRate(bVar.c, 0, bVar.f4461b, TimeUnit.MILLISECONDS);
                }
            }
        }
    }

    public final void a() {
        Xc.a.execute(new C6573cWbN6pumKk(this, 7));
    }

    public final void b() {
        if (this.d.getAndSet(false)) {
            this.d.set(false);
            this.e.set(false);
            ScheduledExecutorService scheduledExecutorService = this.g;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            this.g = null;
        }
    }
}
