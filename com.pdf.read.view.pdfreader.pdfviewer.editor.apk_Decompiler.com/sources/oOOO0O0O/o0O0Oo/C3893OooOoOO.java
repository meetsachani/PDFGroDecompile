package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.i$b;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0oO.OooOoOO  reason: case insensitive filesystem */
public final class C3893OooOoOO {
    public static final C3893OooOoOO HISPj7KHQ7;

    /* renamed from: b  reason: collision with root package name */
    private i$b f4122b;
    /* access modifiers changed from: private */
    public C3906Oooo0oo c;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOoOO] */
    static {
        i$b i_b = i$b.OTHER;
        ? obj = new Object();
        obj.f4122b = i_b;
        HISPj7KHQ7 = obj;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOoOO] */
    public static C3893OooOoOO Wja3o2vx62(C3906Oooo0oo oooo0oo) {
        if (oooo0oo != null) {
            i$b i_b = i$b.PATH;
            ? obj = new Object();
            obj.f4122b = i_b;
            obj.c = oooo0oo;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    public final i$b HISPj7KHQ7() {
        return this.f4122b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3893OooOoOO)) {
            return false;
        }
        C3893OooOoOO oooOoOO = (C3893OooOoOO) obj;
        i$b i_b = this.f4122b;
        if (i_b != oooOoOO.f4122b) {
            return false;
        }
        int i = C3891OooOoO.HISPj7KHQ7[i_b.ordinal()];
        if (i != 1) {
            return i == 2;
        }
        C3906Oooo0oo oooo0oo = this.c;
        C3906Oooo0oo oooo0oo2 = oooOoOO.c;
        return oooo0oo == oooo0oo2 || oooo0oo.equals(oooo0oo2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4122b, this.c});
    }

    public final String toString() {
        return C3911R7N8DF4OVS.SJowARcXwM.eyd3OXAZgV(this, false);
    }
}
