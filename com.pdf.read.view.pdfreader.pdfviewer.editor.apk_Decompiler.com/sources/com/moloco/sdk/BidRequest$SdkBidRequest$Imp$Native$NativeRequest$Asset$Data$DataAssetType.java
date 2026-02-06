package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Data$DataAssetType implements C6132Oooo {
    SPONSORED(1),
    DESC(2),
    RATING(3),
    LIKES(4),
    DOWNLOADS(5),
    PRICE(6),
    SALEPRICE(7),
    PHONE(8),
    ADDRESS(9),
    DESC2(10),
    DISPLAYURL(11),
    CTATEXT(12),
    EXCHANGE_SPECIFIC(500);
    
    public static final int ADDRESS_VALUE = 9;
    public static final int CTATEXT_VALUE = 12;
    public static final int DESC2_VALUE = 10;
    public static final int DESC_VALUE = 2;
    public static final int DISPLAYURL_VALUE = 11;
    public static final int DOWNLOADS_VALUE = 5;
    public static final int EXCHANGE_SPECIFIC_VALUE = 500;
    public static final int LIKES_VALUE = 4;
    public static final int PHONE_VALUE = 8;
    public static final int PRICE_VALUE = 6;
    public static final int RATING_VALUE = 3;
    public static final int SALEPRICE_VALUE = 7;
    public static final int SPONSORED_VALUE = 1;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(14);
    }

    private BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Data$DataAssetType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Data$DataAssetType forNumber(int i) {
        if (i == 500) {
            return EXCHANGE_SPECIFIC;
        }
        switch (i) {
            case 1:
                return SPONSORED;
            case 2:
                return DESC;
            case 3:
                return RATING;
            case 4:
                return LIKES;
            case 5:
                return DOWNLOADS;
            case 6:
                return PRICE;
            case 7:
                return SALEPRICE;
            case 8:
                return PHONE;
            case 9:
                return ADDRESS;
            case 10:
                return DESC2;
            case 11:
                return DISPLAYURL;
            case 12:
                return CTATEXT;
            default:
                return null;
        }
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooO0oO;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Native$NativeRequest$Asset$Data$DataAssetType valueOf(int i) {
        return forNumber(i);
    }
}
