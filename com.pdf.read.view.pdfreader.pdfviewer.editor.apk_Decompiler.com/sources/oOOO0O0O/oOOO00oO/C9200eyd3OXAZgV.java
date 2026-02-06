package oOOO0O0O.oOOO00oo;

import java.io.ByteArrayOutputStream;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oOOO00oO.OooO00o;
import org.bouncycastle.util.encoders.DecoderException;
import org.bouncycastle.util.encoders.EncoderException;

/* renamed from: oOOO0O0O.oOOO00oo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C9200eyd3OXAZgV {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final C9197DxDJysLV5r encoder = new C9197DxDJysLV5r();

    public static String BsUTWEAMAI(int i, int i2, byte[] bArr) {
        return OooO00o.HISPj7KHQ7(DxDJysLV5r(i, i2, bArr));
    }

    public static byte[] DxDJysLV5r(int i, int i2, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            encoder.HISPj7KHQ7(bArr, i, i2, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            throw new EncoderException(C3038OoooO.OooO0Oo(e, new StringBuilder("exception encoding Hex string: ")), e);
        }
    }

    public static byte[] HISPj7KHQ7(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            encoder.eyd3OXAZgV(str, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            throw new DecoderException(C3038OoooO.OooO0Oo(e, new StringBuilder("exception decoding Hex string: ")), e);
        }
    }

    public static byte[] Wja3o2vx62(int i, String str) {
        try {
            return encoder.DxDJysLV5r(1, i, str);
        } catch (Exception e) {
            throw new DecoderException(C3038OoooO.OooO0Oo(e, new StringBuilder("exception decoding Hex string: ")), e);
        }
    }

    public static byte[] eyd3OXAZgV(String str) {
        try {
            return encoder.DxDJysLV5r(0, str.length(), str);
        } catch (Exception e) {
            throw new DecoderException(C3038OoooO.OooO0Oo(e, new StringBuilder("exception decoding Hex string: ")), e);
        }
    }
}
