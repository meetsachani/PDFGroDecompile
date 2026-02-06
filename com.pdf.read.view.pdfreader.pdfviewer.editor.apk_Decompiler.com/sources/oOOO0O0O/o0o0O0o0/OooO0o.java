package oOOO0O0O.o0o0O0o0;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.FormatException;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.EnumMap;
import oOOO0O0O.o0o0O00O.C6228Wja3o2vx62;

public final class OooO0o extends C6244OooO0Oo {
    private static final int CODE_WIDTH = 51;

    public final boolean[] OooOo0o(String str) {
        int length = str.length();
        if (length == 7) {
            try {
                str = str + OooO0OO.o000oOoO(C6245OooO0o0.OoooOOO(str));
            } catch (FormatException e) {
                throw new IllegalArgumentException(e);
            }
        } else if (length == 8) {
            try {
                if (!OooO0OO.OoooOO0(str)) {
                    throw new IllegalArgumentException("Contents do not pass checksum");
                }
            } catch (FormatException unused) {
                throw new IllegalArgumentException("Illegal contents");
            }
        } else {
            throw new IllegalArgumentException("Requested contents should be 8 digits long, but got ".concat(String.valueOf(length)));
        }
        int digit = Character.digit(str.charAt(0), 10);
        if (digit == 0 || digit == 1) {
            int i = C6245OooO0o0.R7N8DF4OVS[digit][Character.digit(str.charAt(7), 10)];
            boolean[] zArr = new boolean[51];
            int OooO0OO = C6887OooO0oo.OooO0OO(zArr, 0, OooO0OO.HISPj7KHQ7, true);
            for (int i2 = 1; i2 <= 6; i2++) {
                int digit2 = Character.digit(str.charAt(i2), 10);
                if (((i >> (6 - i2)) & 1) == 1) {
                    digit2 += 10;
                }
                OooO0OO += C6887OooO0oo.OooO0OO(zArr, OooO0OO, OooO0OO.BsUTWEAMAI[digit2], false);
            }
            C6887OooO0oo.OooO0OO(zArr, OooO0OO, OooO0OO.eyd3OXAZgV, false);
            return zArr;
        }
        throw new IllegalArgumentException("Number system must be 0 or 1");
    }

    public final C6228Wja3o2vx62 cWbN6pumKk(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        if (barcodeFormat == BarcodeFormat.UPC_E) {
            return super.cWbN6pumKk(str, barcodeFormat, enumMap);
        }
        throw new IllegalArgumentException("Can only encode UPC_E, but got ".concat(String.valueOf(barcodeFormat)));
    }
}
