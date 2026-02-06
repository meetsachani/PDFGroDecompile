package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.OooOo0  reason: case insensitive filesystem */
public final class C4956OooOo0 extends C5705OooOooO implements o000OOo {
    public static final int BANNER_FIELD_NUMBER = 4;
    /* access modifiers changed from: private */
    public static final C4956OooOo0 DEFAULT_INSTANCE;
    public static final int INTERSTITIAL_FIELD_NUMBER = 1;
    public static final int MREC_FIELD_NUMBER = 3;
    public static final int NATIVE_FIELD_NUMBER = 5;
    private static volatile o00000O PARSER = null;
    public static final int REWARDED_FIELD_NUMBER = 2;
    private int banner_;
    private int interstitial_;
    private int mrec_;
    private int native_;
    private int rewarded_;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.moloco.sdk.OooOo0, com.google.protobuf.OooOooO] */
    static {
        ? oooOooO = new C5705OooOooO();
        DEFAULT_INSTANCE = oooOooO;
        C5705OooOooO.registerDefaultInstance(C4956OooOo0.class, oooOooO);
    }

    public static void BsUTWEAMAI(C4956OooOo0 oooOo0, int i) {
        oooOo0.rewarded_ = i;
    }

    public static void DxDJysLV5r(C4956OooOo0 oooOo0, int i) {
        oooOo0.native_ = i;
    }

    public static void HISPj7KHQ7(C4956OooOo0 oooOo0, int i) {
        oooOo0.banner_ = i;
    }

    public static void Wja3o2vx62(C4956OooOo0 oooOo0, int i) {
        oooOo0.interstitial_ = i;
    }

    public static OooOo00 cWbN6pumKk() {
        return (OooOo00) DEFAULT_INSTANCE.createBuilder();
    }

    public static void eyd3OXAZgV(C4956OooOo0 oooOo0, int i) {
        oooOo0.mrec_ = i;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (eyd3OXAZgV.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5705OooOooO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0000\u0001\u0005\u0005\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004\u0004\u0004\u0005\u0004", new Object[]{"interstitial_", "rewarded_", "mrec_", "banner_", "native_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4956OooOo0.class) {
                        try {
                            o00000o = PARSER;
                            if (o00000o == null) {
                                o00000o = new C6136Oooo0OO(DEFAULT_INSTANCE);
                                PARSER = o00000o;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                return o00000o;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
