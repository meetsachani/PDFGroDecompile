package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Audio$VolumeNormalizationMode implements C6132Oooo {
    NONE(0),
    AVERAGE_VOLUME(1),
    PEAK_VOLUME(2),
    LOUDNESS(3),
    CUSTOM_VOLUME(4);
    
    public static final int AVERAGE_VOLUME_VALUE = 1;
    public static final int CUSTOM_VOLUME_VALUE = 4;
    public static final int LOUDNESS_VALUE = 3;
    public static final int NONE_VALUE = 0;
    public static final int PEAK_VOLUME_VALUE = 2;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(8);
    }

    private BidRequest$SdkBidRequest$Imp$Audio$VolumeNormalizationMode(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Audio$VolumeNormalizationMode forNumber(int i) {
        if (i == 0) {
            return NONE;
        }
        if (i == 1) {
            return AVERAGE_VOLUME;
        }
        if (i == 2) {
            return PEAK_VOLUME;
        }
        if (i == 3) {
            return LOUDNESS;
        }
        if (i != 4) {
            return null;
        }
        return CUSTOM_VOLUME;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooO00o;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Audio$VolumeNormalizationMode valueOf(int i) {
        return forNumber(i);
    }
}
