package com.mbridge.msdk.tracker;

import android.util.Log;
import com.mbridge.msdk.tracker.network.b0;
import com.mbridge.msdk.tracker.network.f;
import com.mbridge.msdk.tracker.network.t;
import com.mbridge.msdk.tracker.network.u;
import com.mbridge.msdk.tracker.network.v;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class o {
    private r a;

    /* renamed from: b  reason: collision with root package name */
    private final int f6033b;
    private final p c;
    private final w d;
    private final int e;
    private u f;
    private final Executor g;

    public class a implements ThreadFactory {
        public a() {
        }

        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "MBridgeReportResponseThread");
        }
    }

    public static final class b implements v.a {
        private final r a;

        /* renamed from: b  reason: collision with root package name */
        private final t f6034b;

        public b(r rVar, t tVar) {
            this.a = rVar;
            this.f6034b = tVar;
        }

        public void a(b0 b0Var) {
            String str;
            int i;
            int i2;
            if (y.a((Object) this.a)) {
                if (b0Var != null) {
                    try {
                        i2 = b0Var.a();
                        i = b0Var.b();
                        str = b0Var.getMessage();
                    } catch (Exception e) {
                        if (a.a) {
                            Log.e("TrackManager", "onErrorResponse error", e);
                            return;
                        }
                        return;
                    }
                } else {
                    str = "";
                    i2 = 0;
                    i = 0;
                }
                this.a.a(this.f6034b, 0, "volleyError:" + i2 + ",responseCode:" + i + ",errorMessage:" + str);
            }
        }
    }

    public static final class c implements v.b {
        private final r a;

        /* renamed from: b  reason: collision with root package name */
        private final t f6035b;

        public c(r rVar, t tVar) {
            this.a = rVar;
            this.f6035b = tVar;
        }

        public void a(Object obj) {
            if (y.a((Object) this.a)) {
                try {
                    this.a.a(this.f6035b);
                } catch (Exception e) {
                    if (a.a) {
                        Log.e("TrackManager", "onResponse error", e);
                    }
                }
            }
        }
    }

    public o(int i, p pVar, w wVar, int i2) {
        this.f6033b = i;
        this.c = pVar;
        this.d = wVar;
        this.e = i2;
        this.g = new ThreadPoolExecutor(i, i, 20, TimeUnit.SECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
    }

    public void a(r rVar) {
        this.a = rVar;
    }

    public void b(t tVar, Map<String, String> map, boolean z) {
        if (y.b((Object) map)) {
            r rVar = this.a;
            if (rVar != null) {
                try {
                    rVar.a(tVar, 0, "params is null");
                } catch (Exception e2) {
                    if (a.a) {
                        Log.e("TrackManager", "send error", e2);
                    }
                }
            }
        } else {
            try {
                a();
                this.f.a(a(tVar, map, z));
            } catch (Exception e3) {
                if (a.a) {
                    Log.e("TrackManager", "send error", e3);
                }
                if (y.a((Object) this.a)) {
                    this.a.a(tVar, 0, e3.getMessage());
                }
            }
        }
    }

    private v<Object> a(t tVar, Map<String, String> map, boolean z) {
        v<Object> vVar;
        if (this.e == 1) {
            vVar = new v<>(this.c.c(), 1, this.c.a());
        } else {
            vVar = new v<>(this.c.c(), 1);
        }
        vVar.a(map);
        vVar.a(false);
        vVar.c(true);
        vVar.b(true);
        vVar.a(this.d);
        vVar.a(z ? t.a.c : t.a.f6023b);
        vVar.a((v.b<Object>) new c(this.a, tVar));
        vVar.a((v.a) new b(this.a, tVar));
        return vVar;
    }

    private void a() {
        if (!y.a((Object) this.f)) {
            u a2 = com.mbridge.msdk.tracker.network.toolbox.o.a(new com.mbridge.msdk.tracker.network.toolbox.b(this.c.b()), new f(this.g), this.f6033b, (com.mbridge.msdk.tracker.network.b) null);
            this.f = a2;
            a2.b();
        }
    }
}
