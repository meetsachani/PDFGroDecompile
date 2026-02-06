package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.p$b;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0oO.Oooo00o  reason: case insensitive filesystem */
public final class C3900Oooo00o {
    private p$b a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public C3906Oooo0oo f4123b;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.Oooo00o] */
    public static C3900Oooo00o Wja3o2vx62(C3906Oooo0oo oooo0oo) {
        if (oooo0oo != null) {
            p$b p_b = p$b.PATH;
            ? obj = new Object();
            obj.a = p_b;
            obj.f4123b = oooo0oo;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    public final p$b HISPj7KHQ7() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3900Oooo00o)) {
            return false;
        }
        C3900Oooo00o oooo00o = (C3900Oooo00o) obj;
        p$b p_b = this.a;
        if (p_b != oooo00o.a || C3899Oooo00O.HISPj7KHQ7[p_b.ordinal()] != 1) {
            return false;
        }
        C3906Oooo0oo oooo0oo = this.f4123b;
        C3906Oooo0oo oooo0oo2 = oooo00o.f4123b;
        return oooo0oo == oooo0oo2 || oooo0oo.equals(oooo0oo2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.f4123b});
    }

    public final String toString() {
        return C3911R7N8DF4OVS.OyIbF7L6XB.eyd3OXAZgV(this, false);
    }
}
