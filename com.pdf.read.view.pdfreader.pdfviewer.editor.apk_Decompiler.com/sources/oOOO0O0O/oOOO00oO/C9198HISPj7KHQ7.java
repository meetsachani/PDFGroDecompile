package oOOO0O0O.oOOO00oo;

import java.io.ByteArrayOutputStream;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oOO0oOoO.C9147Wja3o2vx62;
import org.bouncycastle.util.encoders.EncoderException;

/* renamed from: oOOO0O0O.oOOO00oo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C9198HISPj7KHQ7 {
    private static final C9199Wja3o2vx62 encoder = new C9147Wja3o2vx62();

    public static byte[] HISPj7KHQ7(byte[] bArr) {
        int length = bArr.length;
        C9199Wja3o2vx62 wja3o2vx62 = encoder;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(wja3o2vx62.Wja3o2vx62(length));
        try {
            wja3o2vx62.HISPj7KHQ7(bArr, 0, length, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            throw new EncoderException(C3038OoooO.OooO0Oo(e, new StringBuilder("exception encoding base64 string: ")), e);
        }
    }
}
