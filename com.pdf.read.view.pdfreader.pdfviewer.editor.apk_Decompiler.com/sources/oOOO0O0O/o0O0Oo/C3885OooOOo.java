package oOOO0O0O.o0O0oO;

import com.dropbox.core.e.g.ay$b;
import java.util.Arrays;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0O0oO.OooOOo  reason: case insensitive filesystem */
public final class C3885OooOOo {
    public static final C3885OooOOo HISPj7KHQ7;
    public static final C3885OooOOo Wja3o2vx62;
    private ay$b c;
    /* access modifiers changed from: private */
    public String d;

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOOo] */
    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOOo] */
    static {
        ay$b ay_b = ay$b.ADD;
        ? obj = new Object();
        obj.c = ay_b;
        HISPj7KHQ7 = obj;
        ay$b ay_b2 = ay$b.OVERWRITE;
        ? obj2 = new Object();
        obj2.c = ay_b2;
        Wja3o2vx62 = obj2;
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.o0O0oO.OooOOo] */
    public static C3885OooOOo eyd3OXAZgV(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Value is null");
        } else if (str.length() < 9) {
            throw new IllegalArgumentException("String is shorter than 9");
        } else if (Pattern.matches("[0-9a-f]+", str)) {
            ay$b ay_b = ay$b.UPDATE;
            ? obj = new Object();
            obj.c = ay_b;
            obj.d = str;
            return obj;
        } else {
            throw new IllegalArgumentException("String does not match pattern");
        }
    }

    public final ay$b HISPj7KHQ7() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3885OooOOo)) {
            return false;
        }
        C3885OooOOo oooOOo = (C3885OooOOo) obj;
        ay$b ay_b = this.c;
        if (ay_b != oooOOo.c) {
            return false;
        }
        int i = C3886OooOOo0.HISPj7KHQ7[ay_b.ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        if (i != 3) {
            return false;
        }
        String str = this.d;
        String str2 = oooOOo.d;
        return str == str2 || str.equals(str2);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.c, this.d});
    }

    public final String toString() {
        return C3911R7N8DF4OVS.R7N8DF4OVS.eyd3OXAZgV(this, false);
    }
}
