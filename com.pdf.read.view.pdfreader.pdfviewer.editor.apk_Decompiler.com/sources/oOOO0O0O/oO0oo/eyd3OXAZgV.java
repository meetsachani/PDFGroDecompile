package oOOO0O0O.oO0Oo;

import com.artifex.sonui.editor.R;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.vungle.ads.internal.protos.Sdk$SDKError;

public final class eyd3OXAZgV {
    private static final eyd3OXAZgV[] VERSIONS = HISPj7KHQ7();
    private static final int[] VERSION_DECODE_INFO = {31892, 34236, 39577, 42195, 48118, 51042, 55367, 58893, 63784, 68472, 70749, 76311, 79154, 84390, 87683, 92361, 96236, 102084, 102881, 110507, 110734, 117786, 119615, 126325, 127568, 133589, 136944, 141498, 145311, 150283, 152622, 158308, 161089, 167017};
    private final int[] alignmentPatternCenters;
    private final C6856Wja3o2vx62[] ecBlocks;
    private final int totalCodewords;
    private final int versionNumber;

    public eyd3OXAZgV(int i, int[] iArr, C6856Wja3o2vx62... wja3o2vx62Arr) {
        this.versionNumber = i;
        this.alignmentPatternCenters = iArr;
        this.ecBlocks = wja3o2vx62Arr;
        int Wja3o2vx62 = wja3o2vx62Arr[0].Wja3o2vx62();
        int i2 = 0;
        for (C6855HISPj7KHQ7 hISPj7KHQ7 : wja3o2vx62Arr[0].HISPj7KHQ7()) {
            i2 += (hISPj7KHQ7.Wja3o2vx62() + Wja3o2vx62) * hISPj7KHQ7.HISPj7KHQ7();
        }
        this.totalCodewords = i2;
    }

    public static eyd3OXAZgV BsUTWEAMAI(int i) {
        if (i > 0 && i <= 40) {
            return VERSIONS[i - 1];
        }
        throw new IllegalArgumentException();
    }

    public static eyd3OXAZgV[] HISPj7KHQ7() {
        eyd3OXAZgV eyd3oxazgv = r1;
        eyd3OXAZgV eyd3oxazgv2 = new eyd3OXAZgV(1, new int[0], new C6856Wja3o2vx62(7, new C6855HISPj7KHQ7(1, 19)), new C6856Wja3o2vx62(10, new C6855HISPj7KHQ7(1, 16)), new C6856Wja3o2vx62(13, new C6855HISPj7KHQ7(1, 13)), new C6856Wja3o2vx62(17, new C6855HISPj7KHQ7(1, 9)));
        eyd3OXAZgV eyd3oxazgv3 = r2;
        eyd3OXAZgV eyd3oxazgv4 = new eyd3OXAZgV(2, new int[]{6, 18}, new C6856Wja3o2vx62(10, new C6855HISPj7KHQ7(1, 34)), new C6856Wja3o2vx62(16, new C6855HISPj7KHQ7(1, 28)), new C6856Wja3o2vx62(22, new C6855HISPj7KHQ7(1, 22)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(1, 16)));
        eyd3OXAZgV eyd3oxazgv5 = r3;
        eyd3OXAZgV eyd3oxazgv6 = new eyd3OXAZgV(3, new int[]{6, 22}, new C6856Wja3o2vx62(15, new C6855HISPj7KHQ7(1, 55)), new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(1, 44)), new C6856Wja3o2vx62(18, new C6855HISPj7KHQ7(2, 17)), new C6856Wja3o2vx62(22, new C6855HISPj7KHQ7(2, 13)));
        eyd3OXAZgV eyd3oxazgv7 = r4;
        eyd3OXAZgV eyd3oxazgv8 = new eyd3OXAZgV(4, new int[]{6, 26}, new C6856Wja3o2vx62(20, new C6855HISPj7KHQ7(1, 80)), new C6856Wja3o2vx62(18, new C6855HISPj7KHQ7(2, 32)), new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(2, 24)), new C6856Wja3o2vx62(16, new C6855HISPj7KHQ7(4, 9)));
        eyd3OXAZgV eyd3oxazgv9 = r5;
        eyd3OXAZgV eyd3oxazgv10 = new eyd3OXAZgV(5, new int[]{6, 30}, new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(1, 108)), new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(2, 43)), new C6856Wja3o2vx62(18, new C6855HISPj7KHQ7(2, 15), new C6855HISPj7KHQ7(2, 16)), new C6856Wja3o2vx62(22, new C6855HISPj7KHQ7(2, 11), new C6855HISPj7KHQ7(2, 12)));
        eyd3OXAZgV eyd3oxazgv11 = r6;
        eyd3OXAZgV eyd3oxazgv12 = new eyd3OXAZgV(6, new int[]{6, 34}, new C6856Wja3o2vx62(18, new C6855HISPj7KHQ7(2, 68)), new C6856Wja3o2vx62(16, new C6855HISPj7KHQ7(4, 27)), new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(4, 19)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(4, 15)));
        eyd3OXAZgV eyd3oxazgv13 = r8;
        eyd3OXAZgV eyd3oxazgv14 = eyd3oxazgv;
        eyd3OXAZgV eyd3oxazgv15 = new eyd3OXAZgV(7, new int[]{6, 22, 38}, new C6856Wja3o2vx62(20, new C6855HISPj7KHQ7(2, 78)), new C6856Wja3o2vx62(18, new C6855HISPj7KHQ7(4, 31)), new C6856Wja3o2vx62(18, new C6855HISPj7KHQ7(2, 14), new C6855HISPj7KHQ7(4, 15)), new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(4, 13), new C6855HISPj7KHQ7(1, 14)));
        eyd3OXAZgV eyd3oxazgv16 = r0;
        eyd3OXAZgV eyd3oxazgv17 = eyd3oxazgv3;
        eyd3OXAZgV eyd3oxazgv18 = new eyd3OXAZgV(8, new int[]{6, 24, 42}, new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(2, 97)), new C6856Wja3o2vx62(22, new C6855HISPj7KHQ7(2, 38), new C6855HISPj7KHQ7(2, 39)), new C6856Wja3o2vx62(22, new C6855HISPj7KHQ7(4, 18), new C6855HISPj7KHQ7(2, 19)), new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(4, 14), new C6855HISPj7KHQ7(2, 15)));
        eyd3OXAZgV eyd3oxazgv19 = r0;
        eyd3OXAZgV eyd3oxazgv20 = eyd3oxazgv5;
        eyd3OXAZgV eyd3oxazgv21 = new eyd3OXAZgV(9, new int[]{6, 26, 46}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(2, 116)), new C6856Wja3o2vx62(22, new C6855HISPj7KHQ7(3, 36), new C6855HISPj7KHQ7(2, 37)), new C6856Wja3o2vx62(20, new C6855HISPj7KHQ7(4, 16), new C6855HISPj7KHQ7(4, 17)), new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(4, 12), new C6855HISPj7KHQ7(4, 13)));
        eyd3OXAZgV eyd3oxazgv22 = r0;
        eyd3OXAZgV eyd3oxazgv23 = eyd3oxazgv7;
        eyd3OXAZgV eyd3oxazgv24 = new eyd3OXAZgV(10, new int[]{6, 28, 50}, new C6856Wja3o2vx62(18, new C6855HISPj7KHQ7(2, 68), new C6855HISPj7KHQ7(2, 69)), new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(4, 43), new C6855HISPj7KHQ7(1, 44)), new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(6, 19), new C6855HISPj7KHQ7(2, 20)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(6, 15), new C6855HISPj7KHQ7(2, 16)));
        eyd3OXAZgV eyd3oxazgv25 = r0;
        eyd3OXAZgV eyd3oxazgv26 = eyd3oxazgv9;
        eyd3OXAZgV eyd3oxazgv27 = new eyd3OXAZgV(11, new int[]{6, 30, 54}, new C6856Wja3o2vx62(20, new C6855HISPj7KHQ7(4, 81)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(1, 50), new C6855HISPj7KHQ7(4, 51)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(4, 22), new C6855HISPj7KHQ7(4, 23)), new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(3, 12), new C6855HISPj7KHQ7(8, 13)));
        eyd3OXAZgV eyd3oxazgv28 = r0;
        eyd3OXAZgV eyd3oxazgv29 = eyd3oxazgv11;
        eyd3OXAZgV eyd3oxazgv30 = new eyd3OXAZgV(12, new int[]{6, 32, 58}, new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(2, 92), new C6855HISPj7KHQ7(2, 93)), new C6856Wja3o2vx62(22, new C6855HISPj7KHQ7(6, 36), new C6855HISPj7KHQ7(2, 37)), new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(4, 20), new C6855HISPj7KHQ7(6, 21)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(7, 14), new C6855HISPj7KHQ7(4, 15)));
        eyd3OXAZgV eyd3oxazgv31 = r0;
        eyd3OXAZgV eyd3oxazgv32 = eyd3oxazgv13;
        eyd3OXAZgV eyd3oxazgv33 = new eyd3OXAZgV(13, new int[]{6, 34, 62}, new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(4, 107)), new C6856Wja3o2vx62(22, new C6855HISPj7KHQ7(8, 37), new C6855HISPj7KHQ7(1, 38)), new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(8, 20), new C6855HISPj7KHQ7(4, 21)), new C6856Wja3o2vx62(22, new C6855HISPj7KHQ7(12, 11), new C6855HISPj7KHQ7(4, 12)));
        eyd3OXAZgV eyd3oxazgv34 = r0;
        eyd3OXAZgV eyd3oxazgv35 = eyd3oxazgv16;
        eyd3OXAZgV eyd3oxazgv36 = new eyd3OXAZgV(14, new int[]{6, 26, 46, 66}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(3, 115), new C6855HISPj7KHQ7(1, 116)), new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(4, 40), new C6855HISPj7KHQ7(5, 41)), new C6856Wja3o2vx62(20, new C6855HISPj7KHQ7(11, 16), new C6855HISPj7KHQ7(5, 17)), new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(11, 12), new C6855HISPj7KHQ7(5, 13)));
        eyd3OXAZgV eyd3oxazgv37 = r0;
        eyd3OXAZgV eyd3oxazgv38 = eyd3oxazgv19;
        eyd3OXAZgV eyd3oxazgv39 = new eyd3OXAZgV(15, new int[]{6, 26, 48, 70}, new C6856Wja3o2vx62(22, new C6855HISPj7KHQ7(5, 87), new C6855HISPj7KHQ7(1, 88)), new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(5, 41), new C6855HISPj7KHQ7(5, 42)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(5, 24), new C6855HISPj7KHQ7(7, 25)), new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(11, 12), new C6855HISPj7KHQ7(7, 13)));
        eyd3OXAZgV eyd3oxazgv40 = r0;
        eyd3OXAZgV eyd3oxazgv41 = eyd3oxazgv22;
        eyd3OXAZgV eyd3oxazgv42 = new eyd3OXAZgV(16, new int[]{6, 26, 50, 74}, new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(5, 98), new C6855HISPj7KHQ7(1, 99)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(7, 45), new C6855HISPj7KHQ7(3, 46)), new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(15, 19), new C6855HISPj7KHQ7(2, 20)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(3, 15), new C6855HISPj7KHQ7(13, 16)));
        eyd3OXAZgV eyd3oxazgv43 = r0;
        eyd3OXAZgV eyd3oxazgv44 = new eyd3OXAZgV(17, new int[]{6, 30, 54, 78}, new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(1, 107), new C6855HISPj7KHQ7(5, 108)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(10, 46), new C6855HISPj7KHQ7(1, 47)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(1, 22), new C6855HISPj7KHQ7(15, 23)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(2, 14), new C6855HISPj7KHQ7(17, 15)));
        eyd3OXAZgV eyd3oxazgv45 = r0;
        eyd3OXAZgV eyd3oxazgv46 = new eyd3OXAZgV(18, new int[]{6, 30, 56, 82}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(5, R.styleable.AppCompatTheme_windowNoTitle), new C6855HISPj7KHQ7(1, Sdk$SDKError.Reason.TPAT_ERROR_VALUE)), new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(9, 43), new C6855HISPj7KHQ7(4, 44)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(17, 22), new C6855HISPj7KHQ7(1, 23)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(2, 14), new C6855HISPj7KHQ7(19, 15)));
        eyd3OXAZgV eyd3oxazgv47 = r0;
        eyd3OXAZgV eyd3oxazgv48 = new eyd3OXAZgV(19, new int[]{6, 30, 58, 86}, new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(3, 113), new C6855HISPj7KHQ7(4, 114)), new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(3, 44), new C6855HISPj7KHQ7(11, 45)), new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(17, 21), new C6855HISPj7KHQ7(4, 22)), new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(9, 13), new C6855HISPj7KHQ7(16, 14)));
        eyd3OXAZgV eyd3oxazgv49 = r0;
        eyd3OXAZgV eyd3oxazgv50 = new eyd3OXAZgV(20, new int[]{6, 34, 62, 90}, new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(3, 107), new C6855HISPj7KHQ7(5, 108)), new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(3, 41), new C6855HISPj7KHQ7(13, 42)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(15, 24), new C6855HISPj7KHQ7(5, 25)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(15, 15), new C6855HISPj7KHQ7(10, 16)));
        eyd3OXAZgV eyd3oxazgv51 = r0;
        eyd3OXAZgV eyd3oxazgv52 = new eyd3OXAZgV(21, new int[]{6, 28, 50, 72, 94}, new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(4, 116), new C6855HISPj7KHQ7(4, 117)), new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(17, 42)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(17, 22), new C6855HISPj7KHQ7(6, 23)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(19, 16), new C6855HISPj7KHQ7(6, 17)));
        eyd3OXAZgV eyd3oxazgv53 = r0;
        eyd3OXAZgV eyd3oxazgv54 = new eyd3OXAZgV(22, new int[]{6, 26, 50, 74, 98}, new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(2, 111), new C6855HISPj7KHQ7(7, 112)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(17, 46)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(7, 24), new C6855HISPj7KHQ7(16, 25)), new C6856Wja3o2vx62(24, new C6855HISPj7KHQ7(34, 13)));
        eyd3OXAZgV eyd3oxazgv55 = r0;
        eyd3OXAZgV eyd3oxazgv56 = new eyd3OXAZgV(23, new int[]{6, 30, 54, 78, 102}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(4, Sdk$SDKError.Reason.TPAT_ERROR_VALUE), new C6855HISPj7KHQ7(5, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(4, 47), new C6855HISPj7KHQ7(14, 48)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(11, 24), new C6855HISPj7KHQ7(14, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(16, 15), new C6855HISPj7KHQ7(14, 16)));
        eyd3OXAZgV eyd3oxazgv57 = r0;
        eyd3OXAZgV eyd3oxazgv58 = new eyd3OXAZgV(24, new int[]{6, 28, 54, 80, 106}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(6, 117), new C6855HISPj7KHQ7(4, 118)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(6, 45), new C6855HISPj7KHQ7(14, 46)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(11, 24), new C6855HISPj7KHQ7(16, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(30, 16), new C6855HISPj7KHQ7(2, 17)));
        eyd3OXAZgV eyd3oxazgv59 = r0;
        eyd3OXAZgV eyd3oxazgv60 = new eyd3OXAZgV(25, new int[]{6, 32, 58, 84, 110}, new C6856Wja3o2vx62(26, new C6855HISPj7KHQ7(8, 106), new C6855HISPj7KHQ7(4, 107)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(8, 47), new C6855HISPj7KHQ7(13, 48)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(7, 24), new C6855HISPj7KHQ7(22, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(22, 15), new C6855HISPj7KHQ7(13, 16)));
        eyd3OXAZgV eyd3oxazgv61 = r0;
        eyd3OXAZgV eyd3oxazgv62 = new eyd3OXAZgV(26, new int[]{6, 30, 58, 86, 114}, new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(10, 114), new C6855HISPj7KHQ7(2, 115)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(19, 46), new C6855HISPj7KHQ7(4, 47)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(28, 22), new C6855HISPj7KHQ7(6, 23)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(33, 16), new C6855HISPj7KHQ7(4, 17)));
        eyd3OXAZgV eyd3oxazgv63 = r0;
        eyd3OXAZgV eyd3oxazgv64 = new eyd3OXAZgV(27, new int[]{6, 34, 62, 90, 118}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(8, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE), new C6855HISPj7KHQ7(4, Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(22, 45), new C6855HISPj7KHQ7(3, 46)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(8, 23), new C6855HISPj7KHQ7(26, 24)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(12, 15), new C6855HISPj7KHQ7(28, 16)));
        eyd3OXAZgV eyd3oxazgv65 = r0;
        eyd3OXAZgV eyd3oxazgv66 = new eyd3OXAZgV(28, new int[]{6, 26, 50, 74, 98, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(3, 117), new C6855HISPj7KHQ7(10, 118)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(3, 45), new C6855HISPj7KHQ7(23, 46)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(4, 24), new C6855HISPj7KHQ7(31, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(11, 15), new C6855HISPj7KHQ7(31, 16)));
        eyd3OXAZgV eyd3oxazgv67 = r0;
        eyd3OXAZgV eyd3oxazgv68 = new eyd3OXAZgV(29, new int[]{6, 30, 54, 78, 102, 126}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(7, 116), new C6855HISPj7KHQ7(7, 117)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(21, 45), new C6855HISPj7KHQ7(7, 46)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(1, 23), new C6855HISPj7KHQ7(37, 24)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(19, 15), new C6855HISPj7KHQ7(26, 16)));
        eyd3OXAZgV eyd3oxazgv69 = r0;
        eyd3OXAZgV eyd3oxazgv70 = new eyd3OXAZgV(30, new int[]{6, 26, 52, 78, 104, 130}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(5, 115), new C6855HISPj7KHQ7(10, 116)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(19, 47), new C6855HISPj7KHQ7(10, 48)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(15, 24), new C6855HISPj7KHQ7(25, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(23, 15), new C6855HISPj7KHQ7(25, 16)));
        eyd3OXAZgV eyd3oxazgv71 = r0;
        eyd3OXAZgV eyd3oxazgv72 = new eyd3OXAZgV(31, new int[]{6, 30, 56, 82, 108, 134}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(13, 115), new C6855HISPj7KHQ7(3, 116)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(2, 46), new C6855HISPj7KHQ7(29, 47)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(42, 24), new C6855HISPj7KHQ7(1, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(23, 15), new C6855HISPj7KHQ7(28, 16)));
        eyd3OXAZgV eyd3oxazgv73 = r0;
        eyd3OXAZgV eyd3oxazgv74 = new eyd3OXAZgV(32, new int[]{6, 34, 60, 86, 112, 138}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(17, 115)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(10, 46), new C6855HISPj7KHQ7(23, 47)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(10, 24), new C6855HISPj7KHQ7(35, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(19, 15), new C6855HISPj7KHQ7(35, 16)));
        eyd3OXAZgV eyd3oxazgv75 = r0;
        eyd3OXAZgV eyd3oxazgv76 = new eyd3OXAZgV(33, new int[]{6, 30, 58, 86, 114, 142}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(17, 115), new C6855HISPj7KHQ7(1, 116)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(14, 46), new C6855HISPj7KHQ7(21, 47)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(29, 24), new C6855HISPj7KHQ7(19, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(11, 15), new C6855HISPj7KHQ7(46, 16)));
        eyd3OXAZgV eyd3oxazgv77 = r0;
        eyd3OXAZgV eyd3oxazgv78 = new eyd3OXAZgV(34, new int[]{6, 34, 62, 90, 118, 146}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(13, 115), new C6855HISPj7KHQ7(6, 116)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(14, 46), new C6855HISPj7KHQ7(23, 47)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(44, 24), new C6855HISPj7KHQ7(7, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(59, 16), new C6855HISPj7KHQ7(1, 17)));
        eyd3OXAZgV eyd3oxazgv79 = r0;
        eyd3OXAZgV eyd3oxazgv80 = new eyd3OXAZgV(35, new int[]{6, 30, 54, 78, 102, 126, 150}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(12, Sdk$SDKError.Reason.TPAT_ERROR_VALUE), new C6855HISPj7KHQ7(7, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(12, 47), new C6855HISPj7KHQ7(26, 48)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(39, 24), new C6855HISPj7KHQ7(14, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(22, 15), new C6855HISPj7KHQ7(41, 16)));
        eyd3OXAZgV eyd3oxazgv81 = r0;
        eyd3OXAZgV eyd3oxazgv82 = new eyd3OXAZgV(36, new int[]{6, 24, 50, 76, 102, 128, 154}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(6, Sdk$SDKError.Reason.TPAT_ERROR_VALUE), new C6855HISPj7KHQ7(14, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(6, 47), new C6855HISPj7KHQ7(34, 48)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(46, 24), new C6855HISPj7KHQ7(10, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(2, 15), new C6855HISPj7KHQ7(64, 16)));
        eyd3OXAZgV eyd3oxazgv83 = r0;
        eyd3OXAZgV eyd3oxazgv84 = new eyd3OXAZgV(37, new int[]{6, 28, 54, 80, 106, Sdk$SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 158}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(17, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE), new C6855HISPj7KHQ7(4, Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(29, 46), new C6855HISPj7KHQ7(14, 47)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(49, 24), new C6855HISPj7KHQ7(10, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(24, 15), new C6855HISPj7KHQ7(46, 16)));
        eyd3OXAZgV eyd3oxazgv85 = r0;
        eyd3OXAZgV eyd3oxazgv86 = new eyd3OXAZgV(38, new int[]{6, 32, 58, 84, 110, Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE, 162}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(4, Sdk$SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE), new C6855HISPj7KHQ7(18, Sdk$SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(13, 46), new C6855HISPj7KHQ7(32, 47)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(48, 24), new C6855HISPj7KHQ7(14, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(42, 15), new C6855HISPj7KHQ7(32, 16)));
        eyd3OXAZgV eyd3oxazgv87 = r0;
        eyd3OXAZgV eyd3oxazgv88 = new eyd3OXAZgV(39, new int[]{6, 26, 54, 82, 110, 138, 166}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(20, 117), new C6855HISPj7KHQ7(4, 118)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(40, 47), new C6855HISPj7KHQ7(7, 48)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(43, 24), new C6855HISPj7KHQ7(22, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(10, 15), new C6855HISPj7KHQ7(67, 16)));
        eyd3OXAZgV eyd3oxazgv89 = r0;
        eyd3OXAZgV eyd3oxazgv90 = new eyd3OXAZgV(40, new int[]{6, 30, 58, 86, 114, 142, 170}, new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(19, 118), new C6855HISPj7KHQ7(6, 119)), new C6856Wja3o2vx62(28, new C6855HISPj7KHQ7(18, 47), new C6855HISPj7KHQ7(31, 48)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(34, 24), new C6855HISPj7KHQ7(34, 25)), new C6856Wja3o2vx62(30, new C6855HISPj7KHQ7(20, 15), new C6855HISPj7KHQ7(61, 16)));
        return new eyd3OXAZgV[]{eyd3oxazgv14, eyd3oxazgv17, eyd3oxazgv20, eyd3oxazgv23, eyd3oxazgv26, eyd3oxazgv29, eyd3oxazgv32, eyd3oxazgv35, eyd3oxazgv38, eyd3oxazgv41, eyd3oxazgv25, eyd3oxazgv28, eyd3oxazgv31, eyd3oxazgv34, eyd3oxazgv37, eyd3oxazgv40, eyd3oxazgv43, eyd3oxazgv45, eyd3oxazgv47, eyd3oxazgv49, eyd3oxazgv51, eyd3oxazgv53, eyd3oxazgv55, eyd3oxazgv57, eyd3oxazgv59, eyd3oxazgv61, eyd3oxazgv63, eyd3oxazgv65, eyd3oxazgv67, eyd3oxazgv69, eyd3oxazgv71, eyd3oxazgv73, eyd3oxazgv75, eyd3oxazgv77, eyd3oxazgv79, eyd3oxazgv81, eyd3oxazgv83, eyd3oxazgv85, eyd3oxazgv87, eyd3oxazgv89};
    }

    public final int DxDJysLV5r() {
        return this.totalCodewords;
    }

    public final int R7N8DF4OVS() {
        return this.versionNumber;
    }

    public final int Wja3o2vx62() {
        return (this.versionNumber * 4) + 17;
    }

    public final C6856Wja3o2vx62 eyd3OXAZgV(ErrorCorrectionLevel errorCorrectionLevel) {
        return this.ecBlocks[errorCorrectionLevel.ordinal()];
    }

    public final String toString() {
        return String.valueOf(this.versionNumber);
    }
}
