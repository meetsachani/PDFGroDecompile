package oOOO0O0O.oOO0oo00;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.oOO0oo00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9181Wja3o2vx62 implements C9171OooOOOO {
    private static final Map<String, C9181Wja3o2vx62> oidLookupTable;
    private final int oid;
    private final String stringRepresentation;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Wja3o2vx62("SHA-256", 32, 16, 67, 10), new C9181Wja3o2vx62(1, "XMSS_SHA2_10_256"));
        hashMap.put(Wja3o2vx62("SHA-256", 32, 16, 67, 16), new C9181Wja3o2vx62(2, "XMSS_SHA2_16_256"));
        hashMap.put(Wja3o2vx62("SHA-256", 32, 16, 67, 20), new C9181Wja3o2vx62(3, "XMSS_SHA2_20_256"));
        hashMap.put(Wja3o2vx62("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 10), new C9181Wja3o2vx62(4, "XMSS_SHA2_10_512"));
        hashMap.put(Wja3o2vx62("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 16), new C9181Wja3o2vx62(5, "XMSS_SHA2_16_512"));
        hashMap.put(Wja3o2vx62("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 20), new C9181Wja3o2vx62(6, "XMSS_SHA2_20_512"));
        hashMap.put(Wja3o2vx62("SHAKE128", 32, 16, 67, 10), new C9181Wja3o2vx62(7, "XMSS_SHAKE_10_256"));
        hashMap.put(Wja3o2vx62("SHAKE128", 32, 16, 67, 16), new C9181Wja3o2vx62(8, "XMSS_SHAKE_16_256"));
        hashMap.put(Wja3o2vx62("SHAKE128", 32, 16, 67, 20), new C9181Wja3o2vx62(9, "XMSS_SHAKE_20_256"));
        hashMap.put(Wja3o2vx62("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 10), new C9181Wja3o2vx62(10, "XMSS_SHAKE_10_512"));
        hashMap.put(Wja3o2vx62("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 16), new C9181Wja3o2vx62(11, "XMSS_SHAKE_16_512"));
        hashMap.put(Wja3o2vx62("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 20), new C9181Wja3o2vx62(12, "XMSS_SHAKE_20_512"));
        oidLookupTable = Collections.unmodifiableMap(hashMap);
    }

    public C9181Wja3o2vx62(int i, String str) {
        this.oid = i;
        this.stringRepresentation = str;
    }

    public static String Wja3o2vx62(String str, int i, int i2, int i3, int i4) {
        return str + "-" + i + "-" + i2 + "-" + i3 + "-" + i4;
    }

    public static C9181Wja3o2vx62 eyd3OXAZgV(String str, int i, int i2, int i3, int i4) {
        return oidLookupTable.get(Wja3o2vx62(str, i, i2, i3, i4));
    }

    public final int HISPj7KHQ7() {
        return this.oid;
    }

    public final String toString() {
        return this.stringRepresentation;
    }
}
