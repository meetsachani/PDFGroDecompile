package oOOO0O0O.o0O0oO0O;

import com.dropbox.core.e.e.b$b;
import java.util.Arrays;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0O0oO0O.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3918DxDJysLV5r {
    public static final C3918DxDJysLV5r BsUTWEAMAI;
    public static final C3918DxDJysLV5r DxDJysLV5r;
    public static final C3918DxDJysLV5r HISPj7KHQ7;
    public static final C3918DxDJysLV5r Wja3o2vx62;
    public static final C3918DxDJysLV5r eyd3OXAZgV;
    private b$b f;
    /* access modifiers changed from: private */
    public String g;
    /* access modifiers changed from: private */
    public C3923R7N8DF4OVS h;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0O0oO0O.DxDJysLV5r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0O0oO0O.DxDJysLV5r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.o0O0oO0O.DxDJysLV5r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v3, types: [oOOO0O0O.o0O0oO0O.DxDJysLV5r, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r1v4, types: [oOOO0O0O.o0O0oO0O.DxDJysLV5r, java.lang.Object] */
    static {
        b$b b_b = b$b.RESTRICTED_CONTENT;
        ? obj = new Object();
        obj.f = b_b;
        HISPj7KHQ7 = obj;
        b$b b_b2 = b$b.OTHER;
        ? obj2 = new Object();
        obj2.f = b_b2;
        Wja3o2vx62 = obj2;
        b$b b_b3 = b$b.UNSUPPORTED_FOLDER;
        ? obj3 = new Object();
        obj3.f = b_b3;
        eyd3OXAZgV = obj3;
        b$b b_b4 = b$b.PROPERTY_FIELD_TOO_LARGE;
        ? obj4 = new Object();
        obj4.f = b_b4;
        DxDJysLV5r = obj4;
        b$b b_b5 = b$b.DOES_NOT_FIT_TEMPLATE;
        ? obj5 = new Object();
        obj5.f = b_b5;
        BsUTWEAMAI = obj5;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0O0oO0O.DxDJysLV5r, java.lang.Object] */
    public static C3918DxDJysLV5r DxDJysLV5r(C3923R7N8DF4OVS r7n8df4ovs) {
        if (r7n8df4ovs != null) {
            b$b b_b = b$b.PATH;
            ? obj = new Object();
            obj.f = b_b;
            obj.h = r7n8df4ovs;
            return obj;
        }
        throw new IllegalArgumentException("Value is null");
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0O0oO0O.DxDJysLV5r, java.lang.Object] */
    public static C3918DxDJysLV5r eyd3OXAZgV(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Value is null");
        } else if (str.length() < 1) {
            throw new IllegalArgumentException("String is shorter than 1");
        } else if (Pattern.matches("(/|ptid:).*", str)) {
            b$b b_b = b$b.TEMPLATE_NOT_FOUND;
            ? obj = new Object();
            obj.f = b_b;
            obj.g = str;
            return obj;
        } else {
            throw new IllegalArgumentException("String does not match pattern");
        }
    }

    public final b$b HISPj7KHQ7() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof C3918DxDJysLV5r)) {
            return false;
        }
        C3918DxDJysLV5r dxDJysLV5r = (C3918DxDJysLV5r) obj;
        b$b b_b = this.f;
        if (b_b != dxDJysLV5r.f) {
            return false;
        }
        switch (C3925Wja3o2vx62.HISPj7KHQ7[b_b.ordinal()]) {
            case 1:
                String str = this.g;
                String str2 = dxDJysLV5r.g;
                return str == str2 || str.equals(str2);
            case 2:
            case 3:
                return true;
            case 4:
                C3923R7N8DF4OVS r7n8df4ovs = this.h;
                C3923R7N8DF4OVS r7n8df4ovs2 = dxDJysLV5r.h;
                return r7n8df4ovs == r7n8df4ovs2 || r7n8df4ovs.equals(r7n8df4ovs2);
            case 5:
            case 6:
            case 7:
                return true;
            default:
                return false;
        }
    }

    public final int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.f, this.g, this.h});
    }

    public final String toString() {
        return C3927eyd3OXAZgV.Wja3o2vx62.eyd3OXAZgV(this, false);
    }
}
