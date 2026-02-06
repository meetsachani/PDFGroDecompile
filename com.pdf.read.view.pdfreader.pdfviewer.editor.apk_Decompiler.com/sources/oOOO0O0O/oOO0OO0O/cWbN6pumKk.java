package oOOO0O0O.oOO0oO0O;

import java.util.Arrays;
import oOOO0O0O.oOOO00oO.C9191DxDJysLV5r;
import org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7;

public final class cWbN6pumKk implements C9191DxDJysLV5r {
    private final byte[] C;
    private final HISPj7KHQ7 type;
    private final byte[] y;

    public cWbN6pumKk(HISPj7KHQ7 hISPj7KHQ7, byte[] bArr, byte[] bArr2) {
        this.type = hISPj7KHQ7;
        this.C = bArr;
        this.y = bArr2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0051  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oOO0oO0O.cWbN6pumKk HISPj7KHQ7(java.lang.Object r4) {
        /*
            boolean r0 = r4 instanceof oOOO0O0O.oOO0oO0O.cWbN6pumKk
            if (r0 == 0) goto L_0x0007
            oOOO0O0O.oOO0oO0O.cWbN6pumKk r4 = (oOOO0O0O.oOO0oO0O.cWbN6pumKk) r4
            return r4
        L_0x0007:
            boolean r0 = r4 instanceof java.io.DataInputStream
            if (r0 == 0) goto L_0x0032
            java.io.DataInputStream r4 = (java.io.DataInputStream) r4
            int r0 = r4.readInt()
            org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7 r0 = org.bouncycastle.pqc.crypto.lms.HISPj7KHQ7.R7N8DF4OVS(r0)
            int r1 = r0.DxDJysLV5r()
            byte[] r1 = new byte[r1]
            r4.readFully(r1)
            int r2 = r0.BsUTWEAMAI()
            int r3 = r0.DxDJysLV5r()
            int r3 = r3 * r2
            byte[] r2 = new byte[r3]
            r4.readFully(r2)
            oOOO0O0O.oOO0oO0O.cWbN6pumKk r4 = new oOOO0O0O.oOO0oO0O.cWbN6pumKk
            r4.<init>(r0, r1, r2)
            return r4
        L_0x0032:
            boolean r0 = r4 instanceof byte[]
            if (r0 == 0) goto L_0x0055
            r0 = 0
            java.io.DataInputStream r1 = new java.io.DataInputStream     // Catch:{ all -> 0x004e }
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch:{ all -> 0x004e }
            byte[] r4 = (byte[]) r4     // Catch:{ all -> 0x004e }
            r2.<init>(r4)     // Catch:{ all -> 0x004e }
            r1.<init>(r2)     // Catch:{ all -> 0x004e }
            oOOO0O0O.oOO0oO0O.cWbN6pumKk r4 = HISPj7KHQ7(r1)     // Catch:{ all -> 0x004b }
            r1.close()
            return r4
        L_0x004b:
            r4 = move-exception
            r0 = r1
            goto L_0x004f
        L_0x004e:
            r4 = move-exception
        L_0x004f:
            if (r0 == 0) goto L_0x0054
            r0.close()
        L_0x0054:
            throw r4
        L_0x0055:
            boolean r0 = r4 instanceof java.io.InputStream
            if (r0 == 0) goto L_0x0064
            java.io.InputStream r4 = (java.io.InputStream) r4
            byte[] r4 = oOOO0O0O.oOOO0.C9185HISPj7KHQ7.HISPj7KHQ7(r4)
            oOOO0O0O.oOO0oO0O.cWbN6pumKk r4 = HISPj7KHQ7(r4)
            return r4
        L_0x0064:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "cannot parse "
            java.lang.String r4 = oOOO0O0O.OoooOoo.C0810OooO0o.OooO0O0(r4, r1)
            r0.<init>(r4)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0oO0O.cWbN6pumKk.HISPj7KHQ7(java.lang.Object):oOOO0O0O.oOO0oO0O.cWbN6pumKk");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || cWbN6pumKk.class != obj.getClass()) {
            return false;
        }
        cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) obj;
        HISPj7KHQ7 hISPj7KHQ7 = this.type;
        if (hISPj7KHQ7 == null ? cwbn6pumkk.type != null : !hISPj7KHQ7.equals(cwbn6pumkk.type)) {
            return false;
        }
        if (!Arrays.equals(this.C, cwbn6pumkk.C)) {
            return false;
        }
        return Arrays.equals(this.y, cwbn6pumkk.y);
    }

    public final byte[] getEncoded() {
        C9101HISPj7KHQ7 hISPj7KHQ7 = new C9101HISPj7KHQ7();
        hISPj7KHQ7.SJowARcXwM(this.type.cWbN6pumKk());
        hISPj7KHQ7.DxDJysLV5r(this.C);
        hISPj7KHQ7.DxDJysLV5r(this.y);
        return hISPj7KHQ7.Wja3o2vx62();
    }

    public final int hashCode() {
        HISPj7KHQ7 hISPj7KHQ7 = this.type;
        int hashCode = hISPj7KHQ7 != null ? hISPj7KHQ7.hashCode() : 0;
        return Arrays.hashCode(this.y) + ((Arrays.hashCode(this.C) + (hashCode * 31)) * 31);
    }
}
