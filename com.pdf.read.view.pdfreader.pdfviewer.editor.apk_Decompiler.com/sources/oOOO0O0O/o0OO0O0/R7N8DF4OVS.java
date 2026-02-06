package oOOO0O0O.o0OO0O0;

import com.ironsource.jp;
import com.ironsource.x4;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;

public abstract class R7N8DF4OVS {
    private static int BILLION = 1000000000;
    private static final char[] FULL_3 = new char[4000];
    private static final byte[] FULL_TRIPLETS_B = new byte[4000];
    public static final String HISPj7KHQ7 = String.valueOf(Long.MIN_VALUE);
    private static final char[] LEAD_3 = new char[4000];
    private static long MAX_INT_AS_LONG = 2147483647L;
    private static int MILLION = 1000000;
    private static long MIN_INT_AS_LONG = -2147483648L;
    private static final char NC = '\u0000';
    private static long TEN_BILLION_L = 10000000000L;
    private static long THOUSAND_L = 1000;
    private static final String[] sSmallIntStrs = {"0", "1", "2", C7804OooO0Oo.AD_VISIBILITY_VISIBLE_LATER, "4", CampaignEx.CLICKMODE_ON, "6", jp.e, "8", "9", "10"};
    private static final String[] sSmallIntStrs2 = {x4.f, "-2", "-3", "-4", "-5", "-6", "-7", "-8", "-9", "-10"};

    static {
        int i = 0;
        int i2 = 0;
        while (i < 10) {
            char c = (char) (i + 48);
            char c2 = i == 0 ? 0 : c;
            int i3 = 0;
            while (i3 < 10) {
                char c3 = (char) (i3 + 48);
                char c4 = (i == 0 && i3 == 0) ? 0 : c3;
                for (int i4 = 0; i4 < 10; i4++) {
                    char[] cArr = LEAD_3;
                    cArr[i2] = (char) ((char) ((char) ((char) c2)));
                    int i5 = i2 + 1;
                    cArr[i5] = (char) ((char) ((char) ((char) c4)));
                    int i6 = i2 + 2;
                    char c5 = (char) ((char) ((char) ((char) ((char) (i4 + 48)))));
                    cArr[i6] = c5;
                    char[] cArr2 = FULL_3;
                    cArr2[i2] = (char) ((char) ((char) ((char) c)));
                    cArr2[i5] = (char) ((char) ((char) ((char) c3)));
                    cArr2[i6] = c5;
                    i2 += 4;
                }
                i3++;
            }
            i++;
        }
        for (int i7 = 0; i7 < 4000; i7++) {
            FULL_TRIPLETS_B[i7] = (byte) ((byte) ((byte) ((byte) ((byte) FULL_3[i7]))));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0043, code lost:
        if (r8 <= MAX_INT_AS_LONG) goto L_0x0045;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int BsUTWEAMAI(long r8, byte[] r10, int r11) {
        /*
            r0 = 0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r1 = 10
            r2 = 1
            r3 = 45
            r4 = 0
            r5 = 1000(0x3e8, float:1.401E-42)
            if (r0 >= 0) goto L_0x003f
            long r6 = MIN_INT_AS_LONG
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 <= 0) goto L_0x0015
            goto L_0x0045
        L_0x0015:
            r6 = -9223372036854775808
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 != 0) goto L_0x0034
            java.lang.String r8 = HISPj7KHQ7
            int r9 = r8.length()
        L_0x0021:
            if (r4 >= r9) goto L_0x0033
            char r0 = r8.charAt(r4)
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            r10[r11] = r0
            int r4 = r4 + 1
            int r11 = r11 + 1
            goto L_0x0021
        L_0x0033:
            return r11
        L_0x0034:
            byte r0 = (byte) r3
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            r10[r11] = r0
            long r8 = -r8
            int r11 = r11 + 1
            goto L_0x00c0
        L_0x003f:
            long r6 = MAX_INT_AS_LONG
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 > 0) goto L_0x00c0
        L_0x0045:
            int r8 = (int) r8
            if (r8 >= 0) goto L_0x005c
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r8 != r9) goto L_0x0053
            long r8 = (long) r8
            int r8 = BsUTWEAMAI(r8, r10, r11)
            goto L_0x00bf
        L_0x0053:
            byte r9 = (byte) r3
            byte r9 = (byte) r9
            byte r9 = (byte) r9
            byte r9 = (byte) r9
            r10[r11] = r9
            int r8 = -r8
            int r11 = r11 + 1
        L_0x005c:
            int r9 = MILLION
            if (r8 >= r9) goto L_0x0080
            if (r8 >= r5) goto L_0x0076
            if (r8 >= r1) goto L_0x0071
            int r9 = r11 + 1
            int r8 = r8 + 48
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            r10[r11] = r8
            r8 = r9
            goto L_0x00bf
        L_0x0071:
            int r8 = eyd3OXAZgV(r8, r11, r10)
            goto L_0x00bf
        L_0x0076:
            int r9 = r8 / 1000
            int r0 = r9 * 1000
            int r8 = r8 - r0
            int r9 = eyd3OXAZgV(r9, r11, r10)
            goto L_0x00bb
        L_0x0080:
            int r9 = BILLION
            if (r8 < r9) goto L_0x0085
            goto L_0x0086
        L_0x0085:
            r2 = r4
        L_0x0086:
            if (r2 == 0) goto L_0x00a3
            int r8 = r8 - r9
            if (r8 < r9) goto L_0x0098
            int r8 = r8 - r9
            int r9 = r11 + 1
            r0 = 50
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            r10[r11] = r0
        L_0x0096:
            r11 = r9
            goto L_0x00a3
        L_0x0098:
            int r9 = r11 + 1
            r0 = 49
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            byte r0 = (byte) r0
            r10[r11] = r0
            goto L_0x0096
        L_0x00a3:
            int r9 = r8 / 1000
            int r0 = r9 / 1000
            if (r2 == 0) goto L_0x00ae
            int r11 = HISPj7KHQ7(r0, r11, r10)
            goto L_0x00b2
        L_0x00ae:
            int r11 = eyd3OXAZgV(r0, r11, r10)
        L_0x00b2:
            int r1 = r9 * 1000
            int r8 = r8 - r1
            int r0 = r0 * r5
            int r9 = r9 - r0
            int r9 = HISPj7KHQ7(r9, r11, r10)
        L_0x00bb:
            int r8 = HISPj7KHQ7(r8, r9, r10)
        L_0x00bf:
            return r8
        L_0x00c0:
            long r3 = TEN_BILLION_L
        L_0x00c2:
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 < 0) goto L_0x00d3
            r0 = 19
            if (r1 != r0) goto L_0x00cb
            goto L_0x00d3
        L_0x00cb:
            int r1 = r1 + 1
            r0 = 3
            long r6 = r3 << r0
            long r3 = r3 << r2
            long r3 = r3 + r6
            goto L_0x00c2
        L_0x00d3:
            int r1 = r1 + r11
            r0 = r1
        L_0x00d5:
            long r2 = MAX_INT_AS_LONG
            int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x00e9
            int r0 = r0 + -3
            long r2 = THOUSAND_L
            long r6 = r8 / r2
            long r2 = r2 * r6
            long r8 = r8 - r2
            int r8 = (int) r8
            HISPj7KHQ7(r8, r0, r10)
            r8 = r6
            goto L_0x00d5
        L_0x00e9:
            int r8 = (int) r8
        L_0x00ea:
            if (r8 < r5) goto L_0x00f8
            int r0 = r0 + -3
            int r9 = r8 / 1000
            int r2 = r9 * 1000
            int r8 = r8 - r2
            HISPj7KHQ7(r8, r0, r10)
            r8 = r9
            goto L_0x00ea
        L_0x00f8:
            eyd3OXAZgV(r8, r11, r10)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0O0.R7N8DF4OVS.BsUTWEAMAI(long, byte[], int):int");
    }

    public static int DxDJysLV5r(int i, char[] cArr, int i2) {
        int i3 = i << 2;
        char[] cArr2 = LEAD_3;
        int i4 = i3 + 1;
        char c = cArr2[i3];
        if (c != 0) {
            cArr[i2] = (char) ((char) ((char) ((char) c)));
            i2++;
        }
        char c2 = cArr2[i4];
        if (c2 != 0) {
            cArr[i2] = (char) ((char) ((char) ((char) c2)));
            i2++;
        }
        cArr[i2] = (char) ((char) ((char) ((char) cArr2[i3 + 2])));
        return i2 + 1;
    }

    public static int HISPj7KHQ7(int i, int i2, byte[] bArr) {
        int i3 = i << 2;
        byte[] bArr2 = FULL_TRIPLETS_B;
        bArr[i2] = (byte) ((byte) ((byte) ((byte) bArr2[i3])));
        bArr[i2 + 1] = (byte) ((byte) ((byte) ((byte) bArr2[i3 + 1])));
        bArr[i2 + 2] = (byte) ((byte) ((byte) ((byte) bArr2[i3 + 2])));
        return i2 + 3;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0035, code lost:
        if (r8 <= MAX_INT_AS_LONG) goto L_0x0037;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static int R7N8DF4OVS(long r8, char[] r10, int r11) {
        /*
            r0 = 0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            r1 = 10
            r2 = 1
            r3 = 45
            r4 = 0
            r5 = 1000(0x3e8, float:1.401E-42)
            if (r0 >= 0) goto L_0x0031
            long r6 = MIN_INT_AS_LONG
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 <= 0) goto L_0x0015
            goto L_0x0037
        L_0x0015:
            r6 = -9223372036854775808
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 != 0) goto L_0x0026
            java.lang.String r8 = HISPj7KHQ7
            int r9 = r8.length()
            r8.getChars(r4, r9, r10, r11)
            int r9 = r9 + r11
            return r9
        L_0x0026:
            char r0 = (char) r3
            char r0 = (char) r0
            char r0 = (char) r0
            char r0 = (char) r0
            r10[r11] = r0
            long r8 = -r8
            int r11 = r11 + 1
            goto L_0x00b2
        L_0x0031:
            long r6 = MAX_INT_AS_LONG
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 > 0) goto L_0x00b2
        L_0x0037:
            int r8 = (int) r8
            if (r8 >= 0) goto L_0x004e
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r8 != r9) goto L_0x0045
            long r8 = (long) r8
            int r8 = R7N8DF4OVS(r8, r10, r11)
            goto L_0x00b1
        L_0x0045:
            char r9 = (char) r3
            char r9 = (char) r9
            char r9 = (char) r9
            char r9 = (char) r9
            r10[r11] = r9
            int r8 = -r8
            int r11 = r11 + 1
        L_0x004e:
            int r9 = MILLION
            if (r8 >= r9) goto L_0x0072
            if (r8 >= r5) goto L_0x0068
            if (r8 >= r1) goto L_0x0063
            int r9 = r11 + 1
            int r8 = r8 + 48
            char r8 = (char) r8
            char r8 = (char) r8
            char r8 = (char) r8
            char r8 = (char) r8
            char r8 = (char) r8
            r10[r11] = r8
            r8 = r9
            goto L_0x00b1
        L_0x0063:
            int r8 = DxDJysLV5r(r8, r10, r11)
            goto L_0x00b1
        L_0x0068:
            int r9 = r8 / 1000
            int r0 = r9 * 1000
            int r8 = r8 - r0
            int r9 = DxDJysLV5r(r9, r10, r11)
            goto L_0x00ad
        L_0x0072:
            int r9 = BILLION
            if (r8 < r9) goto L_0x0077
            goto L_0x0078
        L_0x0077:
            r2 = r4
        L_0x0078:
            if (r2 == 0) goto L_0x0095
            int r8 = r8 - r9
            if (r8 < r9) goto L_0x008a
            int r8 = r8 - r9
            int r9 = r11 + 1
            r0 = 50
            char r0 = (char) r0
            char r0 = (char) r0
            char r0 = (char) r0
            char r0 = (char) r0
            r10[r11] = r0
        L_0x0088:
            r11 = r9
            goto L_0x0095
        L_0x008a:
            int r9 = r11 + 1
            r0 = 49
            char r0 = (char) r0
            char r0 = (char) r0
            char r0 = (char) r0
            char r0 = (char) r0
            r10[r11] = r0
            goto L_0x0088
        L_0x0095:
            int r9 = r8 / 1000
            int r0 = r9 / 1000
            if (r2 == 0) goto L_0x00a0
            int r11 = Wja3o2vx62(r0, r10, r11)
            goto L_0x00a4
        L_0x00a0:
            int r11 = DxDJysLV5r(r0, r10, r11)
        L_0x00a4:
            int r1 = r9 * 1000
            int r8 = r8 - r1
            int r0 = r0 * r5
            int r9 = r9 - r0
            int r9 = Wja3o2vx62(r9, r10, r11)
        L_0x00ad:
            int r8 = Wja3o2vx62(r8, r10, r9)
        L_0x00b1:
            return r8
        L_0x00b2:
            long r3 = TEN_BILLION_L
        L_0x00b4:
            int r0 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r0 < 0) goto L_0x00c5
            r0 = 19
            if (r1 != r0) goto L_0x00bd
            goto L_0x00c5
        L_0x00bd:
            int r1 = r1 + 1
            r0 = 3
            long r6 = r3 << r0
            long r3 = r3 << r2
            long r3 = r3 + r6
            goto L_0x00b4
        L_0x00c5:
            int r1 = r1 + r11
            r0 = r1
        L_0x00c7:
            long r2 = MAX_INT_AS_LONG
            int r2 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r2 <= 0) goto L_0x00db
            int r0 = r0 + -3
            long r2 = THOUSAND_L
            long r6 = r8 / r2
            long r2 = r2 * r6
            long r8 = r8 - r2
            int r8 = (int) r8
            Wja3o2vx62(r8, r10, r0)
            r8 = r6
            goto L_0x00c7
        L_0x00db:
            int r8 = (int) r8
        L_0x00dc:
            if (r8 < r5) goto L_0x00ea
            int r0 = r0 + -3
            int r9 = r8 / 1000
            int r2 = r9 * 1000
            int r8 = r8 - r2
            Wja3o2vx62(r8, r10, r0)
            r8 = r9
            goto L_0x00dc
        L_0x00ea:
            DxDJysLV5r(r8, r10, r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0O0.R7N8DF4OVS.R7N8DF4OVS(long, char[], int):int");
    }

    public static int Wja3o2vx62(int i, char[] cArr, int i2) {
        int i3 = i << 2;
        char[] cArr2 = FULL_3;
        cArr[i2] = (char) ((char) ((char) ((char) cArr2[i3])));
        cArr[i2 + 1] = (char) ((char) ((char) ((char) cArr2[i3 + 1])));
        cArr[i2 + 2] = (char) ((char) ((char) ((char) cArr2[i3 + 2])));
        return i2 + 3;
    }

    public static int eyd3OXAZgV(int i, int i2, byte[] bArr) {
        int i3 = i << 2;
        char[] cArr = LEAD_3;
        int i4 = i3 + 1;
        char c = cArr[i3];
        if (c != 0) {
            bArr[i2] = (byte) ((byte) ((byte) ((byte) ((byte) c))));
            i2++;
        }
        char c2 = cArr[i4];
        if (c2 != 0) {
            bArr[i2] = (byte) ((byte) ((byte) ((byte) ((byte) c2))));
            i2++;
        }
        bArr[i2] = (byte) ((byte) ((byte) ((byte) ((byte) cArr[i3 + 2]))));
        return i2 + 1;
    }
}
