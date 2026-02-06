package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.t$b;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0oO.Oooo0o0  reason: case insensitive filesystem */
public final class C3904Oooo0o0 {
    public static final C3904Oooo0o0 HISPj7KHQ7;

    /* renamed from: b  reason: collision with root package name */
    private t$b f4124b;
    /* access modifiers changed from: private */
    public C3906Oooo0oo c;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0O0oO.Oooo0o0, java.lang.Object] */
    static {
        t$b t_b = t$b.OTHER;
        ? obj = new Object();
        obj.f4124b = t_b;
        HISPj7KHQ7 = obj;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0O0oO.Oooo0o0, java.lang.Object] */
    public static C3904Oooo0o0 Wja3o2vx62(C3906Oooo0oo oooo0oo) {
        if (oooo0oo != null) {
            t$b t_b = t$b.PATH;
            ? obj = new Object();
            obj.f4124b = t_b;
            obj.c = oooo0oo;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    public final t$b HISPj7KHQ7() {
        return this.f4124b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3904Oooo0o0)) {
            return false;
        }
        C3904Oooo0o0 oooo0o0 = (C3904Oooo0o0) obj;
        t$b t_b = this.f4124b;
        if (t_b != oooo0o0.f4124b) {
            return false;
        }
        int i = C3902Oooo0OO.HISPj7KHQ7[t_b.ordinal()];
        if (i != 1) {
            return i == 2;
        }
        C3906Oooo0oo oooo0oo = this.c;
        C3906Oooo0oo oooo0oo2 = oooo0o0.c;
        return oooo0oo == oooo0oo2 || oooo0oo.equals(oooo0oo2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4124b, this.c});
    }

    public final String toString() {
        return C3911R7N8DF4OVS.OooO00o.eyd3OXAZgV(this, false);
    }
}
