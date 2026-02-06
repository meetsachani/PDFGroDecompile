package oOOO0O0O.oOo000oo;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.util.Locale;
import java.util.logging.Logger;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okio.ByteString;

public final class OooO00o implements C9749OooO0o0 {
    /* access modifiers changed from: private */
    public static final ByteString CONNECTION_PREFACE = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    /* access modifiers changed from: private */
    public static final Logger logger = Logger.getLogger(C9754cWbN6pumKk.class.getName());

    public static void BsUTWEAMAI(String str, Object... objArr) {
        throw new IOException(String.format(Locale.US, str, objArr));
    }

    public static int DxDJysLV5r(int i, byte b2, short s) {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        BsUTWEAMAI("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }

    public static int eyd3OXAZgV(C8770OooO0O0 oooO0O0) {
        return (oooO0O0.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((oooO0O0.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((oooO0O0.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }
}
