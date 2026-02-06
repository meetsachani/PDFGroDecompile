package oOOO0O0O.oO00ooOo;

import com.ironsource.dc;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.logging.Logger;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;
import oOOO0O0O.o0Oooo.C5437BsUTWEAMAI;
import oOOO0O0O.o0Oooo.C5438DxDJysLV5r;

public final class o0OO00O {
    public static final C7588Oooo0o HISPj7KHQ7 = new C7588Oooo0o(4);
    public static final C5437BsUTWEAMAI Wja3o2vx62;
    /* access modifiers changed from: private */
    public static final Logger logger = Logger.getLogger(o0OO00O.class.getName());
    private Object[] namesAndValues;
    private int size;

    static {
        C5438DxDJysLV5r dxDJysLV5r = (C5438DxDJysLV5r) C5437BsUTWEAMAI.Wja3o2vx62();
        Character ch = dxDJysLV5r.Wja3o2vx62;
        C5437BsUTWEAMAI bsUTWEAMAI = dxDJysLV5r;
        if (ch != null) {
            bsUTWEAMAI = dxDJysLV5r.OooO00o(dxDJysLV5r.HISPj7KHQ7, (Character) null);
        }
        Wja3o2vx62 = bsUTWEAMAI;
    }

    public o0OO00O(byte[]... bArr) {
        this.size = bArr.length / 2;
        this.namesAndValues = bArr;
    }

    public final int BsUTWEAMAI() {
        return this.size;
    }

    public final Object DxDJysLV5r(o0ooOOo o0ooooo) {
        for (int i = this.size - 1; i >= 0; i--) {
            int i2 = i * 2;
            if (Arrays.equals(o0ooooo.HISPj7KHQ7(), (byte[]) this.namesAndValues[i2])) {
                Object obj = this.namesAndValues[i2 + 1];
                if (obj instanceof byte[]) {
                    return o0ooooo.eyd3OXAZgV((byte[]) obj);
                }
                C7628o0ooOoO o0ooooo2 = (C7628o0ooOoO) obj;
                o0ooooo2.getClass();
                return o0ooooo.eyd3OXAZgV(o0ooooo2.HISPj7KHQ7());
            }
        }
        return null;
    }

    public final void R7N8DF4OVS(o0OO00O o0oo00o) {
        int i = o0oo00o.size;
        if (i != 0) {
            Object[] objArr = this.namesAndValues;
            int length = objArr != null ? objArr.length : 0;
            int i2 = this.size;
            int i3 = length - (i2 * 2);
            if (i2 == 0 || i3 < i * 2) {
                eyd3OXAZgV((i * 2) + (i2 * 2));
            }
            System.arraycopy(o0oo00o.namesAndValues, 0, this.namesAndValues, this.size * 2, o0oo00o.size * 2);
            this.size += o0oo00o.size;
        }
    }

    public final byte[][] SJowARcXwM() {
        int i = this.size * 2;
        byte[][] bArr = new byte[i][];
        Object[] objArr = this.namesAndValues;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, i);
        } else {
            for (int i2 = 0; i2 < this.size; i2++) {
                int i3 = i2 * 2;
                Object[] objArr2 = this.namesAndValues;
                bArr[i3] = (byte[]) objArr2[i3];
                int i4 = i3 + 1;
                Object obj = objArr2[i4];
                bArr[i4] = obj instanceof byte[] ? (byte[]) obj : ((C7628o0ooOoO) obj).HISPj7KHQ7();
            }
        }
        return bArr;
    }

    public final void Wja3o2vx62(o0ooOOo o0ooooo) {
        if (this.size != 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                int i3 = this.size;
                if (i < i3) {
                    int i4 = i * 2;
                    if (!Arrays.equals(o0ooooo.HISPj7KHQ7(), (byte[]) this.namesAndValues[i4])) {
                        Object[] objArr = this.namesAndValues;
                        int i5 = i2 * 2;
                        objArr[i5] = (byte[]) objArr[i4];
                        Object obj = objArr[i4 + 1];
                        if (objArr instanceof byte[][]) {
                            eyd3OXAZgV(objArr != null ? objArr.length : 0);
                        }
                        this.namesAndValues[i5 + 1] = obj;
                        i2++;
                    }
                    i++;
                } else {
                    Arrays.fill(this.namesAndValues, i2 * 2, i3 * 2, (Object) null);
                    this.size = i2;
                    return;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0017, code lost:
        if (r1 == (r2 != null ? r2.length : 0)) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void cWbN6pumKk(oOOO0O0O.oO00ooOo.o0ooOOo r4, java.lang.Object r5) {
        /*
            r3 = this;
            java.lang.String r0 = "key"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r4, r0)
            java.lang.String r0 = "value"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r5, r0)
            int r0 = r3.size
            int r1 = r0 * 2
            if (r1 == 0) goto L_0x0019
            java.lang.Object[] r2 = r3.namesAndValues
            if (r2 == 0) goto L_0x0016
            int r2 = r2.length
            goto L_0x0017
        L_0x0016:
            r2 = 0
        L_0x0017:
            if (r1 != r2) goto L_0x0024
        L_0x0019:
            int r0 = r0 * 4
            r1 = 8
            int r0 = java.lang.Math.max(r0, r1)
            r3.eyd3OXAZgV(r0)
        L_0x0024:
            int r0 = r3.size
            byte[] r1 = r4.HISPj7KHQ7()
            java.lang.Object[] r2 = r3.namesAndValues
            int r0 = r0 * 2
            r2[r0] = r1
            int r0 = r3.size
            byte[] r4 = r4.DxDJysLV5r(r5)
            java.lang.Object[] r5 = r3.namesAndValues
            int r0 = r0 * 2
            int r0 = r0 + 1
            r5[r0] = r4
            int r4 = r3.size
            int r4 = r4 + 1
            r3.size = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooOo.o0OO00O.cWbN6pumKk(oOOO0O0O.oO00ooOo.o0ooOOo, java.lang.Object):void");
    }

    public final void eyd3OXAZgV(int i) {
        Object[] objArr = new Object[i];
        int i2 = this.size;
        if (i2 != 0) {
            System.arraycopy(this.namesAndValues, 0, objArr, 0, i2 * 2);
        }
        this.namesAndValues = objArr;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata(");
        for (int i = 0; i < this.size; i++) {
            if (i != 0) {
                sb.append(',');
            }
            int i2 = i * 2;
            Charset charset = C5391OyIbF7L6XB.HISPj7KHQ7;
            String str = new String((byte[]) this.namesAndValues[i2], charset);
            sb.append(str);
            sb.append(dc.T);
            if (str.endsWith("-bin")) {
                Object obj = this.namesAndValues[i2 + 1];
                sb.append(Wja3o2vx62.BsUTWEAMAI(obj instanceof byte[] ? (byte[]) obj : ((C7628o0ooOoO) obj).HISPj7KHQ7()));
            } else {
                Object obj2 = this.namesAndValues[i2 + 1];
                sb.append(new String(obj2 instanceof byte[] ? (byte[]) obj2 : ((C7628o0ooOoO) obj2).HISPj7KHQ7(), charset));
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
