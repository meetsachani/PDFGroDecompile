package oOOO0O0O.o000oOoo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

/* renamed from: oOOO0O0O.o000oOoo.OooOooo  reason: case insensitive filesystem */
public abstract class C1703OooOooo {
    private static final int DEFAULT_BUFFER_SIZE = 4096;
    public static final Charset HISPj7KHQ7 = Charset.forName(C.UTF8_NAME);
    public static final byte[] Wja3o2vx62;
    public static final ByteBuffer eyd3OXAZgV;

    static {
        Charset.forName(C.ASCII_NAME);
        Charset.forName("ISO-8859-1");
        byte[] bArr = new byte[0];
        Wja3o2vx62 = bArr;
        eyd3OXAZgV = ByteBuffer.wrap(bArr);
        C1681OooO0oo.R7N8DF4OVS(bArr, 0, 0, false);
    }

    public static void HISPj7KHQ7(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static int Wja3o2vx62(long j) {
        return (int) (j ^ (j >>> 32));
    }
}
