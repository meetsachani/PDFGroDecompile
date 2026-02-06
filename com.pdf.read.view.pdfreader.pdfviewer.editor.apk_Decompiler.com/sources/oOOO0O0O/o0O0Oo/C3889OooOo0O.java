package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.d$b;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0oO.OooOo0O  reason: case insensitive filesystem */
public final class C3889OooOo0O {
    public static final C3889OooOo0O HISPj7KHQ7;
    public static final C3889OooOo0O Wja3o2vx62;
    public static final C3889OooOo0O eyd3OXAZgV;
    private d$b d;
    /* access modifiers changed from: private */
    public C3906Oooo0oo e;
    /* access modifiers changed from: private */
    public C3884OooOOOo f;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOo0O] */
    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOo0O] */
    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOo0O] */
    static {
        d$b d_b = d$b.TOO_MANY_WRITE_OPERATIONS;
        ? obj = new Object();
        obj.d = d_b;
        HISPj7KHQ7 = obj;
        d$b d_b2 = d$b.TOO_MANY_FILES;
        ? obj2 = new Object();
        obj2.d = d_b2;
        Wja3o2vx62 = obj2;
        d$b d_b3 = d$b.OTHER;
        ? obj3 = new Object();
        obj3.d = d_b3;
        eyd3OXAZgV = obj3;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOo0O] */
    public static C3889OooOo0O Wja3o2vx62(C3884OooOOOo oooOOOo) {
        if (oooOOOo != null) {
            d$b d_b = d$b.PATH_WRITE;
            ? obj = new Object();
            obj.d = d_b;
            obj.f = oooOOOo;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOo0O] */
    public static C3889OooOo0O eyd3OXAZgV(C3906Oooo0oo oooo0oo) {
        if (oooo0oo != null) {
            d$b d_b = d$b.PATH_LOOKUP;
            ? obj = new Object();
            obj.d = d_b;
            obj.e = oooo0oo;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    public final d$b HISPj7KHQ7() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3889OooOo0O)) {
            return false;
        }
        C3889OooOo0O oooOo0O = (C3889OooOo0O) obj;
        d$b d_b = this.d;
        if (d_b != oooOo0O.d) {
            return false;
        }
        int i = C3888OooOo0.HISPj7KHQ7[d_b.ordinal()];
        if (i == 1) {
            C3906Oooo0oo oooo0oo = this.e;
            C3906Oooo0oo oooo0oo2 = oooOo0O.e;
            return oooo0oo == oooo0oo2 || oooo0oo.equals(oooo0oo2);
        } else if (i != 2) {
            return i == 3 || i == 4 || i == 5;
        } else {
            C3884OooOOOo oooOOOo = this.f;
            C3884OooOOOo oooOOOo2 = oooOo0O.f;
            return oooOOOo == oooOOOo2 || oooOOOo.equals(oooOOOo2);
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.d, this.e, this.f});
    }

    public final String toString() {
        return C3911R7N8DF4OVS.cWbN6pumKk.eyd3OXAZgV(this, false);
    }
}
