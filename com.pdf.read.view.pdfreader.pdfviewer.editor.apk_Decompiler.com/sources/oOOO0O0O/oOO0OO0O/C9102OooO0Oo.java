package oOOO0O0O.oOO0oO0O;

import java.util.Arrays;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;
import org.bouncycastle.pqc.crypto.lms.Wja3o2vx62;

/* renamed from: oOOO0O0O.oOO0oO0O.OooO0Oo  reason: case insensitive filesystem */
public final class C9102OooO0Oo implements C9191DxDJysLV5r {
    private final cWbN6pumKk otsSignature;
    private final Wja3o2vx62 parameter;
    private final int q;
    private final byte[][] y;

    public C9102OooO0Oo(int i, cWbN6pumKk cwbn6pumkk, Wja3o2vx62 wja3o2vx62, byte[][] bArr) {
        this.q = i;
        this.otsSignature = cwbn6pumkk;
        this.parameter = wja3o2vx62;
        this.y = bArr;
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oOO0oO0O.C9102OooO0Oo HISPj7KHQ7(java.lang.Object r7) {
        /*
            boolean r0 = r7 instanceof oOOO0O0O.oOO0oO0O.C9102OooO0Oo
            if (r0 == 0) goto L_0x0007
            oOOO0O0O.oOO0oO0O.OooO0Oo r7 = (oOOO0O0O.oOO0oO0O.C9102OooO0Oo) r7
            return r7
        L_0x0007:
            boolean r0 = r7 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x003b
            r0 = r7
            java.io.DataInputStream r0 = (java.io.DataInputStream) r0
            int r1 = r0.readInt()
            oOOO0O0O.oOO0oO0O.cWbN6pumKk r7 = oOOO0O0O.oOO0oO0O.cWbN6pumKk.HISPj7KHQ7(r7)
            int r2 = r0.readInt()
            org.bouncycastle.pqc.crypto.lms.Wja3o2vx62 r2 = org.bouncycastle.pqc.crypto.lms.Wja3o2vx62.BsUTWEAMAI(r2)
            int r3 = r2.eyd3OXAZgV()
            byte[][] r4 = new byte[r3][]
            r5 = 0
        L_0x0025:
            if (r5 >= r3) goto L_0x0035
            int r6 = r2.DxDJysLV5r()
            byte[] r6 = new byte[r6]
            r4[r5] = r6
            r0.readFully(r6)
            int r5 = r5 + 1
            goto L_0x0025
        L_0x0035:
            oOOO0O0O.oOO0oO0O.OooO0Oo r0 = new oOOO0O0O.oOO0oO0O.OooO0Oo
            r0.<init>(r1, r7, r2, r4)
            return r0
        L_0x003b:
            boolean r0 = r7 instanceof byte[]
            if (r0 == 0) goto L_0x005e
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x0057 }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x0057 }
            byte[] r7 = (byte[]) r7     // Catch:{ all -> 0x0057 }
            r2.<init>(r7)     // Catch:{ all -> 0x0057 }
            r1.<init>(r2)     // Catch:{ all -> 0x0057 }
            oOOO0O0O.oOO0oO0O.OooO0Oo r7 = HISPj7KHQ7(r1)     // Catch:{ all -> 0x0054 }
            r1.close()
            return r7
        L_0x0054:
            r7 = move-exception
            r0 = r1
            goto L_0x0058
        L_0x0057:
            r7 = move-exception
        L_0x0058:
            if (r0 == 0) goto L_0x005d
            r0.close()
        L_0x005d:
            throw r7
        L_0x005e:
            boolean r0 = r7 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x006d
            java.io.InputStream r7 = (java.io.InputStream) r7
            byte[] r7 = oOOO0O0O.oOOO0.C9185HISPj7KHQ7.HISPj7KHQ7(r7)
            oOOO0O0O.oOO0oO0O.OooO0Oo r7 = HISPj7KHQ7(r7)
            return r7
        L_0x006d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "cannot parse "
            java.lang.String r7 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0O0(r7, r1)
            r0.<init>(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0oO0O.C9102OooO0Oo.HISPj7KHQ7(java.lang.Object):oOOO0O0O.oOO0oO0O.OooO0Oo");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C9102OooO0Oo.class != obj.getClass()) {
            return false;
        }
        C9102OooO0Oo oooO0Oo = (C9102OooO0Oo) obj;
        if (this.q != oooO0Oo.q) {
            return false;
        }
        cWbN6pumKk cwbn6pumkk = this.otsSignature;
        if (cwbn6pumkk == null ? oooO0Oo.otsSignature != null : !cwbn6pumkk.equals(oooO0Oo.otsSignature)) {
            return false;
        }
        Wja3o2vx62 wja3o2vx62 = this.parameter;
        if (wja3o2vx62 == null ? oooO0Oo.parameter == null : wja3o2vx62.equals(oooO0Oo.parameter)) {
            return Arrays.deepEquals(this.y, oooO0Oo.y);
        }
        return false;
    }

    public final byte[] getEncoded() {
        C9101HISPj7KHQ7 hISPj7KHQ7 = new C9101HISPj7KHQ7();
        hISPj7KHQ7.SJowARcXwM(this.q);
        hISPj7KHQ7.DxDJysLV5r(this.otsSignature.getEncoded());
        hISPj7KHQ7.SJowARcXwM(this.parameter.R7N8DF4OVS());
        hISPj7KHQ7.BsUTWEAMAI(this.y);
        return hISPj7KHQ7.Wja3o2vx62();
    }

    public final int hashCode() {
        int i = this.q * 31;
        cWbN6pumKk cwbn6pumkk = this.otsSignature;
        int i2 = 0;
        int hashCode = (i + (cwbn6pumkk != null ? cwbn6pumkk.hashCode() : 0)) * 31;
        Wja3o2vx62 wja3o2vx62 = this.parameter;
        if (wja3o2vx62 != null) {
            i2 = wja3o2vx62.hashCode();
        }
        return Arrays.deepHashCode(this.y) + ((hashCode + i2) * 31);
    }
}
