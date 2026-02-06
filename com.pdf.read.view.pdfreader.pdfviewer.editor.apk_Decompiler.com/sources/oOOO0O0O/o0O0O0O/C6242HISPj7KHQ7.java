package oOOO0O0O.o0o0O0o;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.pdf417.encoder.Compaction;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.EnumMap;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0o00ooo.C6199BsUTWEAMAI;
import oOOO0O0O.o0o0O00O.C6228Wja3o2vx62;
import oOOO0O0O.o0o0O0oO.C6252eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0o0O0o.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C6242HISPj7KHQ7 implements C6199BsUTWEAMAI {
    private static final int DEFAULT_ERROR_CORRECTION_LEVEL = 2;
    private static final int WHITE_SPACE = 30;

    public static C6228Wja3o2vx62 HISPj7KHQ7(byte[][] bArr, int i) {
        int i2 = i * 2;
        C6228Wja3o2vx62 wja3o2vx62 = new C6228Wja3o2vx62(bArr[0].length + i2, bArr.length + i2);
        wja3o2vx62.HISPj7KHQ7();
        int DxDJysLV5r = (wja3o2vx62.DxDJysLV5r() - i) - 1;
        int i3 = 0;
        while (i3 < bArr.length) {
            byte[] bArr2 = bArr[i3];
            for (int i4 = 0; i4 < bArr[0].length; i4++) {
                if (bArr2[i4] == 1) {
                    wja3o2vx62.R7N8DF4OVS(i4 + i, DxDJysLV5r);
                }
            }
            i3++;
            DxDJysLV5r--;
        }
        return wja3o2vx62;
    }

    public static byte[][] Wja3o2vx62(byte[][] bArr) {
        int length = bArr[0].length;
        int[] iArr = new int[2];
        iArr[1] = bArr.length;
        iArr[0] = length;
        byte[][] bArr2 = (byte[][]) Array.newInstance(Byte.TYPE, iArr);
        for (int i = 0; i < bArr.length; i++) {
            int length2 = (bArr.length - i) - 1;
            for (int i2 = 0; i2 < bArr[0].length; i2++) {
                bArr2[i2][length2] = bArr[i][i2];
            }
        }
        return bArr2;
    }

    public final C6228Wja3o2vx62 cWbN6pumKk(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        boolean z;
        if (barcodeFormat == BarcodeFormat.PDF_417) {
            C6252eyd3OXAZgV eyd3oxazgv = new C6252eyd3OXAZgV();
            EncodeHintType encodeHintType = EncodeHintType.PDF417_COMPACT;
            if (enumMap.containsKey(encodeHintType)) {
                eyd3oxazgv.DxDJysLV5r(Boolean.valueOf(enumMap.get(encodeHintType).toString()).booleanValue());
            }
            EncodeHintType encodeHintType2 = EncodeHintType.PDF417_COMPACTION;
            if (enumMap.containsKey(encodeHintType2)) {
                eyd3oxazgv.BsUTWEAMAI(Compaction.valueOf(enumMap.get(encodeHintType2).toString()));
            }
            EncodeHintType encodeHintType3 = EncodeHintType.PDF417_DIMENSIONS;
            if (!enumMap.containsKey(encodeHintType3)) {
                EncodeHintType encodeHintType4 = EncodeHintType.MARGIN;
                int parseInt = enumMap.containsKey(encodeHintType4) ? Integer.parseInt(enumMap.get(encodeHintType4).toString()) : 30;
                EncodeHintType encodeHintType5 = EncodeHintType.ERROR_CORRECTION;
                int parseInt2 = enumMap.containsKey(encodeHintType5) ? Integer.parseInt(enumMap.get(encodeHintType5).toString()) : 2;
                EncodeHintType encodeHintType6 = EncodeHintType.CHARACTER_SET;
                if (enumMap.containsKey(encodeHintType6)) {
                    eyd3oxazgv.R7N8DF4OVS(Charset.forName(enumMap.get(encodeHintType6).toString()));
                }
                eyd3oxazgv.Wja3o2vx62(parseInt2, str);
                byte[][] Wja3o2vx62 = eyd3oxazgv.eyd3OXAZgV().Wja3o2vx62(1, 4);
                if (Wja3o2vx62[0].length < Wja3o2vx62.length) {
                    Wja3o2vx62 = Wja3o2vx62(Wja3o2vx62);
                    z = true;
                } else {
                    z = false;
                }
                int length = 200 / Wja3o2vx62[0].length;
                int length2 = 200 / Wja3o2vx62.length;
                if (length >= length2) {
                    length = length2;
                }
                if (length <= 1) {
                    return HISPj7KHQ7(Wja3o2vx62, parseInt);
                }
                byte[][] Wja3o2vx622 = eyd3oxazgv.eyd3OXAZgV().Wja3o2vx62(length, length << 2);
                if (z) {
                    Wja3o2vx622 = Wja3o2vx62(Wja3o2vx622);
                }
                return HISPj7KHQ7(Wja3o2vx622, parseInt);
            }
            C2371HISPj7KHQ7.OooOo00(enumMap.get(encodeHintType3));
            throw null;
        }
        throw new IllegalArgumentException("Can only encode PDF_417, but got ".concat(String.valueOf(barcodeFormat)));
    }
}
