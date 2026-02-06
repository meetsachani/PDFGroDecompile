package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.OooOoo0  reason: case insensitive filesystem */
public final class C4963OooOoo0 extends C5705OooOooO implements o000OOo {
    public static final int CCPA_FIELD_NUMBER = 1;
    public static final int COPPA_FIELD_NUMBER = 3;
    /* access modifiers changed from: private */
    public static final C4963OooOoo0 DEFAULT_INSTANCE;
    public static final int GDPR_FIELD_NUMBER = 2;
    private static volatile o00000O PARSER = null;
    public static final int TCF_CONSENT_STRING_FIELD_NUMBER = 5;
    public static final int US_PRIVACY_FIELD_NUMBER = 4;
    private int bitField0_;
    private boolean ccpa_;
    private boolean coppa_;
    private boolean gdpr_;
    private String tcfConsentString_ = "";
    private String usPrivacy_ = "";

    static {
        C4963OooOoo0 oooOoo0 = new C4963OooOoo0();
        DEFAULT_INSTANCE = oooOoo0;
        C5705OooOooO.registerDefaultInstance(C4963OooOoo0.class, oooOoo0);
    }

    public static void BsUTWEAMAI(C4963OooOoo0 oooOoo0, String str) {
        oooOoo0.getClass();
        str.getClass();
        oooOoo0.bitField0_ |= 8;
        oooOoo0.usPrivacy_ = str;
    }

    public static void DxDJysLV5r(C4963OooOoo0 oooOoo0, String str) {
        oooOoo0.getClass();
        oooOoo0.bitField0_ |= 16;
        oooOoo0.tcfConsentString_ = str;
    }

    public static void HISPj7KHQ7(C4963OooOoo0 oooOoo0, boolean z) {
        oooOoo0.bitField0_ |= 1;
        oooOoo0.ccpa_ = z;
    }

    public static void Wja3o2vx62(C4963OooOoo0 oooOoo0, boolean z) {
        oooOoo0.bitField0_ |= 4;
        oooOoo0.coppa_ = z;
    }

    public static C4961OooOoOO cWbN6pumKk() {
        return (C4961OooOoOO) DEFAULT_INSTANCE.createBuilder();
    }

    public static void eyd3OXAZgV(C4963OooOoo0 oooOoo0, boolean z) {
        oooOoo0.bitField0_ |= 2;
        oooOoo0.gdpr_ = z;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (eyd3OXAZgV.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C4963OooOoo0();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ለ\u0003\u0005ለ\u0004", new Object[]{"bitField0_", "ccpa_", "gdpr_", "coppa_", "usPrivacy_", "tcfConsentString_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4963OooOoo0.class) {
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
