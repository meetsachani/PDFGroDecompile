package oOOO0O0O.oOO0oo00;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO0oo00.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9156HISPj7KHQ7 implements C9171OooOOOO {
    private static final Map<String, C9156HISPj7KHQ7> oidLookupTable;
    private final int oid;
    private final String stringRepresentation;

    static {
        HashMap hashMap = new HashMap();
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_20/2_256", 1, Wja3o2vx62("SHA-256", 32, 16, 67, 20, 2), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_20/4_256", 2, Wja3o2vx62("SHA-256", 32, 16, 67, 20, 4), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_40/2_256", 3, Wja3o2vx62("SHA-256", 32, 16, 67, 40, 2), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_40/4_256", 4, Wja3o2vx62("SHA-256", 32, 16, 67, 40, 4), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_40/8_256", 5, Wja3o2vx62("SHA-256", 32, 16, 67, 40, 8), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_60/3_256", 6, Wja3o2vx62("SHA-256", 32, 16, 67, 60, 3), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_60/6_256", 7, Wja3o2vx62("SHA-256", 32, 16, 67, 60, 6), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_60/12_256", 8, Wja3o2vx62("SHA-256", 32, 16, 67, 60, 12), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_20/2_512", 9, Wja3o2vx62("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 20, 2), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_20/4_512", 10, Wja3o2vx62("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 20, 4), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_40/2_512", 11, Wja3o2vx62("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 40, 2), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_40/4_512", 12, Wja3o2vx62("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 40, 4), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_40/8_512", 13, Wja3o2vx62("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 40, 8), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_60/3_512", 14, Wja3o2vx62("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 60, 3), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_60/6_512", 15, Wja3o2vx62("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 60, 6), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHA2_60/12_512", 16, Wja3o2vx62("SHA-512", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 60, 12), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_20/2_256", 17, Wja3o2vx62("SHAKE128", 32, 16, 67, 20, 2), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_20/4_256", 18, Wja3o2vx62("SHAKE128", 32, 16, 67, 20, 4), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_40/2_256", 19, Wja3o2vx62("SHAKE128", 32, 16, 67, 40, 2), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_40/4_256", 20, Wja3o2vx62("SHAKE128", 32, 16, 67, 40, 4), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_40/8_256", 21, Wja3o2vx62("SHAKE128", 32, 16, 67, 40, 8), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_60/3_256", 22, Wja3o2vx62("SHAKE128", 32, 16, 67, 60, 3), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_60/6_256", 23, Wja3o2vx62("SHAKE128", 32, 16, 67, 60, 6), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_60/12_256", 24, Wja3o2vx62("SHAKE128", 32, 16, 67, 60, 12), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_20/2_512", 25, Wja3o2vx62("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 20, 2), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_20/4_512", 26, Wja3o2vx62("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 20, 4), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_40/2_512", 27, Wja3o2vx62("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 40, 2), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_40/4_512", 28, Wja3o2vx62("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 40, 4), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_40/8_512", 29, Wja3o2vx62("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 40, 8), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_60/3_512", 30, Wja3o2vx62("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 60, 3), hashMap);
        C8900eyd3OXAZgV.OooO0OO("XMSSMT_SHAKE_60/6_512", 31, Wja3o2vx62("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 60, 6), hashMap);
        hashMap.put(Wja3o2vx62("SHAKE256", 64, 16, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 60, 12), new C9156HISPj7KHQ7(32, "XMSSMT_SHAKE_60/12_512"));
        oidLookupTable = Collections.unmodifiableMap(hashMap);
    }

    public C9156HISPj7KHQ7(int i, String str) {
        this.oid = i;
        this.stringRepresentation = str;
    }

    public static String Wja3o2vx62(String str, int i, int i2, int i3, int i4, int i5) {
        if (str != null) {
            return str + "-" + i + "-" + i2 + "-" + i3 + "-" + i4 + "-" + i5;
        }
        throw new NullPointerException("algorithmName == null");
    }

    public static C9156HISPj7KHQ7 eyd3OXAZgV(String str, int i, int i2, int i3, int i4, int i5) {
        if (str != null) {
            return oidLookupTable.get(Wja3o2vx62(str, i, i2, i3, i4, i5));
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
