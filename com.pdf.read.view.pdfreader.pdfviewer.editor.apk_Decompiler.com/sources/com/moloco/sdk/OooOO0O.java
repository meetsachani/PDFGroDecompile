package com.moloco.sdk;

import com.google.protobuf.C5705OooOooO;
import com.google.protobuf.GeneratedMessageLite$MethodToInvoke;
import oOOO0O0O.o0o00oo0.C6135Oooo0O0;
import oOOO0O0O.o0o00oo0.C6136Oooo0OO;
import oOOO0O0O.o0o00oo0.o00000O;
import oOOO0O0O.o0o00oo0.o000OOo;

public final class OooOO0O extends C5705OooOooO implements o000OOo {
    public static final int BATTERY_STATUS_FIELD_NUMBER = 2;
    /* access modifiers changed from: private */
    public static final OooOO0O DEFAULT_INSTANCE;
    public static final int LOW_POW_MODE_FIELD_NUMBER = 3;
    public static final int MAX_BATTERY_LEVEL_FIELD_NUMBER = 1;
    private static volatile o00000O PARSER;
    private int batteryStatus_;
    private int bitField0_;
    private boolean lowPowMode_;
    private int maxBatteryLevel_;

    /* JADX WARNING: type inference failed for: r0v0, types: [com.google.protobuf.OooOooO, com.moloco.sdk.OooOO0O] */
    static {
        ? oooOooO = new C5705OooOooO();
        DEFAULT_INSTANCE = oooOooO;
        C5705OooOooO.registerDefaultInstance(OooOO0O.class, oooOooO);
    }

    public static OooOO0 BsUTWEAMAI() {
        return (OooOO0) DEFAULT_INSTANCE.createBuilder();
    }

    public static void HISPj7KHQ7(OooOO0O oooOO0O, BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus bidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus) {
        oooOO0O.getClass();
        oooOO0O.batteryStatus_ = bidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus.getNumber();
        oooOO0O.bitField0_ |= 2;
    }

    public static void Wja3o2vx62(OooOO0O oooOO0O, boolean z) {
        oooOO0O.bitField0_ |= 4;
        oooOO0O.lowPowMode_ = z;
    }

    public static void eyd3OXAZgV(OooOO0O oooOO0O, int i) {
        oooOO0O.bitField0_ |= 1;
        oooOO0O.maxBatteryLevel_ = i;
    }

    public final Object dynamicMethod(GeneratedMessageLite$MethodToInvoke generatedMessageLite$MethodToInvoke, Object obj, Object obj2) {
        switch (eyd3OXAZgV.HISPj7KHQ7[generatedMessageLite$MethodToInvoke.ordinal()]) {
            case 1:
                return new C5705OooOooO();
            case 2:
                return new C6135Oooo0O0(DEFAULT_INSTANCE);
            case 3:
                return C5705OooOooO.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဋ\u0000\u0002ဌ\u0001\u0003ဇ\u0002", new Object[]{"bitField0_", "maxBatteryLevel_", "batteryStatus_", "lowPowMode_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                o00000O o00000o = PARSER;
                if (o00000o == null) {
                    synchronized (OooOO0O.class) {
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
