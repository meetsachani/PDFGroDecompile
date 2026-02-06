package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.am$b;
import java.util.Arrays;
import oOOO0O0O.o0O0oO0O.C3918DxDJysLV5r;

/* renamed from: oOOO0O0O.o0O0oO.OooO0oO  reason: case insensitive filesystem */
public final class C3881OooO0oO {
    public static final C3881OooO0oO HISPj7KHQ7;
    public static final C3881OooO0oO Wja3o2vx62;
    public static final C3881OooO0oO eyd3OXAZgV;
    private am$b d;
    /* access modifiers changed from: private */
    public OooO e;
    /* access modifiers changed from: private */
    public C3884OooOOOo f;
    /* access modifiers changed from: private */
    public C3918DxDJysLV5r g;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooO0oO] */
    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooO0oO] */
    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooO0oO] */
    static {
        am$b am_b = am$b.TOO_MANY_SHARED_FOLDER_TARGETS;
        ? obj = new Object();
        obj.d = am_b;
        HISPj7KHQ7 = obj;
        am$b am_b2 = am$b.TOO_MANY_WRITE_OPERATIONS;
        ? obj2 = new Object();
        obj2.d = am_b2;
        Wja3o2vx62 = obj2;
        am$b am_b3 = am$b.OTHER;
        ? obj3 = new Object();
        obj3.d = am_b3;
        eyd3OXAZgV = obj3;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooO0oO] */
    public static C3881OooO0oO DxDJysLV5r(C3918DxDJysLV5r dxDJysLV5r) {
        if (dxDJysLV5r != null) {
            am$b am_b = am$b.PROPERTIES_ERROR;
            ? obj = new Object();
            obj.d = am_b;
            obj.g = dxDJysLV5r;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooO0oO] */
    public static C3881OooO0oO Wja3o2vx62(OooO oooO) {
        if (oooO != null) {
            am$b am_b = am$b.LOOKUP_FAILED;
            ? obj = new Object();
            obj.d = am_b;
            obj.e = oooO;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooO0oO] */
    public static C3881OooO0oO eyd3OXAZgV(C3884OooOOOo oooOOOo) {
        if (oooOOOo != null) {
            am$b am_b = am$b.PATH;
            ? obj = new Object();
            obj.d = am_b;
            obj.f = oooOOOo;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    public final am$b HISPj7KHQ7() {
        return this.d;
    }

    public final OooO SJowARcXwM() {
        if (this.d == am$b.LOOKUP_FAILED) {
            return this.e;
        }
        throw new IllegalStateException("Invalid tag: required Tag.LOOKUP_FAILED, but was Tag." + this.d.name());
    }

    public final boolean cWbN6pumKk() {
        return this.d == am$b.LOOKUP_FAILED;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3881OooO0oO)) {
            return false;
        }
        C3881OooO0oO oooO0oO = (C3881OooO0oO) obj;
        am$b am_b = this.d;
        if (am_b != oooO0oO.d) {
            return false;
        }
        switch (C3879OooO0o.HISPj7KHQ7[am_b.ordinal()]) {
            case 1:
                OooO oooO = this.e;
                OooO oooO2 = oooO0oO.e;
                return oooO == oooO2 || oooO.equals(oooO2);
            case 2:
                C3884OooOOOo oooOOOo = this.f;
                C3884OooOOOo oooOOOo2 = oooO0oO.f;
                return oooOOOo == oooOOOo2 || oooOOOo.equals(oooOOOo2);
            case 3:
                C3918DxDJysLV5r dxDJysLV5r = this.g;
                C3918DxDJysLV5r dxDJysLV5r2 = oooO0oO.g;
                return dxDJysLV5r == dxDJysLV5r2 || dxDJysLV5r.equals(dxDJysLV5r2);
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.d, this.e, this.f, this.g});
    }

    public final String toString() {
        return C3911R7N8DF4OVS.eyd3OXAZgV.eyd3OXAZgV(this, false);
    }
}
