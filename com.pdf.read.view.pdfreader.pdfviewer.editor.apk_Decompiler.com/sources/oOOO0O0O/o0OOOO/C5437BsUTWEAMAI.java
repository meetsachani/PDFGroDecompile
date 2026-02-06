package oOOO0O0O.o0Oooo;

import com.google.common.io.BaseEncoding$DecodingException;
import java.io.IOException;
import java.math.RoundingMode;
import oOOO0O0O.o0OoooO.C5464DxDJysLV5r;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Oooo.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C5437BsUTWEAMAI {
    private static final C5437BsUTWEAMAI BASE16 = new C5441Wja3o2vx62(new C5439HISPj7KHQ7("base16()", "0123456789ABCDEF".toCharArray()));
    private static final C5437BsUTWEAMAI BASE32 = new C5438DxDJysLV5r("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
    private static final C5437BsUTWEAMAI BASE32_HEX = new C5438DxDJysLV5r("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
    private static final C5437BsUTWEAMAI BASE64 = new C5443eyd3OXAZgV("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
    private static final C5437BsUTWEAMAI BASE64_URL = new C5443eyd3OXAZgV("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");

    public static C5437BsUTWEAMAI HISPj7KHQ7() {
        return BASE16;
    }

    public static C5437BsUTWEAMAI Wja3o2vx62() {
        return BASE64;
    }

    public final String BsUTWEAMAI(byte[] bArr) {
        int length = bArr.length;
        C5505OooOOO0.OoooOO0(0, length, bArr.length);
        C5439HISPj7KHQ7 hISPj7KHQ7 = ((C5438DxDJysLV5r) this).HISPj7KHQ7;
        StringBuilder sb = new StringBuilder(C5464DxDJysLV5r.Wja3o2vx62(length, hISPj7KHQ7.DxDJysLV5r, RoundingMode.CEILING) * hISPj7KHQ7.eyd3OXAZgV);
        try {
            R7N8DF4OVS(sb, bArr, length);
            return sb.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public abstract int DxDJysLV5r(byte[] bArr, CharSequence charSequence);

    public abstract void R7N8DF4OVS(StringBuilder sb, byte[] bArr, int i);

    public abstract C5437BsUTWEAMAI SJowARcXwM();

    public abstract CharSequence cWbN6pumKk(CharSequence charSequence);

    public final byte[] eyd3OXAZgV(String str) {
        try {
            CharSequence cWbN6pumKk = cWbN6pumKk(str);
            int length = (int) (((((long) ((C5438DxDJysLV5r) this).HISPj7KHQ7.Wja3o2vx62) * ((long) cWbN6pumKk.length())) + 7) / 8);
            byte[] bArr = new byte[length];
            int DxDJysLV5r = DxDJysLV5r(bArr, cWbN6pumKk);
            if (DxDJysLV5r == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[DxDJysLV5r];
            System.arraycopy(bArr, 0, bArr2, 0, DxDJysLV5r);
            return bArr2;
        } catch (BaseEncoding$DecodingException e) {
            throw new IllegalArgumentException(e);
        }
    }
}
