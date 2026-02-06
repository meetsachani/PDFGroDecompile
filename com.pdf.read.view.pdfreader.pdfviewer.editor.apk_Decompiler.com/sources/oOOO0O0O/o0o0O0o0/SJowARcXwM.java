package oOOO0O0O.o0o0O0o0;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.EnumMap;
import oOOO0O0O.o0o0O00O.C6228Wja3o2vx62;

public final class SJowARcXwM extends C6244OooO0Oo {
    private static final int CODE_WIDTH = 95;

    public final boolean[] OooOo0o(String str) {
        int length = str.length();
        if (length == 12) {
            try {
                str = str + OooO0OO.o000oOoO(str);
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        } else if (length == 13) {
            try {
                if (!OooO0OO.OoooOO0(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 12 or 13 digits long, but got ".concat(String.valueOf(length)));
        }
        int i = cWbN6pumKk.R7N8DF4OVS[Character.digit(str.charAt(0), 10)];
        boolean[] zArr = new boolean[95];
        int OooO0OO = C6887OooO0oo.OooO0OO(zArr, 0, OooO0OO.HISPj7KHQ7, true);
        for (int i2 = 1; i2 <= 6; i2++) {
            int digit = Character.digit(str.charAt(i2), 10);
            if (((i >> (6 - i2)) & 1) == 1) {
                digit += 10;
            }
            OooO0OO += C6887OooO0oo.OooO0OO(zArr, OooO0OO, OooO0OO.BsUTWEAMAI[digit], false);
        }
        int OooO0OO2 = C6887OooO0oo.OooO0OO(zArr, OooO0OO, OooO0OO.Wja3o2vx62, false) + OooO0OO;
        for (int i3 = 7; i3 <= 12; i3++) {
            OooO0OO2 += C6887OooO0oo.OooO0OO(zArr, OooO0OO2, OooO0OO.DxDJysLV5r[Character.digit(str.charAt(i3), 10)], true);
        }
        C6887OooO0oo.OooO0OO(zArr, OooO0OO2, OooO0OO.HISPj7KHQ7, true);
        return zArr;
    }

    public final C6228Wja3o2vx62 cWbN6pumKk(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        if (barcodeFormat == BarcodeFormat.EAN_13) {
            return super.cWbN6pumKk(str, barcodeFormat, enumMap);
        }
        throw new IllegalArgumentException("Can only encode EAN_13, but got ".concat(String.valueOf(barcodeFormat)));
    }
}
