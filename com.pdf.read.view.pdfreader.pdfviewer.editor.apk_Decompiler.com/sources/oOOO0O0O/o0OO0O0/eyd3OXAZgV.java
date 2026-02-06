package oOOO0O0O.o0OO0O0;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.lang.ref.SoftReference;
import oOOO0O0O.o0OOooO0.C4493DxDJysLV5r;
import oOOO0O0O.o0OOooO0.C4495Wja3o2vx62;

public final class eyd3OXAZgV {
    public static final ThreadLocal DxDJysLV5r = new ThreadLocal();
    private static final byte[] HB = HISPj7KHQ7.eyd3OXAZgV();
    private static final char[] HC = HISPj7KHQ7.DxDJysLV5r();
    private static final int SURR1_FIRST = 55296;
    private static final int SURR1_LAST = 56319;
    private static final int SURR2_FIRST = 56320;
    private static final int SURR2_LAST = 57343;
    public C4495Wja3o2vx62 HISPj7KHQ7;
    public final char[] Wja3o2vx62;
    public C4493DxDJysLV5r eyd3OXAZgV;

    public eyd3OXAZgV() {
        char[] cArr = new char[6];
        this.Wja3o2vx62 = cArr;
        cArr[0] = (char) ((char) ((char) ((char) 92)));
        char c = (char) ((char) ((char) ((char) 48)));
        cArr[2] = c;
        cArr[3] = c;
    }

    public static eyd3OXAZgV DxDJysLV5r() {
        ThreadLocal threadLocal = DxDJysLV5r;
        SoftReference softReference = (SoftReference) threadLocal.get();
        eyd3OXAZgV eyd3oxazgv = softReference == null ? null : (eyd3OXAZgV) softReference.get();
        if (eyd3oxazgv != null) {
            return eyd3oxazgv;
        }
        eyd3OXAZgV eyd3oxazgv2 = new eyd3OXAZgV();
        threadLocal.set(new SoftReference(eyd3oxazgv2));
        return eyd3oxazgv2;
    }

    public static int HISPj7KHQ7(int i, int i2) {
        if (i2 < SURR2_FIRST || i2 > SURR2_LAST) {
            throw new IllegalArgumentException("Broken surrogate pair: first char 0x" + Integer.toHexString(i) + ", second 0x" + Integer.toHexString(i2) + "; illegal combination");
        }
        return (i2 - SURR2_FIRST) + ((i - SURR1_FIRST) << 10) + 65536;
    }

    public static void Wja3o2vx62(int i) {
        throw new IllegalArgumentException(SJowARcXwM.DxDJysLV5r(i));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0031, code lost:
        if (r10 >= 0) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0033, code lost:
        r11[1] = (char) ((char) ((char) ((char) 117)));
        r9 = HC;
        r11[4] = (char) ((char) ((char) ((char) r9[r8 >> 4])));
        r11[5] = (char) ((char) ((char) ((char) r9[r8 & 15])));
        r8 = 6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0055, code lost:
        r11[1] = (char) ((char) ((char) ((char) ((char) r10))));
        r8 = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x005d, code lost:
        r9 = r6 + r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0060, code lost:
        if (r9 <= r1.length) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0062, code lost:
        r9 = r1.length - r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0064, code lost:
        if (r9 <= 0) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0066, code lost:
        java.lang.System.arraycopy(r11, 0, r1, r6, r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0069, code lost:
        r1 = r0.OyIbF7L6XB();
        r8 = r8 - r9;
        java.lang.System.arraycopy(r11, r9, r1, 0, r8);
        r6 = r8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0073, code lost:
        java.lang.System.arraycopy(r11, 0, r1, r6, r8);
        r6 = r9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0077, code lost:
        r7 = r7 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0029, code lost:
        r8 = r14.charAt(r7);
        r10 = r2[r8];
        r11 = r13.Wja3o2vx62;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final char[] BsUTWEAMAI(java.lang.String r14) {
        /*
            r13 = this;
            oOOO0O0O.o0OOooO0.DxDJysLV5r r0 = r13.eyd3OXAZgV
            if (r0 != 0) goto L_0x000c
            oOOO0O0O.o0OOooO0.DxDJysLV5r r0 = new oOOO0O0O.o0OOooO0.DxDJysLV5r
            r1 = 0
            r0.<init>(r1)
            r13.eyd3OXAZgV = r0
        L_0x000c:
            char[] r1 = r0.R7N8DF4OVS()
            int[] r2 = oOOO0O0O.o0OO0O0.HISPj7KHQ7.BsUTWEAMAI()
            int r3 = r2.length
            int r4 = r14.length()
            r5 = 0
            r6 = r5
            r7 = r6
        L_0x001c:
            if (r7 >= r4) goto L_0x008d
        L_0x001e:
            char r8 = r14.charAt(r7)
            r9 = 1
            if (r8 >= r3) goto L_0x007a
            r10 = r2[r8]
            if (r10 == 0) goto L_0x007a
            char r8 = r14.charAt(r7)
            r10 = r2[r8]
            char[] r11 = r13.Wja3o2vx62
            if (r10 >= 0) goto L_0x0055
            r10 = 117(0x75, float:1.64E-43)
            char r10 = (char) r10
            char r10 = (char) r10
            char r10 = (char) r10
            char r10 = (char) r10
            r11[r9] = r10
            char[] r9 = HC
            int r10 = r8 >> 4
            char r10 = r9[r10]
            char r10 = (char) r10
            char r10 = (char) r10
            char r10 = (char) r10
            char r10 = (char) r10
            r12 = 4
            r11[r12] = r10
            r8 = r8 & 15
            char r8 = r9[r8]
            char r8 = (char) r8
            char r8 = (char) r8
            char r8 = (char) r8
            char r8 = (char) r8
            r9 = 5
            r11[r9] = r8
            r8 = 6
            goto L_0x005d
        L_0x0055:
            char r8 = (char) r10
            char r8 = (char) r8
            char r8 = (char) r8
            char r8 = (char) r8
            char r8 = (char) r8
            r11[r9] = r8
            r8 = 2
        L_0x005d:
            int r9 = r6 + r8
            int r10 = r1.length
            if (r9 <= r10) goto L_0x0073
            int r9 = r1.length
            int r9 = r9 - r6
            if (r9 <= 0) goto L_0x0069
            java.lang.System.arraycopy(r11, r5, r1, r6, r9)
        L_0x0069:
            char[] r1 = r0.OyIbF7L6XB()
            int r8 = r8 - r9
            java.lang.System.arraycopy(r11, r9, r1, r5, r8)
            r6 = r8
            goto L_0x0077
        L_0x0073:
            java.lang.System.arraycopy(r11, r5, r1, r6, r8)
            r6 = r9
        L_0x0077:
            int r7 = r7 + 1
            goto L_0x001c
        L_0x007a:
            int r10 = r1.length
            if (r6 < r10) goto L_0x0082
            char[] r1 = r0.OyIbF7L6XB()
            r6 = r5
        L_0x0082:
            char r8 = (char) r8
            char r8 = (char) r8
            char r8 = (char) r8
            char r8 = (char) r8
            r1[r6] = r8
            int r7 = r7 + 1
            int r6 = r6 + r9
            if (r7 < r4) goto L_0x001e
        L_0x008d:
            r0.OooOO0(r6)
            char[] r14 = r0.eyd3OXAZgV()
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0O0.eyd3OXAZgV.BsUTWEAMAI(java.lang.String):char[]");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0041, code lost:
        if (r4 < r2.length) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0043, code lost:
        r2 = r0.OooO0oo();
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0048, code lost:
        r7 = r5 + 1;
        r9 = r11.charAt(r5);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x004e, code lost:
        if (r9 > 127) goto L_0x009f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0050, code lost:
        r2 = r6[r9];
        r0.OooOo0o(r4);
        r0.eyd3OXAZgV(92);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x005a, code lost:
        if (r2 >= 0) goto L_0x0090;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x005c, code lost:
        r0.eyd3OXAZgV(117);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0063, code lost:
        if (r9 <= 255) goto L_0x007a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0065, code lost:
        r4 = HB;
        r0.eyd3OXAZgV(r4[r9 >> 12]);
        r0.eyd3OXAZgV(r4[(r9 >> 8) & 15]);
        r9 = r9 & 255;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x007a, code lost:
        r0.eyd3OXAZgV(48);
        r0.eyd3OXAZgV(48);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0082, code lost:
        r2 = HB;
        r0.eyd3OXAZgV(r2[r9 >> 4]);
        r2 = r2[r9 & 15];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0090, code lost:
        r2 = (byte) r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0091, code lost:
        r0.eyd3OXAZgV(r2);
        r4 = r0.OooOOOo();
        r2 = r0.OooOOO();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x009c, code lost:
        r5 = r7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00a1, code lost:
        if (r9 > 2047) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00a3, code lost:
        r2[r4] = (byte) ((byte) ((byte) ((byte) ((byte) ((r9 >> 6) | com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor.AUDIO_STREAM)))));
        r5 = (r9 & '?') | 128;
        r4 = r4 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00b9, code lost:
        if (r9 < SURR1_FIRST) goto L_0x0126;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00be, code lost:
        if (r9 <= SURR2_LAST) goto L_0x00c1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c5, code lost:
        if (r9 > SURR1_LAST) goto L_0x0122;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00c7, code lost:
        if (r7 >= r1) goto L_0x011e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00c9, code lost:
        r6 = HISPj7KHQ7(r9, r11.charAt(r7));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x00d4, code lost:
        if (r6 > 1114111) goto L_0x011a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x00d6, code lost:
        r7 = r4 + 1;
        r2[r4] = (byte) ((byte) ((byte) ((byte) ((byte) ((r6 >> 18) | com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor.VIDEO_STREAM_MASK)))));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00e4, code lost:
        if (r7 < r2.length) goto L_0x00eb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x00e6, code lost:
        r2 = r0.OooO0oo();
        r7 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00eb, code lost:
        r4 = r7 + 1;
        r2[r7] = (byte) ((byte) ((byte) ((byte) ((byte) (((r6 >> 12) & 63) | 128)))));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00fb, code lost:
        if (r4 < r2.length) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00fd, code lost:
        r2 = r0.OooO0oo();
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0102, code lost:
        r2[r4] = (byte) ((byte) ((byte) ((byte) ((byte) (((r6 >> 6) & 63) | 128)))));
        r4 = r4 + 1;
        r7 = r5 + 2;
        r5 = (r6 & '?') | 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x011a, code lost:
        Wja3o2vx62(r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x011d, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x011e, code lost:
        Wja3o2vx62(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0121, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x0122, code lost:
        Wja3o2vx62(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x0125, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0126, code lost:
        r5 = r4 + 1;
        r2[r4] = (byte) ((byte) ((byte) ((byte) ((byte) ((r9 >> 12) | 224)))));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0134, code lost:
        if (r5 < r2.length) goto L_0x013b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0136, code lost:
        r2 = r0.OooO0oo();
        r5 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x013b, code lost:
        r4 = r5 + 1;
        r2[r5] = (byte) ((byte) ((byte) ((byte) ((byte) (((r9 >> 6) & 63) | 128)))));
        r5 = (r9 & '?') | 128;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x014f, code lost:
        if (r4 < r2.length) goto L_0x0156;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0151, code lost:
        r2 = r0.OooO0oo();
        r4 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0156, code lost:
        r2[r4] = (byte) ((byte) ((byte) ((byte) ((byte) r5))));
        r4 = r4 + 1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] R7N8DF4OVS(java.lang.String r11) {
        /*
            r10 = this;
            oOOO0O0O.o0OOooO0.Wja3o2vx62 r0 = r10.HISPj7KHQ7
            if (r0 != 0) goto L_0x000b
            oOOO0O0O.o0OOooO0.Wja3o2vx62 r0 = new oOOO0O0O.o0OOooO0.Wja3o2vx62
            r0.<init>()
            r10.HISPj7KHQ7 = r0
        L_0x000b:
            int r1 = r11.length()
            byte[] r2 = r0.OooOOoo()
            r3 = 0
            r4 = r3
            r5 = r4
        L_0x0016:
            if (r5 >= r1) goto L_0x0161
            int[] r6 = oOOO0O0O.o0OO0O0.HISPj7KHQ7.BsUTWEAMAI()
        L_0x001c:
            char r7 = r11.charAt(r5)
            r8 = 127(0x7f, float:1.78E-43)
            if (r7 > r8) goto L_0x0040
            r9 = r6[r7]
            if (r9 == 0) goto L_0x0029
            goto L_0x0040
        L_0x0029:
            int r8 = r2.length
            if (r4 < r8) goto L_0x0031
            byte[] r2 = r0.OooO0oo()
            r4 = r3
        L_0x0031:
            byte r7 = (byte) r7
            byte r7 = (byte) r7
            byte r7 = (byte) r7
            byte r7 = (byte) r7
            byte r7 = (byte) r7
            r2[r4] = r7
            int r5 = r5 + 1
            int r4 = r4 + 1
            if (r5 < r1) goto L_0x001c
            goto L_0x0161
        L_0x0040:
            int r7 = r2.length
            if (r4 < r7) goto L_0x0048
            byte[] r2 = r0.OooO0oo()
            r4 = r3
        L_0x0048:
            int r7 = r5 + 1
            char r9 = r11.charAt(r5)
            if (r9 > r8) goto L_0x009f
            r2 = r6[r9]
            r0.OooOo0o(r4)
            r4 = 92
            r0.eyd3OXAZgV(r4)
            if (r2 >= 0) goto L_0x0090
            r2 = 117(0x75, float:1.64E-43)
            r0.eyd3OXAZgV(r2)
            r2 = 255(0xff, float:3.57E-43)
            if (r9 <= r2) goto L_0x007a
            int r2 = r9 >> 8
            byte[] r4 = HB
            int r5 = r9 >> 12
            byte r5 = r4[r5]
            r0.eyd3OXAZgV(r5)
            r2 = r2 & 15
            byte r2 = r4[r2]
            r0.eyd3OXAZgV(r2)
            r9 = r9 & 255(0xff, float:3.57E-43)
            goto L_0x0082
        L_0x007a:
            r2 = 48
            r0.eyd3OXAZgV(r2)
            r0.eyd3OXAZgV(r2)
        L_0x0082:
            byte[] r2 = HB
            int r4 = r9 >> 4
            byte r4 = r2[r4]
            r0.eyd3OXAZgV(r4)
            r4 = r9 & 15
            byte r2 = r2[r4]
            goto L_0x0091
        L_0x0090:
            byte r2 = (byte) r2
        L_0x0091:
            r0.eyd3OXAZgV(r2)
            int r4 = r0.OooOOOo()
            byte[] r2 = r0.OooOOO()
        L_0x009c:
            r5 = r7
            goto L_0x0016
        L_0x009f:
            r6 = 2047(0x7ff, float:2.868E-42)
            if (r9 > r6) goto L_0x00b6
            int r5 = r9 >> 6
            r5 = r5 | 192(0xc0, float:2.69E-43)
            byte r5 = (byte) r5
            byte r5 = (byte) r5
            byte r5 = (byte) r5
            byte r5 = (byte) r5
            byte r5 = (byte) r5
            r2[r4] = r5
            r5 = r9 & 63
            r5 = r5 | 128(0x80, float:1.794E-43)
            int r4 = r4 + 1
            goto L_0x014e
        L_0x00b6:
            r6 = 55296(0xd800, float:7.7486E-41)
            if (r9 < r6) goto L_0x0126
            r6 = 57343(0xdfff, float:8.0355E-41)
            if (r9 <= r6) goto L_0x00c1
            goto L_0x0126
        L_0x00c1:
            r6 = 56319(0xdbff, float:7.892E-41)
            r8 = 0
            if (r9 > r6) goto L_0x0122
            if (r7 >= r1) goto L_0x011e
            char r6 = r11.charAt(r7)
            int r6 = HISPj7KHQ7(r9, r6)
            r7 = 1114111(0x10ffff, float:1.561202E-39)
            if (r6 > r7) goto L_0x011a
            int r7 = r4 + 1
            int r8 = r6 >> 18
            r8 = r8 | 240(0xf0, float:3.36E-43)
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            r2[r4] = r8
            int r4 = r2.length
            if (r7 < r4) goto L_0x00eb
            byte[] r2 = r0.OooO0oo()
            r7 = r3
        L_0x00eb:
            int r4 = r7 + 1
            int r8 = r6 >> 12
            r8 = r8 & 63
            r8 = r8 | 128(0x80, float:1.794E-43)
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            byte r8 = (byte) r8
            r2[r7] = r8
            int r7 = r2.length
            if (r4 < r7) goto L_0x0102
            byte[] r2 = r0.OooO0oo()
            r4 = r3
        L_0x0102:
            int r7 = r6 >> 6
            r7 = r7 & 63
            r7 = r7 | 128(0x80, float:1.794E-43)
            byte r7 = (byte) r7
            byte r7 = (byte) r7
            byte r7 = (byte) r7
            byte r7 = (byte) r7
            byte r7 = (byte) r7
            r2[r4] = r7
            r6 = r6 & 63
            r6 = r6 | 128(0x80, float:1.794E-43)
            int r4 = r4 + 1
            int r5 = r5 + 2
            r7 = r5
            r5 = r6
            goto L_0x014e
        L_0x011a:
            Wja3o2vx62(r6)
            throw r8
        L_0x011e:
            Wja3o2vx62(r9)
            throw r8
        L_0x0122:
            Wja3o2vx62(r9)
            throw r8
        L_0x0126:
            int r5 = r4 + 1
            int r6 = r9 >> 12
            r6 = r6 | 224(0xe0, float:3.14E-43)
            byte r6 = (byte) r6
            byte r6 = (byte) r6
            byte r6 = (byte) r6
            byte r6 = (byte) r6
            byte r6 = (byte) r6
            r2[r4] = r6
            int r4 = r2.length
            if (r5 < r4) goto L_0x013b
            byte[] r2 = r0.OooO0oo()
            r5 = r3
        L_0x013b:
            int r4 = r5 + 1
            int r6 = r9 >> 6
            r6 = r6 & 63
            r6 = r6 | 128(0x80, float:1.794E-43)
            byte r6 = (byte) r6
            byte r6 = (byte) r6
            byte r6 = (byte) r6
            byte r6 = (byte) r6
            byte r6 = (byte) r6
            r2[r5] = r6
            r5 = r9 & 63
            r5 = r5 | 128(0x80, float:1.794E-43)
        L_0x014e:
            int r6 = r2.length
            if (r4 < r6) goto L_0x0156
            byte[] r2 = r0.OooO0oo()
            r4 = r3
        L_0x0156:
            byte r5 = (byte) r5
            byte r5 = (byte) r5
            byte r5 = (byte) r5
            byte r5 = (byte) r5
            byte r5 = (byte) r5
            r2[r4] = r5
            int r4 = r4 + 1
            goto L_0x009c
        L_0x0161:
            oOOO0O0O.o0OOooO0.Wja3o2vx62 r11 = r10.HISPj7KHQ7
            byte[] r11 = r11.OooO0O0(r4)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0O0.eyd3OXAZgV.R7N8DF4OVS(java.lang.String):byte[]");
    }

    public final byte[] eyd3OXAZgV(String str) {
        int i;
        C4495Wja3o2vx62 wja3o2vx62 = this.HISPj7KHQ7;
        if (wja3o2vx62 == null) {
            wja3o2vx62 = new C4495Wja3o2vx62();
            this.HISPj7KHQ7 = wja3o2vx62;
        }
        int length = str.length();
        byte[] OooOOoo = wja3o2vx62.OooOOoo();
        int length2 = OooOOoo.length;
        int i2 = 0;
        int i3 = 0;
        loop0:
        while (true) {
            if (i3 >= length) {
                break;
            }
            int i4 = i3 + 1;
            int charAt = str.charAt(i3);
            while (charAt <= 127) {
                if (i2 >= length2) {
                    OooOOoo = wja3o2vx62.OooO0oo();
                    length2 = OooOOoo.length;
                    i2 = 0;
                }
                int i5 = i2 + 1;
                OooOOoo[i2] = (byte) ((byte) ((byte) ((byte) ((byte) charAt))));
                if (i4 >= length) {
                    i2 = i5;
                    break loop0;
                }
                charAt = str.charAt(i4);
                i4++;
                i2 = i5;
            }
            if (i2 >= length2) {
                OooOOoo = wja3o2vx62.OooO0oo();
                length2 = OooOOoo.length;
                i2 = 0;
            }
            if (charAt < 2048) {
                OooOOoo[i2] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt >> 6) | PsExtractor.AUDIO_STREAM)))));
                i = i2 + 1;
            } else if (charAt < SURR1_FIRST || charAt > SURR2_LAST) {
                int i6 = i2 + 1;
                OooOOoo[i2] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt >> 12) | 224)))));
                if (i6 >= length2) {
                    OooOOoo = wja3o2vx62.OooO0oo();
                    length2 = OooOOoo.length;
                    i6 = 0;
                }
                i = i6 + 1;
                OooOOoo[i6] = (byte) ((byte) ((byte) ((byte) ((byte) (((charAt >> 6) & 63) | 128)))));
            } else if (charAt > SURR1_LAST) {
                Wja3o2vx62(charAt);
                throw null;
            } else if (i4 < length) {
                charAt = HISPj7KHQ7(charAt, str.charAt(i4));
                if (charAt <= 1114111) {
                    int i7 = i2 + 1;
                    OooOOoo[i2] = (byte) ((byte) ((byte) ((byte) ((byte) ((charAt >> 18) | PsExtractor.VIDEO_STREAM_MASK)))));
                    if (i7 >= length2) {
                        OooOOoo = wja3o2vx62.OooO0oo();
                        length2 = OooOOoo.length;
                        i7 = 0;
                    }
                    int i8 = i7 + 1;
                    OooOOoo[i7] = (byte) ((byte) ((byte) ((byte) ((byte) (((charAt >> 12) & 63) | 128)))));
                    if (i8 >= length2) {
                        OooOOoo = wja3o2vx62.OooO0oo();
                        length2 = OooOOoo.length;
                        i8 = 0;
                    }
                    OooOOoo[i8] = (byte) ((byte) ((byte) ((byte) ((byte) (((charAt >> 6) & 63) | 128)))));
                    i = i8 + 1;
                    i4++;
                } else {
                    Wja3o2vx62(charAt);
                    throw null;
                }
            } else {
                Wja3o2vx62(charAt);
                throw null;
            }
            int i9 = i4;
            int i10 = charAt;
            i3 = i9;
            if (i >= length2) {
                OooOOoo = wja3o2vx62.OooO0oo();
                length2 = OooOOoo.length;
                i = 0;
            }
            OooOOoo[i] = (byte) ((byte) ((byte) ((byte) ((byte) ((i10 & 63) | 128)))));
            i2 = i + 1;
        }
        return this.HISPj7KHQ7.OooO0O0(i2);
    }
}
