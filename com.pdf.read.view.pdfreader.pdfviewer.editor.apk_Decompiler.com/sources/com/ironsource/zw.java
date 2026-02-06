package com.ironsource;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class zw {
    private final boolean a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f5394b;
    private final boolean c;

    public zw(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.f5394b = z2;
        this.c = z3;
    }

    public static /* synthetic */ zw a(zw zwVar, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 1) != 0) {
            z = zwVar.a;
        }
        if ((i & 2) != 0) {
            z2 = zwVar.f5394b;
        }
        if ((i & 4) != 0) {
            z3 = zwVar.c;
        }
        return zwVar.a(z, z2, z3);
    }

    public final boolean b() {
        return this.f5394b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean d() {
        return this.c;
    }

    public final boolean e() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zw)) {
            return false;
        }
        zw zwVar = (zw) obj;
        return this.a == zwVar.a && this.f5394b == zwVar.f5394b && this.c == zwVar.c;
    }

    public final boolean f() {
        return this.f5394b;
    }

    @NotNull
    public final JSONObject g() {
        JSONObject put = new JSONObject().put(ch.k, this.a).put(ch.l, this.f5394b).put(ch.m, this.c);
        C8255OooO0o0.OooOO0o(put, "JSONObject()\n        .pu…ts.IS_SHOWN_KEY, isShown)");
        return put;
    }

    public int hashCode() {
        boolean z = this.a;
        boolean z2 = true;
        if (z) {
            z = true;
        }
        int i = (z ? 1 : 0) * true;
        boolean z3 = this.f5394b;
        if (z3) {
            z3 = true;
        }
        int i2 = (i + (z3 ? 1 : 0)) * 31;
        boolean z4 = this.c;
        if (!z4) {
            z2 = z4;
        }
        return i2 + (z2 ? 1 : 0);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("ViewVisibilityParams(isVisible=");
        sb.append(this.a);
        sb.append(", isWindowVisible=");
        sb.append(this.f5394b);
        sb.append(", isShown=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.c, ')');
    }

    @NotNull
    public final zw a(boolean z, boolean z2, boolean z3) {
        return new zw(z, z2, z3);
    }

    public final boolean a() {
        return this.a;
    }
}
