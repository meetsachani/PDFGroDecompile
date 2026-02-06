package org.bouncycastle.pqc.crypto.lms;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.util.Map;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oOO000o0.Wja3o2vx62;

public final class HISPj7KHQ7 {
    public static final HISPj7KHQ7 DxDJysLV5r;
    public static final HISPj7KHQ7 HISPj7KHQ7;
    public static final HISPj7KHQ7 Wja3o2vx62;
    public static final HISPj7KHQ7 eyd3OXAZgV;
    private static final Map<Object, HISPj7KHQ7> suppliers = new LMOtsParameters$1();
    private final C8812OooO digestOID;
    private final int ls;
    private final int n = 32;
    private final int p;
    private final int sigLen;
    /* access modifiers changed from: private */
    public final int type;
    private final int w;

    static {
        C8812OooO oooO = Wja3o2vx62.HISPj7KHQ7;
        HISPj7KHQ7 = new HISPj7KHQ7(1, 1, 265, 7, 8516, oooO);
        Wja3o2vx62 = new HISPj7KHQ7(2, 2, Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 6, 4292, oooO);
        eyd3OXAZgV = new HISPj7KHQ7(3, 4, 67, 4, 2180, oooO);
        DxDJysLV5r = new HISPj7KHQ7(4, 8, 34, 0, 1124, oooO);
    }

    public HISPj7KHQ7(int i, int i2, int i3, int i4, int i5, C8812OooO oooO) {
        this.type = i;
        this.w = i2;
        this.p = i3;
        this.ls = i4;
        this.sigLen = i5;
        this.digestOID = oooO;
    }

    public static HISPj7KHQ7 R7N8DF4OVS(int i) {
        return suppliers.get(Integer.valueOf(i));
    }

    public final int BsUTWEAMAI() {
        return this.p;
    }

    public final int DxDJysLV5r() {
        return this.n;
    }

    public final int SJowARcXwM() {
        return this.w;
    }

    public final C8812OooO Wja3o2vx62() {
        return this.digestOID;
    }

    public final int cWbN6pumKk() {
        return this.type;
    }

    public final int eyd3OXAZgV() {
        return this.ls;
    }
}
