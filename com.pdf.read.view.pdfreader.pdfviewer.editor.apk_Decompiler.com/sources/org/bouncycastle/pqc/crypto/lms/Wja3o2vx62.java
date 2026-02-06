package org.bouncycastle.pqc.crypto.lms;

import java.util.Map;
import oOOO0O0O.oO0oooOo.C8812OooO;

public final class Wja3o2vx62 {
    public static final Wja3o2vx62 BsUTWEAMAI;
    public static final Wja3o2vx62 DxDJysLV5r;
    public static final Wja3o2vx62 HISPj7KHQ7;
    public static final Wja3o2vx62 Wja3o2vx62;
    public static final Wja3o2vx62 eyd3OXAZgV;
    private static Map<Object, Wja3o2vx62> paramBuilders = new LMSigParameters$1();
    private final C8812OooO digestOid;
    private final int h;
    private final int m = 32;
    /* access modifiers changed from: private */
    public final int type;

    static {
        C8812OooO oooO = oOOO0O0O.oOO000o0.Wja3o2vx62.HISPj7KHQ7;
        HISPj7KHQ7 = new Wja3o2vx62(5, 5, oooO);
        Wja3o2vx62 = new Wja3o2vx62(6, 10, oooO);
        eyd3OXAZgV = new Wja3o2vx62(7, 15, oooO);
        DxDJysLV5r = new Wja3o2vx62(8, 20, oooO);
        BsUTWEAMAI = new Wja3o2vx62(9, 25, oooO);
    }

    public Wja3o2vx62(int i, int i2, C8812OooO oooO) {
        this.type = i;
        this.h = i2;
        this.digestOid = oooO;
    }

    public static Wja3o2vx62 BsUTWEAMAI(int i) {
        return paramBuilders.get(Integer.valueOf(i));
    }

    public final int DxDJysLV5r() {
        return this.m;
    }

    public final int R7N8DF4OVS() {
        return this.type;
    }

    public final C8812OooO Wja3o2vx62() {
        return this.digestOid;
    }

    public final int eyd3OXAZgV() {
        return this.h;
    }
}
