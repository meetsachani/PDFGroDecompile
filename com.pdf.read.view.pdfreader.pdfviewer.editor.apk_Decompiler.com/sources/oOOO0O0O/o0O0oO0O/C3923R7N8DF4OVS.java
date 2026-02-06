package oOOO0O0O.o0O0oO0O;

import com.dropbox.core.e.e.c$b;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0oO0O.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3923R7N8DF4OVS {
    public static final C3923R7N8DF4OVS BsUTWEAMAI;
    public static final C3923R7N8DF4OVS DxDJysLV5r;
    public static final C3923R7N8DF4OVS HISPj7KHQ7;
    public static final C3923R7N8DF4OVS Wja3o2vx62;
    public static final C3923R7N8DF4OVS eyd3OXAZgV;
    private c$b f;
    /* access modifiers changed from: private */
    public String g;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0O0oO0O.R7N8DF4OVS, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0O0oO0O.R7N8DF4OVS, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o0O0oO0O.R7N8DF4OVS, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.o0O0oO0O.R7N8DF4OVS, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v4, types: [oOOO0O0O.o0O0oO0O.R7N8DF4OVS, java.lang.Object] */
    static {
        c$b c_b = c$b.NOT_FOUND;
        ? obj = new Object();
        obj.f = c_b;
        HISPj7KHQ7 = obj;
        c$b c_b2 = c$b.NOT_FILE;
        ? obj2 = new Object();
        obj2.f = c_b2;
        Wja3o2vx62 = obj2;
        c$b c_b3 = c$b.NOT_FOLDER;
        ? obj3 = new Object();
        obj3.f = c_b3;
        eyd3OXAZgV = obj3;
        c$b c_b4 = c$b.RESTRICTED_CONTENT;
        ? obj4 = new Object();
        obj4.f = c_b4;
        DxDJysLV5r = obj4;
        c$b c_b5 = c$b.OTHER;
        ? obj5 = new Object();
        obj5.f = c_b5;
        BsUTWEAMAI = obj5;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0O0oO0O.R7N8DF4OVS, java.lang.Object] */
    public static C3923R7N8DF4OVS eyd3OXAZgV(String str) {
        if (str != null) {
            c$b c_b = c$b.MALFORMED_PATH;
            ? obj = new Object();
            obj.f = c_b;
            obj.g = str;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    public final c$b HISPj7KHQ7() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3923R7N8DF4OVS)) {
            return false;
        }
        C3923R7N8DF4OVS r7n8df4ovs = (C3923R7N8DF4OVS) obj;
        c$b c_b = this.f;
        if (c_b != r7n8df4ovs.f) {
            return false;
        }
        switch (C3917BsUTWEAMAI.HISPj7KHQ7[c_b.ordinal()]) {
            case 1:
                String str = this.g;
                String str2 = r7n8df4ovs.g;
                return str == str2 || str.equals(str2);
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
        return C3927eyd3OXAZgV.eyd3OXAZgV.eyd3OXAZgV(this, false);
    }
}
