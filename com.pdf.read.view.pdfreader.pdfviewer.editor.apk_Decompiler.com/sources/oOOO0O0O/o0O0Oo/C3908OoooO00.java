package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.x$b;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0oO.OoooO00  reason: case insensitive filesystem */
public final class C3908OoooO00 {
    public static final C3908OoooO00 HISPj7KHQ7;

    /* renamed from: b  reason: collision with root package name */
    private x$b f4125b;
    /* access modifiers changed from: private */
    public C3907OoooO0 c;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OoooO00] */
    static {
        x$b x_b = x$b.PENDING;
        ? obj = new Object();
        obj.f4125b = x_b;
        HISPj7KHQ7 = obj;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OoooO00] */
    public static C3908OoooO00 Wja3o2vx62(C3907OoooO0 ooooO0) {
        if (ooooO0 != null) {
            x$b x_b = x$b.METADATA;
            ? obj = new Object();
            obj.f4125b = x_b;
            obj.c = ooooO0;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    public final x$b HISPj7KHQ7() {
        return this.f4125b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3908OoooO00)) {
            return false;
        }
        C3908OoooO00 ooooO00 = (C3908OoooO00) obj;
        x$b x_b = this.f4125b;
        if (x_b != ooooO00.f4125b) {
            return false;
        }
        int i = C3898Oooo.HISPj7KHQ7[x_b.ordinal()];
        if (i == 1) {
            return true;
        }
        if (i != 2) {
            return false;
        }
        C3907OoooO0 ooooO0 = this.c;
        C3907OoooO0 ooooO02 = ooooO00.c;
        return ooooO0 == ooooO02 || ooooO0.equals(ooooO02);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f4125b, this.c});
    }

    public final String toString() {
        return C3911R7N8DF4OVS.OooO0OO.eyd3OXAZgV(this, false);
    }
}
