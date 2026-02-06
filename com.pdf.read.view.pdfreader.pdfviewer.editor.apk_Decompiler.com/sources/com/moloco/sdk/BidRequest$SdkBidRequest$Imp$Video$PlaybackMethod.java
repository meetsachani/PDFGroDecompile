package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Video$PlaybackMethod implements C6132Oooo {
    AUTO_PLAY_SOUND_ON(1),
    AUTO_PLAY_SOUND_OFF(2),
    CLICK_TO_PLAY(3),
    MOUSE_OVER(4),
    ENTER_SOUND_ON(5),
    ENTER_SOUND_OFF(6),
    CONTINUOUS(7);
    
    public static final int AUTO_PLAY_SOUND_OFF_VALUE = 2;
    public static final int AUTO_PLAY_SOUND_ON_VALUE = 1;
    public static final int CLICK_TO_PLAY_VALUE = 3;
    public static final int CONTINUOUS_VALUE = 7;
    public static final int ENTER_SOUND_OFF_VALUE = 6;
    public static final int ENTER_SOUND_ON_VALUE = 5;
    public static final int MOUSE_OVER_VALUE = 4;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(27);
    }

    private BidRequest$SdkBidRequest$Imp$Video$PlaybackMethod(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Video$PlaybackMethod forNumber(int i) {
        switch (i) {
            case 1:
                return AUTO_PLAY_SOUND_ON;
            case 2:
                return AUTO_PLAY_SOUND_OFF;
            case 3:
                return CLICK_TO_PLAY;
            case 4:
                return MOUSE_OVER;
            case 5:
                return ENTER_SOUND_ON;
            case 6:
                return ENTER_SOUND_OFF;
            case 7:
                return CONTINUOUS;
            default:
                return null;
        }
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooOo00;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Video$PlaybackMethod valueOf(int i) {
        return forNumber(i);
    }
}
