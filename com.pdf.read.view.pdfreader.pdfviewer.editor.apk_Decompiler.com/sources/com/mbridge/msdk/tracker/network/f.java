package com.mbridge.msdk.tracker.network;

import android.os.Handler;
import java.util.concurrent.Executor;

public class f implements w {
    private final Executor a;

    public class a implements Executor {
        final /* synthetic */ Handler a;

        public a(Handler handler) {
            this.a = handler;
        }

        public void execute(Runnable runnable) {
            this.a.post(runnable);
        }
    }

    public static class b implements Runnable {
        private final t a;

        /* renamed from: b  reason: collision with root package name */
        private final v f6016b;
        private final Runnable c;

        public b(t tVar, v vVar, Runnable runnable) {
            this.a = tVar;
            this.f6016b = vVar;
            this.c = runnable;
        }

        public void run() {
            if (this.a.v()) {
                this.a.c("canceled-at-delivery");
                return;
            }
            if (this.f6016b.a()) {
                this.a.a(this.f6016b.a);
            } else {
                this.a.b(this.f6016b.c);
            }
            if (this.f6016b.d) {
                this.a.a("intermediate-response");
            } else {
                this.a.c("done");
            }
            Runnable runnable = this.c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    public f(Handler handler) {
        this.a = new a(handler);
    }

    public void a(t<?> tVar, v<?> vVar) {
        a(tVar, vVar, (Runnable) null);
    }

    public void a(t<?> tVar, v<?> vVar, Runnable runnable) {
        tVar.w();
        tVar.a("post-response");
        this.a.execute(new b(tVar, vVar, runnable));
    }

    public f(Executor executor) {
        this.a = executor;
    }

    public void a(t<?> tVar, b0 b0Var) {
        tVar.a("post-error");
        this.a.execute(new b(tVar, v.a(b0Var), (Runnable) null));
    }
}
