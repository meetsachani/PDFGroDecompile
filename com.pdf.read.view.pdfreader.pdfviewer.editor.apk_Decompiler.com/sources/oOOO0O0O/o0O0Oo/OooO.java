package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.ap$b;
import java.util.Arrays;

public final class OooO {
    public static final OooO BsUTWEAMAI;
    public static final OooO DxDJysLV5r;
    public static final OooO HISPj7KHQ7;
    public static final OooO Wja3o2vx62;
    public static final OooO eyd3OXAZgV;
    private ap$b f;
    /* access modifiers changed from: private */
    public OooOO0 g;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooO] */
    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooO] */
    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooO] */
    /* JADX WARNING: type inference failed for: r1v3, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooO] */
    /* JADX WARNING: type inference failed for: r1v4, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooO] */
    static {
        ap$b ap_b = ap$b.NOT_FOUND;
        ? obj = new Object();
        obj.f = ap_b;
        HISPj7KHQ7 = obj;
        ap$b ap_b2 = ap$b.CLOSED;
        ? obj2 = new Object();
        obj2.f = ap_b2;
        Wja3o2vx62 = obj2;
        ap$b ap_b3 = ap$b.NOT_CLOSED;
        ? obj3 = new Object();
        obj3.f = ap_b3;
        eyd3OXAZgV = obj3;
        ap$b ap_b4 = ap$b.TOO_LARGE;
        ? obj4 = new Object();
        obj4.f = ap_b4;
        DxDJysLV5r = obj4;
        ap$b ap_b5 = ap$b.OTHER;
        ? obj5 = new Object();
        obj5.f = ap_b5;
        BsUTWEAMAI = obj5;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooO] */
    public static OooO Wja3o2vx62(OooOO0 oooOO0) {
        ap$b ap_b = ap$b.INCORRECT_OFFSET;
        ? obj = new Object();
        obj.f = ap_b;
        obj.g = oooOO0;
        return obj;
    }

    public final OooOO0 BsUTWEAMAI() {
        if (this.f == ap$b.INCORRECT_OFFSET) {
            return this.g;
        }
        throw new IllegalStateException("Invalid tag: required Tag.INCORRECT_OFFSET, but was Tag." + this.f.name());
    }

    public final boolean DxDJysLV5r() {
        return this.f == ap$b.INCORRECT_OFFSET;
    }

    public final ap$b HISPj7KHQ7() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof OooO)) {
            return false;
        }
        OooO oooO = (OooO) obj;
        ap$b ap_b = this.f;
        if (ap_b != oooO.f) {
            return false;
        }
        switch (C3882OooO0oo.HISPj7KHQ7[ap_b.ordinal()]) {
            case 1:
                return true;
            case 2:
                OooOO0 oooOO0 = this.g;
                OooOO0 oooOO02 = oooO.g;
                return oooOO0 == oooOO02 || oooOO0.equals(oooOO02);
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f, this.g});
    }

    public final String toString() {
        return C3911R7N8DF4OVS.DxDJysLV5r.eyd3OXAZgV(this, false);
    }
}
