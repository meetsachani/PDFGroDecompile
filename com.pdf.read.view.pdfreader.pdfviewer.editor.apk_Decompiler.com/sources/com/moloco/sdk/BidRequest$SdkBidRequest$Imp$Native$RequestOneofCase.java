package com.moloco.sdk;

public enum BidRequest$SdkBidRequest$Imp$Native$RequestOneofCase {
    REQUEST(1),
    REQUEST_NATIVE(50),
    REQUESTONEOF_NOT_SET(0);
    
    private final int value;

    private BidRequest$SdkBidRequest$Imp$Native$RequestOneofCase(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Native$RequestOneofCase forNumber(int i) {
        if (i == 0) {
            return REQUESTONEOF_NOT_SET;
        }
        if (i == 1) {
            return REQUEST;
        }
        if (i != 50) {
            return null;
        }
        return REQUEST_NATIVE;
    }

    public int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Native$RequestOneofCase valueOf(int i) {
        return forNumber(i);
    }
}
