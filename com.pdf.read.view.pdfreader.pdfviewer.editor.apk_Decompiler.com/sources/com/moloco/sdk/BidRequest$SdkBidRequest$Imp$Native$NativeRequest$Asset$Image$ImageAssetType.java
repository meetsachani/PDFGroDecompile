package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Image$ImageAssetType implements C6132Oooo {
    ICON(1),
    LOGO(2),
    MAIN(3);
    
    public static final int ICON_VALUE = 1;
    @Deprecated
    public static final int LOGO_VALUE = 2;
    public static final int MAIN_VALUE = 3;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(15);
    }

    private BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Image$ImageAssetType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Image$ImageAssetType forNumber(int i) {
        if (i == 1) {
            return ICON;
        }
        if (i == 2) {
            return LOGO;
        }
        if (i != 3) {
            return null;
        }
        return MAIN;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooO0oo;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Image$ImageAssetType valueOf(int i) {
        return forNumber(i);
    }
}
