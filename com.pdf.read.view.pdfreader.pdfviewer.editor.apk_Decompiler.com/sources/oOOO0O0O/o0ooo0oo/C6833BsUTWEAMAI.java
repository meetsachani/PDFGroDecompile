package oOOO0O0O.o0ooo0oo;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;

/* renamed from: oOOO0O0O.o0ooo0oo.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C6833BsUTWEAMAI {
    private static final int STATE_START = 0;
    private static final int STATE_UTF8CHAR = 11;

    public static byte[] HISPj7KHQ7(byte b2) {
        byte b3 = b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (b3 >= 128) {
            if (b3 == 129 || b3 == 141 || b3 == 143 || b3 == 144 || b3 == 157) {
                return new byte[]{32};
            }
            try {
                return new String(new byte[]{b2}, "cp1252").getBytes(C.UTF8_NAME);
            } catch (UnsupportedEncodingException unused) {
            }
        }
        return new byte[]{b2};
    }
}
