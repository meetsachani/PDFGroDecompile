package oOOO0O0O.oOO0oo00;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: oOOO0O0O.oOO0oo00.OooO0OO  reason: case insensitive filesystem */
public final class C9160OooO0OO implements C9171OooOOOO {
    private static final Map<String, C9160OooO0OO> oidLookupTable;
    private final int oid;
    private final String stringRepresentation;

    static {
        HashMap hashMap = new HashMap();
        hashMap.put(Wja3o2vx62(32, 67, "SHA-256"), new C9160OooO0OO(16777217, "WOTSP_SHA2-256_W16"));
        hashMap.put(Wja3o2vx62(64, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, "SHA-512"), new C9160OooO0OO(33554434, "WOTSP_SHA2-512_W16"));
        hashMap.put(Wja3o2vx62(32, 67, "SHAKE128"), new C9160OooO0OO(50331651, "WOTSP_SHAKE128_W16"));
        hashMap.put(Wja3o2vx62(64, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, "SHAKE256"), new C9160OooO0OO(67108868, "WOTSP_SHAKE256_W16"));
        oidLookupTable = Collections.unmodifiableMap(hashMap);
    }

    public C9160OooO0OO(int i, String str) {
        this.oid = i;
        this.stringRepresentation = str;
    }

    public static String Wja3o2vx62(int i, int i2, String str) {
        if (str != null) {
            return str + "-" + i + "-16-" + i2;
        }
        throw new NullPointerException("algorithmName == null");
    }

    public static C9160OooO0OO eyd3OXAZgV(int i, int i2, String str) {
        if (str != null) {
            return oidLookupTable.get(Wja3o2vx62(i, i2, str));
        }
        throw new NullPointerException("algorithmName == null");
    }

    public final int HISPj7KHQ7() {
        return this.oid;
    }

    public final String toString() {
        return this.stringRepresentation;
    }
}
