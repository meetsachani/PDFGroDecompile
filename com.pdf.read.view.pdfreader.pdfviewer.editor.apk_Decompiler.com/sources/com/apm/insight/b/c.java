package com.apm.insight.b;

import android.os.SystemClock;
import com.apm.insight.runtime.b;
import com.apm.insight.runtime.i;
import com.apm.insight.runtime.m;
import com.mbridge.msdk.interstitial.view.MBInterstitialActivity;

public final class c {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static long f3156b;
    /* access modifiers changed from: private */
    public final b a;
    /* access modifiers changed from: private */
    public boolean c = false;
    /* access modifiers changed from: private */
    public final Runnable d;

    public c(b bVar) {
        AnonymousClass1 r0 = new Runnable() {
            public final void run() {
                if (!c.this.c) {
                    c.this.a.d();
                    long unused = c.f3156b = SystemClock.uptimeMillis();
                    if (i.a().b()) {
                        m.a().a(c.this.d, 500);
                    } else {
                        m.a().a(c.this.d, 500);
                    }
                    b.a(c.f3156b);
                }
            }
        };
        this.d = r0;
        this.a = bVar;
        m.a().a((Runnable) r0, 5000);
    }

    public static boolean c() {
        return SystemClock.uptimeMillis() - f3156b <= MBInterstitialActivity.WEB_LOAD_TIME;
    }

    public final void b() {
        this.c = true;
    }

    public final void a() {
        if (!this.c) {
            m.a().a(this.d, 5000);
        }
    }
}
