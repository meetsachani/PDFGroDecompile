package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.w$b;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0oO.Oooo0oo  reason: case insensitive filesystem */
public final class C3906Oooo0oo {
    public static final C3906Oooo0oo BsUTWEAMAI;
    public static final C3906Oooo0oo DxDJysLV5r;
    public static final C3906Oooo0oo HISPj7KHQ7;
    public static final C3906Oooo0oo Wja3o2vx62;
    public static final C3906Oooo0oo eyd3OXAZgV;
    private w$b f;
    /* access modifiers changed from: private */
    public String g;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0O0oO.Oooo0oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0O0oO.Oooo0oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o0O0oO.Oooo0oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.o0O0oO.Oooo0oo, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v4, types: [oOOO0O0O.o0O0oO.Oooo0oo, java.lang.Object] */
    static {
        w$b w_b = w$b.NOT_FOUND;
        ? obj = new Object();
        obj.f = w_b;
        HISPj7KHQ7 = obj;
        w$b w_b2 = w$b.NOT_FILE;
        ? obj2 = new Object();
        obj2.f = w_b2;
        Wja3o2vx62 = obj2;
        w$b w_b3 = w$b.NOT_FOLDER;
        ? obj3 = new Object();
        obj3.f = w_b3;
        eyd3OXAZgV = obj3;
        w$b w_b4 = w$b.RESTRICTED_CONTENT;
        ? obj4 = new Object();
        obj4.f = w_b4;
        DxDJysLV5r = obj4;
        w$b w_b5 = w$b.OTHER;
        ? obj5 = new Object();
        obj5.f = w_b5;
        BsUTWEAMAI = obj5;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0O0oO.Oooo0oo, java.lang.Object] */
    public static C3906Oooo0oo eyd3OXAZgV(String str) {
        w$b w_b = w$b.MALFORMED_PATH;
        ? obj = new Object();
        obj.f = w_b;
        obj.g = str;
        return obj;
    }

    public final w$b HISPj7KHQ7() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3906Oooo0oo)) {
            return false;
        }
        C3906Oooo0oo oooo0oo = (C3906Oooo0oo) obj;
        w$b w_b = this.f;
        if (w_b != oooo0oo.f) {
            return false;
        }
        switch (C3905Oooo0oO.HISPj7KHQ7[w_b.ordinal()]) {
            case 1:
                String str = this.g;
                String str2 = oooo0oo.g;
                if (str != str2) {
                    return str != null && str.equals(str2);
                }
                return true;
            case 2:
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
        return C3911R7N8DF4OVS.OooO0O0.eyd3OXAZgV(this, false);
    }
}
