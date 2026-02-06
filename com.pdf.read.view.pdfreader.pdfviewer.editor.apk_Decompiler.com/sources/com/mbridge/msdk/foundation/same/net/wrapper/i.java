package com.mbridge.msdk.foundation.same.net.wrapper;

import android.os.Handler;
import android.os.Looper;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.tracker.network.b0;
import com.mbridge.msdk.tracker.network.g;
import com.mbridge.msdk.tracker.network.h;
import com.mbridge.msdk.tracker.network.j;
import com.mbridge.msdk.tracker.network.q;
import com.mbridge.msdk.tracker.network.v;
import java.util.List;

public class i<T> implements j<T> {
    /* access modifiers changed from: private */
    public final com.mbridge.msdk.foundation.same.net.b<T> a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f5588b = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        final /* synthetic */ v a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q f5589b;

        public a(v vVar, q qVar) {
            this.a = vVar;
            this.f5589b = qVar;
        }

        public void run() {
            try {
                if (i.this.a != null) {
                    i.this.a.onSuccess(i.this.a(this.a, this.f5589b));
                }
            } catch (Exception e) {
                o0.b("MBridgeRequestListenerWrapper", "onResponseSuccess error", e);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ v a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ q f5590b;

        public b(v vVar, q qVar) {
            this.a = vVar;
            this.f5590b = qVar;
        }

        public void run() {
            try {
                if (i.this.a != null) {
                    i.this.a.onError(i.this.a(this.a.c, this.f5590b));
                }
            } catch (Exception e) {
                o0.b("MBridgeRequestListenerWrapper", "onResponseError error", e);
            }
        }
    }

    public i(com.mbridge.msdk.foundation.same.net.b<T> bVar) {
        this.a = bVar;
    }

    public void b(h<T> hVar, v<T> vVar, q qVar) {
        o0.a("MBridgeRequestListenerWrapper", "onResponseError: " + vVar.c.a() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + vVar.c.getMessage());
        this.f5588b.post(new b(vVar, qVar));
    }

    /* access modifiers changed from: private */
    public e a(v<T> vVar, q qVar) {
        if (vVar == null) {
            return null;
        }
        return e.a(vVar.a, new com.mbridge.msdk.foundation.same.net.toolbox.a(qVar.a, qVar.f6021b, qVar.d));
    }

    public void a(h<T> hVar, v<T> vVar, q qVar) {
        o0.a("MBridgeRequestListenerWrapper", "onResponseSuccess: " + vVar.a);
        this.f5588b.post(new a(vVar, qVar));
    }

    /* access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.net.exception.a a(b0 b0Var, q qVar) {
        com.mbridge.msdk.foundation.same.net.toolbox.a aVar;
        if (b0Var == null) {
            return null;
        }
        if (qVar != null) {
            aVar = new com.mbridge.msdk.foundation.same.net.toolbox.a(qVar.a, qVar.f6021b, qVar.d);
        } else {
            aVar = new com.mbridge.msdk.foundation.same.net.toolbox.a(0, (byte[]) null, (List<g>) null);
        }
        if (b0Var.a() == 0) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(2, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 1) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(6, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 2) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(8, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 4) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(880041, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 5) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(8, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 6) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(15, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 7) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(7, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 8) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(10, aVar, b0Var.getMessage());
        }
        if (b0Var.a() == 9) {
            return new com.mbridge.msdk.foundation.same.net.exception.a(4, aVar, b0Var.getMessage());
        }
        return new com.mbridge.msdk.foundation.same.net.exception.a(2, aVar, b0Var.getMessage());
    }
}
