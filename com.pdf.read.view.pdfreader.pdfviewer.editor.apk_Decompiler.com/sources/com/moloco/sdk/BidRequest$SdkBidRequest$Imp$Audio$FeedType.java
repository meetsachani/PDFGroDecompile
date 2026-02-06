package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$Audio$FeedType implements C6132Oooo {
    MUSIC_SERVICE(1),
    BROADCAST(2),
    PODCAST(3);
    
    public static final int BROADCAST_VALUE = 2;
    public static final int MUSIC_SERVICE_VALUE = 1;
    public static final int PODCAST_VALUE = 3;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(7);
    }

    private BidRequest$SdkBidRequest$Imp$Audio$FeedType(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$Audio$FeedType forNumber(int i) {
        if (i == 1) {
            return MUSIC_SERVICE;
        }
        if (i == 2) {
            return BROADCAST;
        }
        if (i != 3) {
            return null;
        }
        return PODCAST;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OyIbF7L6XB;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$Audio$FeedType valueOf(int i) {
        return forNumber(i);
    }
}
