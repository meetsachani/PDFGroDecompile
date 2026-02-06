package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.ac$b;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0oO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C3914cWbN6pumKk {
    public static final C3914cWbN6pumKk BsUTWEAMAI = Wja3o2vx62(ac$b.DUPLICATED_OR_NESTED_PATHS);
    public static final C3914cWbN6pumKk DxDJysLV5r = Wja3o2vx62(ac$b.TOO_MANY_FILES);
    public static final C3914cWbN6pumKk HISPj7KHQ7 = Wja3o2vx62(ac$b.CANT_COPY_SHARED_FOLDER);
    public static final C3914cWbN6pumKk OyIbF7L6XB = Wja3o2vx62(ac$b.OTHER);
    public static final C3914cWbN6pumKk R7N8DF4OVS = Wja3o2vx62(ac$b.CANT_TRANSFER_OWNERSHIP);
    public static final C3914cWbN6pumKk SJowARcXwM = Wja3o2vx62(ac$b.INTERNAL_ERROR);
    public static final C3914cWbN6pumKk Wja3o2vx62 = Wja3o2vx62(ac$b.CANT_NEST_SHARED_FOLDER);
    public static final C3914cWbN6pumKk cWbN6pumKk = Wja3o2vx62(ac$b.INSUFFICIENT_QUOTA);
    public static final C3914cWbN6pumKk eyd3OXAZgV = Wja3o2vx62(ac$b.CANT_MOVE_FOLDER_INTO_ITSELF);
    private ac$b j;
    /* access modifiers changed from: private */
    public C3906Oooo0oo k;
    /* access modifiers changed from: private */
    public C3884OooOOOo l;
    /* access modifiers changed from: private */
    public C3884OooOOOo m;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.cWbN6pumKk] */
    public static C3914cWbN6pumKk DxDJysLV5r(C3906Oooo0oo oooo0oo) {
        if (oooo0oo != null) {
            ac$b ac_b = ac$b.FROM_LOOKUP;
            ? obj = new Object();
            obj.j = ac_b;
            obj.k = oooo0oo;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.cWbN6pumKk] */
    public static C3914cWbN6pumKk R7N8DF4OVS(C3884OooOOOo oooOOOo) {
        if (oooOOOo != null) {
            ac$b ac_b = ac$b.TO;
            ? obj = new Object();
            obj.j = ac_b;
            obj.m = oooOOOo;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.cWbN6pumKk] */
    public static C3914cWbN6pumKk Wja3o2vx62(ac$b ac_b) {
        ? obj = new Object();
        obj.j = ac_b;
        return obj;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.cWbN6pumKk] */
    public static C3914cWbN6pumKk eyd3OXAZgV(C3884OooOOOo oooOOOo) {
        if (oooOOOo != null) {
            ac$b ac_b = ac$b.FROM_WRITE;
            ? obj = new Object();
            obj.j = ac_b;
            obj.l = oooOOOo;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    public final ac$b HISPj7KHQ7() {
        return this.j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3914cWbN6pumKk)) {
            return false;
        }
        C3914cWbN6pumKk cwbn6pumkk = (C3914cWbN6pumKk) obj;
        ac$b ac_b = this.j;
        if (ac_b != cwbn6pumkk.j) {
            return false;
        }
        switch (C3872BsUTWEAMAI.HISPj7KHQ7[ac_b.ordinal()]) {
            case 1:
                C3906Oooo0oo oooo0oo = this.k;
                C3906Oooo0oo oooo0oo2 = cwbn6pumkk.k;
                return oooo0oo == oooo0oo2 || oooo0oo.equals(oooo0oo2);
            case 2:
                C3884OooOOOo oooOOOo = this.l;
                C3884OooOOOo oooOOOo2 = cwbn6pumkk.l;
                return oooOOOo == oooOOOo2 || oooOOOo.equals(oooOOOo2);
            case 3:
                C3884OooOOOo oooOOOo3 = this.m;
                C3884OooOOOo oooOOOo4 = cwbn6pumkk.m;
                return oooOOOo3 == oooOOOo4 || oooOOOo3.equals(oooOOOo4);
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                return true;
            default:
                return false;
        }
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.j, this.k, this.l, this.m});
    }

    public final String toString() {
        return C3911R7N8DF4OVS.Wja3o2vx62.eyd3OXAZgV(this, false);
    }
}
