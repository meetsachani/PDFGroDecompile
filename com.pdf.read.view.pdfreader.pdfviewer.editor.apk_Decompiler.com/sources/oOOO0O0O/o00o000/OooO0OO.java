package oOOO0O0O.o00O000;

import android.os.Bundle;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class OooO0OO {
    private static final String FIELD_CHROMA_BITDEPTH = Integer.toString(5, 36);
    private static final String FIELD_COLOR_RANGE = Integer.toString(1, 36);
    private static final String FIELD_COLOR_SPACE = Integer.toString(0, 36);
    private static final String FIELD_COLOR_TRANSFER = Integer.toString(2, 36);
    private static final String FIELD_HDR_STATIC_INFO = Integer.toString(3, 36);
    private static final String FIELD_LUMA_BITDEPTH = Integer.toString(4, 36);
    public static final OooO0OO cWbN6pumKk;
    public final int BsUTWEAMAI;
    public final byte[] DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int R7N8DF4OVS;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;
    private int hashCode;

    static {
        OooO0O0 oooO0O0 = new OooO0O0();
        oooO0O0.DxDJysLV5r(1);
        oooO0O0.eyd3OXAZgV(2);
        oooO0O0.BsUTWEAMAI(3);
        cWbN6pumKk = oooO0O0.HISPj7KHQ7();
        OooO0O0 oooO0O02 = new OooO0O0();
        oooO0O02.DxDJysLV5r(1);
        oooO0O02.eyd3OXAZgV(1);
        oooO0O02.BsUTWEAMAI(2);
        oooO0O02.HISPj7KHQ7();
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public OooO0OO(int i, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = i3;
        this.DxDJysLV5r = bArr;
        this.BsUTWEAMAI = i4;
        this.R7N8DF4OVS = i5;
    }

    public static OooO0OO DxDJysLV5r(Bundle bundle) {
        int i = bundle.getInt(FIELD_COLOR_SPACE, -1);
        int i2 = bundle.getInt(FIELD_COLOR_RANGE, -1);
        int i3 = bundle.getInt(FIELD_COLOR_TRANSFER, -1);
        byte[] byteArray = bundle.getByteArray(FIELD_HDR_STATIC_INFO);
        return new OooO0OO(i, i2, i3, bundle.getInt(FIELD_LUMA_BITDEPTH, -1), bundle.getInt(FIELD_CHROMA_BITDEPTH, -1), byteArray);
    }

    public static String HISPj7KHQ7(int i) {
        return i != -1 ? i != 1 ? i != 2 ? C2371HISPj7KHQ7.cWbN6pumKk(i, "Undefined color range ") : "Limited range" : "Full range" : "Unset color range";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0014, code lost:
        r1 = r4.eyd3OXAZgV;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001f, code lost:
        r3 = r4.R7N8DF4OVS;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0027, code lost:
        r4 = r4.BsUTWEAMAI;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:7:0x000e, code lost:
        r3 = r4.Wja3o2vx62;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean R7N8DF4OVS(oOOO0O0O.o00O000.OooO0OO r4) {
        /*
            r0 = 1
            if (r4 != 0) goto L_0x0004
            return r0
        L_0x0004:
            r1 = 2
            r2 = -1
            int r3 = r4.HISPj7KHQ7
            if (r3 == r2) goto L_0x000e
            if (r3 == r0) goto L_0x000e
            if (r3 != r1) goto L_0x002e
        L_0x000e:
            int r3 = r4.Wja3o2vx62
            if (r3 == r2) goto L_0x0014
            if (r3 != r1) goto L_0x002e
        L_0x0014:
            int r1 = r4.eyd3OXAZgV
            if (r1 == r2) goto L_0x001b
            r3 = 3
            if (r1 != r3) goto L_0x002e
        L_0x001b:
            byte[] r1 = r4.DxDJysLV5r
            if (r1 != 0) goto L_0x002e
            r1 = 8
            int r3 = r4.R7N8DF4OVS
            if (r3 == r2) goto L_0x0027
            if (r3 != r1) goto L_0x002e
        L_0x0027:
            int r4 = r4.BsUTWEAMAI
            if (r4 == r2) goto L_0x002f
            if (r4 != r1) goto L_0x002e
            goto L_0x002f
        L_0x002e:
            r0 = 0
        L_0x002f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O000.OooO0OO.R7N8DF4OVS(oOOO0O0O.o00O000.OooO0OO):boolean");
    }

    public static int SJowARcXwM(int i) {
        if (i == 1) {
            return 3;
        }
        if (i == 4) {
            return 10;
        }
        if (i == 13) {
            return 2;
        }
        if (i == 16) {
            return 6;
        }
        if (i != 18) {
            return (i == 6 || i == 7) ? 3 : -1;
        }
        return 7;
    }

    public static String Wja3o2vx62(int i) {
        return i != -1 ? i != 6 ? i != 1 ? i != 2 ? C2371HISPj7KHQ7.cWbN6pumKk(i, "Undefined color space ") : "BT601" : "BT709" : "BT2020" : "Unset color space";
    }

    public static int cWbN6pumKk(int i) {
        if (i == 1) {
            return 1;
        }
        if (i != 9) {
            return (i == 4 || i == 5 || i == 6 || i == 7) ? 2 : -1;
        }
        return 6;
    }

    public static String eyd3OXAZgV(int i) {
        return i != -1 ? i != 10 ? i != 1 ? i != 2 ? i != 3 ? i != 6 ? i != 7 ? C2371HISPj7KHQ7.cWbN6pumKk(i, "Undefined color transfer ") : "HLG" : "ST2084 PQ" : "SDR SMPTE 170M" : "sRGB" : "Linear" : "Gamma 2.2" : "Unset color transfer";
    }

    public final boolean BsUTWEAMAI() {
        return (this.HISPj7KHQ7 == -1 || this.Wja3o2vx62 == -1 || this.eyd3OXAZgV == -1) ? false : true;
    }

    public final Bundle OyIbF7L6XB() {
        Bundle bundle = new Bundle();
        bundle.putInt(FIELD_COLOR_SPACE, this.HISPj7KHQ7);
        bundle.putInt(FIELD_COLOR_RANGE, this.Wja3o2vx62);
        bundle.putInt(FIELD_COLOR_TRANSFER, this.eyd3OXAZgV);
        bundle.putByteArray(FIELD_HDR_STATIC_INFO, this.DxDJysLV5r);
        bundle.putInt(FIELD_LUMA_BITDEPTH, this.BsUTWEAMAI);
        bundle.putInt(FIELD_CHROMA_BITDEPTH, this.R7N8DF4OVS);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || OooO0OO.class != obj.getClass()) {
            return false;
        }
        OooO0OO oooO0OO = (OooO0OO) obj;
        return this.HISPj7KHQ7 == oooO0OO.HISPj7KHQ7 && this.Wja3o2vx62 == oooO0OO.Wja3o2vx62 && this.eyd3OXAZgV == oooO0OO.eyd3OXAZgV && Arrays.equals(this.DxDJysLV5r, oooO0OO.DxDJysLV5r) && this.BsUTWEAMAI == oooO0OO.BsUTWEAMAI && this.R7N8DF4OVS == oooO0OO.R7N8DF4OVS;
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = ((((Arrays.hashCode(this.DxDJysLV5r) + ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.HISPj7KHQ7) * 31) + this.Wja3o2vx62) * 31) + this.eyd3OXAZgV) * 31)) * 31) + this.BsUTWEAMAI) * 31) + this.R7N8DF4OVS;
        }
        return this.hashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ColorInfo(");
        sb.append(Wja3o2vx62(this.HISPj7KHQ7));
        sb.append(", ");
        sb.append(HISPj7KHQ7(this.Wja3o2vx62));
        sb.append(", ");
        sb.append(eyd3OXAZgV(this.eyd3OXAZgV));
        sb.append(", ");
        sb.append(this.DxDJysLV5r != null);
        sb.append(", ");
        String str = "NA";
        int i = this.BsUTWEAMAI;
        sb.append(i != -1 ? OooOOO0.DxDJysLV5r(i, "bit Luma") : str);
        sb.append(", ");
        int i2 = this.R7N8DF4OVS;
        if (i2 != -1) {
            str = OooOOO0.DxDJysLV5r(i2, "bit Chroma");
        }
        return C2371HISPj7KHQ7.OooO0oO(sb, str, ")");
    }
}
