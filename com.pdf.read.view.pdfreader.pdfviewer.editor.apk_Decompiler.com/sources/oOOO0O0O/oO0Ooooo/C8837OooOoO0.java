package oOOO0O0O.oO0oooOo;

/* renamed from: oOOO0O0O.oO0oooOo.OooOoO0  reason: case insensitive filesystem */
public final class C8837OooOoO0 extends C8878eyd3OXAZgV {
    private static final int DEFAULT_SEGMENT_LIMIT = 1000;
    private final C8878eyd3OXAZgV[] elements;
    private final int segmentLimit;

    public C8837OooOoO0(byte[] bArr, int i) {
        super(bArr, i);
        this.elements = null;
        this.segmentLimit = 1000;
    }

    public static byte[] OooOOOO(C8878eyd3OXAZgV[] eyd3oxazgvArr) {
        if (r2 == 0) {
            return new byte[]{0};
        } else if (r2 == 1) {
            return eyd3oxazgvArr[0].o0000OO0;
        } else {
            int i = r2 - 1;
            int i2 = 0;
            int i3 = 0;
            while (i2 < i) {
                byte[] bArr = eyd3oxazgvArr[i2].o0000OO0;
                if (bArr[0] == 0) {
                    i3 += bArr.length - 1;
                    i2++;
                } else {
                    throw new IllegalArgumentException("only the last nested bitstring can have padding");
                }
            }
            byte[] bArr2 = eyd3oxazgvArr[i].o0000OO0;
            byte b2 = bArr2[0];
            byte[] bArr3 = new byte[(i3 + bArr2.length)];
            bArr3[0] = b2;
            int i4 = 1;
            for (C8878eyd3OXAZgV eyd3oxazgv : eyd3oxazgvArr) {
                byte[] bArr4 = eyd3oxazgv.o0000OO0;
                int length = bArr4.length - 1;
                System.arraycopy(bArr4, 1, bArr3, i4, length);
                i4 += length;
            }
            return bArr3;
        }
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        boolean OooO0OO = OooO0OO();
        byte[] bArr = this.o0000OO0;
        if (!OooO0OO) {
            int length = bArr.length;
            oooOO0o.OooO0Oo(3, z);
            oooOO0o.SJowARcXwM(length);
            oooOO0o.cWbN6pumKk(bArr, 0, length);
            return;
        }
        oooOO0o.OooO0Oo(35, z);
        oooOO0o.R7N8DF4OVS(128);
        C8878eyd3OXAZgV[] eyd3oxazgvArr = this.elements;
        if (eyd3oxazgvArr != null) {
            oooOO0o.OooO0o0(eyd3oxazgvArr);
        } else if (bArr.length >= 2) {
            byte b2 = bArr[0];
            int length2 = bArr.length;
            int i = length2 - 1;
            int i2 = this.segmentLimit;
            int i3 = i2 - 1;
            while (i > i3) {
                oooOO0o.OooO0Oo(3, true);
                oooOO0o.SJowARcXwM(i2);
                oooOO0o.R7N8DF4OVS(0);
                oooOO0o.cWbN6pumKk(bArr, length2 - i, i3);
                i -= i3;
            }
            oooOO0o.OooO0Oo(3, true);
            oooOO0o.SJowARcXwM(i + 1);
            oooOO0o.R7N8DF4OVS(b2);
            oooOO0o.cWbN6pumKk(bArr, length2 - i, i);
        }
        oooOO0o.R7N8DF4OVS(0);
        oooOO0o.R7N8DF4OVS(0);
    }

    public final boolean OooO0OO() {
        return this.elements != null || this.o0000OO0.length > this.segmentLimit;
    }

    public final int OooO0o0(boolean z) {
        boolean OooO0OO = OooO0OO();
        byte[] bArr = this.o0000OO0;
        if (!OooO0OO) {
            return C8823OooOO0o.DxDJysLV5r(bArr.length, z);
        }
        int i = z ? 4 : 3;
        if (this.elements != null) {
            int i2 = 0;
            while (true) {
                C8878eyd3OXAZgV[] eyd3oxazgvArr = this.elements;
                if (i2 >= eyd3oxazgvArr.length) {
                    return i;
                }
                i += eyd3oxazgvArr[i2].OooO0o0(true);
                i2++;
            }
        } else if (bArr.length < 2) {
            return i;
        } else {
            int i3 = this.segmentLimit;
            int length = (bArr.length - 2) / (i3 - 1);
            return C8823OooOO0o.DxDJysLV5r(bArr.length - ((this.segmentLimit - 1) * length), true) + (C8823OooOO0o.DxDJysLV5r(i3, true) * length) + i;
        }
    }

    public C8837OooOoO0(C8878eyd3OXAZgV[] eyd3oxazgvArr) {
        super(false, OooOOOO(eyd3oxazgvArr));
        this.elements = eyd3oxazgvArr;
        this.segmentLimit = 1000;
    }
}
