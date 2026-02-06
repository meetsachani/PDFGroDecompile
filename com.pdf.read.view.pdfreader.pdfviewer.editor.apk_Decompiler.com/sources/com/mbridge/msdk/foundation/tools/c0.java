package com.mbridge.msdk.foundation.tools;

import com.mbridge.msdk.MBridgeConstans;
import java.util.concurrent.Executor;

public class c0 implements Executor {
    private Runnable a;

    /* renamed from: b  reason: collision with root package name */
    private Runnable f5628b;

    public class a implements Runnable {
        final /* synthetic */ Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        public void run() {
            try {
                this.a.run();
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("LimitExecutor", e.getMessage());
                }
            } finally {
                c0.this.a();
            }
        }
    }

    public synchronized void execute(Runnable runnable) {
        try {
            if (this.a == null) {
                this.a = a(runnable);
                a0.a().execute(this.a);
            } else if (this.f5628b == null) {
                this.f5628b = a(runnable);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private Runnable a(Runnable runnable) {
        return new a(runnable);
    }

    /* access modifiers changed from: private */
    public synchronized void a() {
        Runnable runnable = this.f5628b;
        this.a = runnable;
        this.f5628b = null;
        if (runnable != null) {
            a0.a().execute(this.a);
        }
    }
}
