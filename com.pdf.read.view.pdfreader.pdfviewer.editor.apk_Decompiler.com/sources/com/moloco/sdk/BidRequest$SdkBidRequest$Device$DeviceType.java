package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Device$DeviceType implements C6132Oooo {
    MOBILE(1),
    PERSONAL_COMPUTER(2),
    CONNECTED_TV(3),
    HIGHEND_PHONE(4),
    TABLET(5),
    CONNECTED_DEVICE(6),
    SET_TOP_BOX(7),
    OOH_DEVICE(8);
    
    public static final int CONNECTED_DEVICE_VALUE = 6;
    public static final int CONNECTED_TV_VALUE = 3;
    public static final int HIGHEND_PHONE_VALUE = 4;
    public static final int MOBILE_VALUE = 1;
    public static final int OOH_DEVICE_VALUE = 8;
    public static final int PERSONAL_COMPUTER_VALUE = 2;
    public static final int SET_TOP_BOX_VALUE = 7;
    public static final int TABLET_VALUE = 5;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(1);
    }

    private BidRequest$SdkBidRequest$Device$DeviceType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Device$DeviceType forNumber(int i) {
        switch (i) {
            case 1:
                return MOBILE;
            case 2:
                return PERSONAL_COMPUTER;
            case 3:
                return CONNECTED_TV;
            case 4:
                return HIGHEND_PHONE;
            case 5:
                return TABLET;
            case 6:
                return CONNECTED_DEVICE;
            case 7:
                return SET_TOP_BOX;
            case 8:
                return OOH_DEVICE;
            default:
                return null;
        }
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.eyd3OXAZgV;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Device$DeviceType valueOf(int i) {
        return forNumber(i);
    }
}
