package oOOO0O0O.o0O0oO;

import java.util.Arrays;
import java.util.regex.Pattern;

/* renamed from: oOOO0O0O.o0O0oO.OooOooo  reason: case insensitive filesystem */
public final class C3897OooOooo extends C3910OyIbF7L6XB {
    public final boolean BsUTWEAMAI;
    public final boolean DxDJysLV5r;
    public final String Wja3o2vx62;
    public final String eyd3OXAZgV;

    public C3897OooOooo(String str, String str2, boolean z, boolean z2, boolean z3) {
        super(z);
        if (str == null || Pattern.matches("[-_0-9a-zA-Z:]+", str)) {
            this.Wja3o2vx62 = str;
            if (str2 == null || Pattern.matches("[-_0-9a-zA-Z:]+", str2)) {
                this.eyd3OXAZgV = str2;
                this.DxDJysLV5r = z2;
                this.BsUTWEAMAI = z3;
                return;
            }
            throw new IllegalArgumentException("String 'sharedFolderId' does not match pattern");
        }
        throw new IllegalArgumentException("String 'parentSharedFolderId' does not match pattern");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x001c, code lost:
        r2 = r4.Wja3o2vx62;
        r3 = r5.Wja3o2vx62;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002a, code lost:
        r2 = r4.eyd3OXAZgV;
        r3 = r5.eyd3OXAZgV;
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
            java.lang.Class<oOOO0O0O.o0O0oO.OooOooo> r3 = oOOO0O0O.o0O0oO.C3897OooOooo.class
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0047
            oOOO0O0O.o0O0oO.OooOooo r5 = (oOOO0O0O.o0O0oO.C3897OooOooo) r5
            boolean r2 = r4.HISPj7KHQ7
            boolean r3 = r5.HISPj7KHQ7
            if (r2 != r3) goto L_0x0045
            java.lang.String r2 = r4.Wja3o2vx62
            java.lang.String r3 = r5.Wja3o2vx62
            if (r2 == r3) goto L_0x002a
            if (r2 == 0) goto L_0x0045
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0045
        L_0x002a:
            java.lang.String r2 = r4.eyd3OXAZgV
            java.lang.String r3 = r5.eyd3OXAZgV
            if (r2 == r3) goto L_0x0038
            if (r2 == 0) goto L_0x0045
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L_0x0045
        L_0x0038:
            boolean r2 = r4.DxDJysLV5r
            boolean r3 = r5.DxDJysLV5r
            if (r2 != r3) goto L_0x0045
            boolean r2 = r4.BsUTWEAMAI
            boolean r5 = r5.BsUTWEAMAI
            if (r2 != r5) goto L_0x0045
            goto L_0x0046
        L_0x0045:
            r0 = r1
        L_0x0046:
            return r0
        L_0x0047:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0O0oO.C3897OooOooo.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (super.hashCode() * 31) + Arrays.hashCode(new Object[]{this.Wja3o2vx62, this.eyd3OXAZgV, Boolean.valueOf(this.DxDJysLV5r), Boolean.valueOf(this.BsUTWEAMAI)});
    }

    public final String toString() {
        return C3874HISPj7KHQ7.OooOO0o.eyd3OXAZgV(this, false);
    }
}
