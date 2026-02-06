package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

/* renamed from: com.moloco.sdk.OooOoO  reason: case insensitive filesystem */
public final class C4959OooOoO extends C5705OooOooO implements o000OOo {
    /* access modifiers changed from: private */
    public static final C4959OooOoO DEFAULT_INSTANCE;
    public static final int MCC_FIELD_NUMBER = 3;
    public static final int MNC_FIELD_NUMBER = 4;
    private static volatile o00000O PARSER = null;
    public static final int RESTRICTED_FIELD_NUMBER = 2;
    public static final int TYPE_FIELD_NUMBER = 1;
    private int bitField0_;
    private int mcc_;
    private int mnc_;
    private boolean restricted_;
    private int type_;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.moloco.sdk.OooOoO, com.google.protobuf.OooOooO] */
    static {
        ? oooOooO = new C5705OooOooO();
        DEFAULT_INSTANCE = oooOooO;
        C5705OooOooO.registerDefaultInstance(C4959OooOoO.class, oooOooO);
    }

    public static void DxDJysLV5r(C4959OooOoO oooOoO, BidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType) {
        oooOoO.getClass();
        oooOoO.type_ = bidToken$ClientBidTokenComponents$NetworkInfo$ConnectionType.getNumber();
        oooOoO.bitField0_ |= 1;
    }

    public static void HISPj7KHQ7(C4959OooOoO oooOoO, int i) {
        oooOoO.bitField0_ |= 4;
        oooOoO.mcc_ = i;
    }

    public static C4960OooOoO0 R7N8DF4OVS() {
        return (C4960OooOoO0) DEFAULT_INSTANCE.createBuilder();
    }

    public static void Wja3o2vx62(C4959OooOoO oooOoO, int i) {
        oooOoO.bitField0_ |= 8;
        oooOoO.mnc_ = i;
    }

    public static void eyd3OXAZgV(C4959OooOoO oooOoO, boolean z) {
        oooOoO.bitField0_ |= 2;
        oooOoO.restricted_ = z;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (eyd3OXAZgV.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5705OooOooO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဋ\u0002\u0004ဋ\u0003", new Object[]{"bitField0_", "type_", "restricted_", "mcc_", "mnc_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (C4959OooOoO.class) {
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
