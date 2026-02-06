package oOOO0O0O.oOO0oO0O;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7;
import org.bouncycastle.pqc.crypto.lms.Wja3o2vx62;

public final class OooO0OO extends OyIbF7L6XB {
    private final byte[] I;
    private final byte[] T1;
    private final HISPj7KHQ7 lmOtsType;
    private final Wja3o2vx62 parameterSet;

    public OooO0OO(Wja3o2vx62 wja3o2vx62, HISPj7KHQ7 hISPj7KHQ7, byte[] bArr, byte[] bArr2) {
        super(false);
        this.parameterSet = wja3o2vx62;
        this.lmOtsType = hISPj7KHQ7;
        this.I = C3607eyd3OXAZgV.OooO0o(bArr2);
        this.T1 = C3607eyd3OXAZgV.OooO0o(bArr);
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0052  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oOO0oO0O.OooO0OO HISPj7KHQ7(java.lang.Object r4) {
        /*
            boolean r0 = r4 instanceof oOOO0O0O.oOO0oO0O.OooO0OO
            if (r0 == 0) goto L_0x0007
            oOOO0O0O.oOO0oO0O.OooO0OO r4 = (oOOO0O0O.oOO0oO0O.OooO0OO) r4
            return r4
        L_0x0007:
            boolean r0 = r4 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x0033
            java.io.DataInputStream r4 = (java.io.DataInputStream) r4
            int r0 = r4.readInt()
            org.bouncycastle.pqc.crypto.lms.Wja3o2vx62 r0 = org.bouncycastle.pqc.crypto.lms.Wja3o2vx62.BsUTWEAMAI(r0)
            int r1 = r4.readInt()
            org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7 r1 = org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7.R7N8DF4OVS(r1)
            r2 = 16
            byte[] r2 = new byte[r2]
            r4.readFully(r2)
            int r3 = r0.DxDJysLV5r()
            byte[] r3 = new byte[r3]
            r4.readFully(r3)
            oOOO0O0O.oOO0oO0O.OooO0OO r4 = new oOOO0O0O.oOO0oO0O.OooO0OO
            r4.<init>(r0, r1, r3, r2)
            return r4
        L_0x0033:
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L_0x0056
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x004f }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x004f }
            byte[] r4 = (byte[]) r4     // Catch:{ all -> 0x004f }
            r2.<init>(r4)     // Catch:{ all -> 0x004f }
            r1.<init>(r2)     // Catch:{ all -> 0x004f }
            oOOO0O0O.oOO0oO0O.OooO0OO r4 = HISPj7KHQ7(r1)     // Catch:{ all -> 0x004c }
            r1.close()
            return r4
        L_0x004c:
            r4 = move-exception
            r0 = r1
            goto L_0x0050
        L_0x004f:
            r4 = move-exception
        L_0x0050:
            if (r0 == 0) goto L_0x0055
            r0.close()
        L_0x0055:
            throw r4
        L_0x0056:
            boolean r0 = r4 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x0065
            java.io.InputStream r4 = (java.io.InputStream) r4
            byte[] r4 = oOOO0O0O.oOOO0.C9185HISPj7KHQ7.HISPj7KHQ7(r4)
            oOOO0O0O.oOO0oO0O.OooO0OO r4 = HISPj7KHQ7(r4)
            return r4
        L_0x0065:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "cannot parse "
            java.lang.String r4 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0O0(r4, r1)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0oO0O.OooO0OO.HISPj7KHQ7(java.lang.Object):oOOO0O0O.oOO0oO0O.OooO0OO");
    }

    public final byte[] Wja3o2vx62() {
        C9101HISPj7KHQ7 hISPj7KHQ7 = new C9101HISPj7KHQ7();
        hISPj7KHQ7.SJowARcXwM(this.parameterSet.R7N8DF4OVS());
        hISPj7KHQ7.SJowARcXwM(this.lmOtsType.cWbN6pumKk());
        hISPj7KHQ7.DxDJysLV5r(this.I);
        hISPj7KHQ7.DxDJysLV5r(this.T1);
        return hISPj7KHQ7.Wja3o2vx62();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || OooO0OO.class != obj.getClass()) {
            return false;
        }
        OooO0OO oooO0OO = (OooO0OO) obj;
        if (this.parameterSet.equals(oooO0OO.parameterSet) && this.lmOtsType.equals(oooO0OO.lmOtsType) && Arrays.equals(this.I, oooO0OO.I)) {
            return Arrays.equals(this.T1, oooO0OO.T1);
        }
        return false;
    }

    public final byte[] getEncoded() {
        return Wja3o2vx62();
    }

    public final int hashCode() {
        int hashCode = this.lmOtsType.hashCode();
        int OooOoO = C3607eyd3OXAZgV.OooOoO(this.I);
        return C3607eyd3OXAZgV.OooOoO(this.T1) + ((OooOoO + ((hashCode + (this.parameterSet.hashCode() * 31)) * 31)) * 31);
    }
}
