package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.dd  reason: case insensitive filesystem */
public final class C5788dd {
    public static final int d;
    public static final int e;
    public static final C5773cd f = new C5773cd();
    public static final LinkedBlockingQueue g = new LinkedBlockingQueue(128);
    public static ThreadPoolExecutor h;
    public final CountDownLatch a;

    /* renamed from: b  reason: collision with root package name */
    public final C5904l9 f4484b;
    public final WeakReference c;

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        d = Math.max(2, Math.min(availableProcessors - 1, 4));
        e = (availableProcessors * 2) + 1;
    }

    public C5788dd(C5758bd bdVar, int i, CountDownLatch countDownLatch) {
        C8255OooO0o0.OooOOO0(bdVar, "vastMediaFile");
        C5904l9 l9Var = new C5904l9(bdVar.a, (C5810f5) null);
        this.f4484b = l9Var;
        l9Var.t = false;
        l9Var.u = false;
        l9Var.x = false;
        l9Var.p = i;
        l9Var.s = true;
        this.c = new WeakReference(bdVar);
        this.a = countDownLatch;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(d, e, 30, TimeUnit.SECONDS, g, f);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        h = threadPoolExecutor;
    }

    public final void a() {
        ThreadPoolExecutor threadPoolExecutor = h;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.execute(new C6573cWbN6pumKk(this, 10));
        }
    }

    public static final void a(C5788dd ddVar) {
        C8255OooO0o0.OooOOO0(ddVar, "this$0");
        try {
            C5919m9 b2 = ddVar.f4484b.b();
            if (b2.b()) {
                CountDownLatch countDownLatch = ddVar.a;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                    return;
                }
                return;
            }
            ddVar.a(b2);
        } catch (Exception unused) {
            C8255OooO0o0.OooOOO0(C5764c4.e, IronSourceConstants.EVENTS_ERROR_CODE);
            CountDownLatch countDownLatch2 = ddVar.a;
            if (countDownLatch2 != null) {
                countDownLatch2.countDown();
            }
        }
    }

    public final void a(C5919m9 m9Var) {
        CountDownLatch countDownLatch;
        try {
            C5758bd bdVar = (C5758bd) this.c.get();
            if (bdVar != null) {
                bdVar.c = (((double) m9Var.d) * 1.0d) / ((double) 1048576);
            }
            countDownLatch = this.a;
            if (countDownLatch == null) {
                return;
            }
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
            countDownLatch = this.a;
            if (countDownLatch == null) {
                return;
            }
        } catch (Throwable th) {
            CountDownLatch countDownLatch2 = this.a;
            if (countDownLatch2 != null) {
                countDownLatch2.countDown();
            }
            throw th;
        }
        countDownLatch.countDown();
    }
}
