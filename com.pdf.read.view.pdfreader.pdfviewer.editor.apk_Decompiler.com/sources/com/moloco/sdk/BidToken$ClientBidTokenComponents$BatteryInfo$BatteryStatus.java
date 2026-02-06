package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus implements C6132Oooo {
    UNKNOWN(0),
    CHARGING(1),
    DISCHARGING(2),
    NOT_CHARGING(3),
    FULL(4),
    UNRECOGNIZED(-1);
    
    public static final int CHARGING_VALUE = 1;
    public static final int DISCHARGING_VALUE = 2;
    public static final int FULL_VALUE = 4;
    public static final int NOT_CHARGING_VALUE = 3;
    public static final int UNKNOWN_VALUE = 0;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C4949OooO0oO(1);
    }

    private BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus(int i) {
        this.value = i;
    }

    public static BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus forNumber(int i) {
        if (i == 0) {
            return UNKNOWN;
        }
        if (i == 1) {
            return CHARGING;
        }
        if (i == 2) {
            return DISCHARGING;
        }
        if (i == 3) {
            return NOT_CHARGING;
        }
        if (i != 4) {
            return null;
        }
        return FULL;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C4950OooO0oo.eyd3OXAZgV;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static BidToken$ClientBidTokenComponents$BatteryInfo$BatteryStatus valueOf(int i) {
        return forNumber(i);
    }
}
