package oOOO0O0O.oO0oooOo;

/* renamed from: oOOO0O0O.oO0oooOo.OooOoo0  reason: case insensitive filesystem */
public final class C8840OooOoo0 extends C8821OooOO0 {
    private static final int DEFAULT_SEGMENT_LIMIT = 1000;
    private final C8821OooOO0[] elements;
    private final int segmentLimit = 1000;

    public C8840OooOoo0(byte[] bArr, C8821OooOO0[] oooOO0Arr) {
        super(bArr);
        this.elements = oooOO0Arr;
    }

    public static byte[] OooOOO0(C8821OooOO0[] oooOO0Arr) {
        if (r0 == 0) {
            return C8821OooOO0.o0000OOO;
        }
        if (r0 == 1) {
            return oooOO0Arr[0].o0000OO0;
        }
        int i = 0;
        for (C8821OooOO0 oooOO0 : oooOO0Arr) {
            i += oooOO0.o0000OO0.length;
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        for (C8821OooOO0 oooOO02 : oooOO0Arr) {
            byte[] bArr2 = oooOO02.o0000OO0;
            System.arraycopy(bArr2, 0, bArr, i2, bArr2.length);
            i2 += bArr2.length;
        }
        return bArr;
    }

    public final void OooO0O0(C8823OooOO0o oooOO0o, boolean z) {
        if (!OooO0OO()) {
            byte[] bArr = this.o0000OO0;
            int length = bArr.length;
            oooOO0o.OooO0Oo(4, z);
            oooOO0o.SJowARcXwM(length);
            oooOO0o.cWbN6pumKk(bArr, 0, length);
            return;
        }
        oooOO0o.OooO0Oo(36, z);
        oooOO0o.R7N8DF4OVS(128);
        C8821OooOO0[] oooOO0Arr = this.elements;
        if (oooOO0Arr == null) {
            int i = 0;
            while (true) {
                byte[] bArr2 = this.o0000OO0;
                if (i >= bArr2.length) {
                    break;
                }
                int min = Math.min(bArr2.length - i, this.segmentLimit);
                byte[] bArr3 = this.o0000OO0;
                oooOO0o.OooO0Oo(4, true);
                oooOO0o.SJowARcXwM(min);
                oooOO0o.cWbN6pumKk(bArr3, i, min);
                i += min;
            }
        } else {
            oooOO0o.OooO0o0(oooOO0Arr);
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
                C8821OooOO0[] oooOO0Arr = this.elements;
                if (i2 >= oooOO0Arr.length) {
                    return i;
                }
                i += oooOO0Arr[i2].OooO0o0(true);
                i2++;
            }
        } else {
            int length = bArr.length;
            int i3 = this.segmentLimit;
            int i4 = length / i3;
            int DxDJysLV5r = i + (C8823OooOO0o.DxDJysLV5r(i3, true) * i4);
            int length2 = bArr.length - (i4 * this.segmentLimit);
            return length2 > 0 ? DxDJysLV5r + C8823OooOO0o.DxDJysLV5r(length2, true) : DxDJysLV5r;
        }
    }
}
