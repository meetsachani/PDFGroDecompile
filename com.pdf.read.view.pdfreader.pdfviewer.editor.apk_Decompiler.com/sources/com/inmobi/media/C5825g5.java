package com.inmobi.media;

import android.content.Context;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.g5  reason: case insensitive filesystem */
public final class C5825g5 implements C5810f5 {
    public Ca a;

    /* renamed from: b  reason: collision with root package name */
    public final C5787dc f4498b;

    public C5825g5(Context context, double d, B6 b6, boolean z, boolean z2, int i, long j, boolean z3) {
        Context context2 = context;
        C8255OooO0o0.OooOOO0(context, "context");
        B6 b62 = b6;
        C8255OooO0o0.OooOOO0(b6, "logLevel");
        if (!z2) {
            this.f4498b = new C5787dc();
        }
        if (!z) {
            Ca ca = new Ca(context, d, b6, j, i, z3);
            this.a = ca;
            CopyOnWriteArrayList copyOnWriteArrayList = K6.a;
            Objects.toString(ca);
            K6.a.add(new WeakReference(ca));
        }
    }

    public final void a(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        Ca ca = this.a;
        if (ca != null) {
            ca.a(B6.DEBUG, str, str2);
        }
    }

    public final void b(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        Ca ca = this.a;
        if (ca != null) {
            ca.a(B6.ERROR, str, str2);
        }
    }

    public final void c(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        Ca ca = this.a;
        if (ca != null) {
            ca.a(B6.INFO, str, str2);
        }
    }

    public final void d(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        Ca ca = this.a;
        if (ca != null) {
            ca.a(B6.STATE, str, str2);
        }
        if (this.f4498b != null) {
            C8255OooO0o0.OooOOO0("STATE_CHANGE: ".concat(str2), "message");
        }
    }

    public final void e(String str, String str2) {
        C8255OooO0o0.OooOOO0(str, "key");
        C8255OooO0o0.OooOOO0(str2, "value");
        Ca ca = this.a;
        if (ca != null) {
            Objects.toString(ca.i);
            if (!ca.i.get()) {
                ca.h.put(str, str2);
            }
        }
    }

    public final void a(String str, String str2, Exception exc) {
        C8255OooO0o0.OooOOO0(str, "tag");
        C8255OooO0o0.OooOOO0(str2, "message");
        C8255OooO0o0.OooOOO0(exc, "error");
        Ca ca = this.a;
        if (ca != null) {
            B6 b6 = B6.ERROR;
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str2, "\nError: ");
            OooOO0o.append(C6887OooO0oo.OoooOO0(exc));
            ca.a(b6, str, OooOO0o.toString());
        }
    }

    public final void b() {
        Ca ca = this.a;
        if (ca != null) {
            ca.a();
        }
    }

    public final void a(boolean z) {
        Ca ca = this.a;
        if (ca != null) {
            Objects.toString(ca.i);
            if (!ca.i.get()) {
                ca.d = z;
            }
        }
        if (!z) {
            Ca ca2 = this.a;
            if (ca2 == null || !ca2.f.a()) {
                CopyOnWriteArrayList copyOnWriteArrayList = K6.a;
                J6.a(this.a);
                this.a = null;
            }
        }
    }

    public final void a() {
        Ca ca = this.a;
        if (ca != null) {
            ca.b();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = K6.a;
        J6.a(this.a);
    }
}
