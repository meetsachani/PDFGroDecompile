package oOOO0O0O.o0o0O0o0;

import com.google.zxing.BarcodeFormat;
import java.util.EnumMap;
import oOOO0O0O.o0o00ooo.C6199BsUTWEAMAI;
import oOOO0O0O.o0o0O00O.C6228Wja3o2vx62;

public final class OooO0O0 implements C6199BsUTWEAMAI {
    private final SJowARcXwM subWriter = new Object();

    public final C6228Wja3o2vx62 cWbN6pumKk(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        if (barcodeFormat == BarcodeFormat.UPC_A) {
            return this.subWriter.cWbN6pumKk("0".concat(String.valueOf(str)), BarcodeFormat.EAN_13, enumMap);
        }
        throw new IllegalArgumentException("Can only encode UPC-A, but got ".concat(String.valueOf(barcodeFormat)));
    }
}
