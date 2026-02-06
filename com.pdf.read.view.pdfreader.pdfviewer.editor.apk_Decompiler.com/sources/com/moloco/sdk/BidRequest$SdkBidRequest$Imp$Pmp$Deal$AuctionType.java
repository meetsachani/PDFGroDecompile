package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Pmp$Deal$AuctionType implements C6132Oooo {
    FIRST_PRICE(1),
    SECOND_PRICE(2),
    FIXED_PRICE(3);
    
    public static final int FIRST_PRICE_VALUE = 1;
    public static final int FIXED_PRICE_VALUE = 3;
    public static final int SECOND_PRICE_VALUE = 2;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(21);
    }

    private BidRequest$SdkBidRequest$Imp$Pmp$Deal$AuctionType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Pmp$Deal$AuctionType forNumber(int i) {
        if (i == 1) {
            return FIRST_PRICE;
        }
        if (i == 2) {
            return SECOND_PRICE;
        }
        if (i != 3) {
            return null;
        }
        return FIXED_PRICE;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooOOO;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Pmp$Deal$AuctionType valueOf(int i) {
        return forNumber(i);
    }
}
