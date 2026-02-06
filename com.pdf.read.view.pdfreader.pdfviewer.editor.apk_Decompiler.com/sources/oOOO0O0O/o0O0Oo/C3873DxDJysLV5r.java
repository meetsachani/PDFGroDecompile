package oOOO0O0O.o0O0oO;

import java.util.Arrays;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0O0oO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3873DxDJysLV5r {
    public final boolean BsUTWEAMAI;
    public final boolean DxDJysLV5r;
    public final String HISPj7KHQ7;
    public final String Wja3o2vx62;
    public final boolean eyd3OXAZgV;

    public C3873DxDJysLV5r(String str, String str2, boolean z, boolean z2, boolean z3) {
        if (str == null) {
            throw new IllegalArgumentException("Required value for 'fromPath' is null");
        } else if (Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str)) {
            this.HISPj7KHQ7 = str;
            if (str2 == null) {
                throw new IllegalArgumentException("Required value for 'toPath' is null");
            } else if (Pattern.matches("(/(.|[\\r\\n])*)|(ns:[0-9]+(/.*)?)|(id:.*)", str2)) {
                this.Wja3o2vx62 = str2;
                this.eyd3OXAZgV = z;
                this.DxDJysLV5r = z2;
                this.BsUTWEAMAI = z3;
            } else {
                throw new IllegalArgumentException("String 'toPath' does not match pattern");
            }
        } else {
            throw new IllegalArgumentException("String 'fromPath' does not match pattern");
        }
    }

    public final int HISPj7KHQ7() {
        return Arrays.hashCode(new Object[]{this.HISPj7KHQ7, this.Wja3o2vx62});
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0022, code lost:
        r2 = r4.Wja3o2vx62;
        r3 = r5.Wja3o2vx62;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L_0x0004
            return r0
        L_0x0004:
            r1 = 0
            if (r5 != 0) goto L_0x0008
            return r1
        L_0x0008:
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<oOOO0O0O.o0O0oO.DxDJysLV5r> r3 = oOOO0O0O.o0O0oO.C3873DxDJysLV5r.class
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0043
            oOOO0O0O.o0O0oO.DxDJysLV5r r5 = (oOOO0O0O.o0O0oO.C3873DxDJysLV5r) r5
            java.lang.String r2 = r4.HISPj7KHQ7
            java.lang.String r3 = r5.HISPj7KHQ7
            if (r2 == r3) goto L_0x0022
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0041
        L_0x0022:
            java.lang.String r2 = r4.Wja3o2vx62
            java.lang.String r3 = r5.Wja3o2vx62
            if (r2 == r3) goto L_0x002e
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0041
        L_0x002e:
            boolean r2 = r4.eyd3OXAZgV
            boolean r3 = r5.eyd3OXAZgV
            if (r2 != r3) goto L_0x0041
            boolean r2 = r4.DxDJysLV5r
            boolean r3 = r5.DxDJysLV5r
            if (r2 != r3) goto L_0x0041
            boolean r2 = r4.BsUTWEAMAI
            boolean r5 = r5.BsUTWEAMAI
            if (r2 != r5) goto L_0x0041
            goto L_0x0042
        L_0x0041:
            r0 = r1
        L_0x0042:
            return r0
        L_0x0043:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oO.C3873DxDJysLV5r.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (HISPj7KHQ7() * 31) + Arrays.hashCode(new Object[]{Boolean.valueOf(this.eyd3OXAZgV), Boolean.valueOf(this.DxDJysLV5r), Boolean.valueOf(this.BsUTWEAMAI)});
    }

    public final String toString() {
        return C3874HISPj7KHQ7.DxDJysLV5r.eyd3OXAZgV(this, false);
    }
}
