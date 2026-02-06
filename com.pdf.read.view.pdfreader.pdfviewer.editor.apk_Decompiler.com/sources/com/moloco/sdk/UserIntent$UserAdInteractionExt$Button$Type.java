package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum UserIntent$UserAdInteractionExt$Button$Type implements C6132Oooo {
    NONE(0),
    CLOSE(1),
    SKIP(2),
    MUTE(3),
    UNMUTE(4),
    CTA(5),
    REPLAY(6),
    DEC_SKIP(7),
    AD_BADGE(8),
    UNRECOGNIZED(-1);
    
    public static final int AD_BADGE_VALUE = 8;
    public static final int CLOSE_VALUE = 1;
    public static final int CTA_VALUE = 5;
    public static final int DEC_SKIP_VALUE = 7;
    public static final int MUTE_VALUE = 3;
    public static final int NONE_VALUE = 0;
    public static final int REPLAY_VALUE = 6;
    public static final int SKIP_VALUE = 2;
    public static final int UNMUTE_VALUE = 4;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new C4949OooO0oO(10);
    }

    private UserIntent$UserAdInteractionExt$Button$Type(int i) {
        this.value = i;
    }

    public static UserIntent$UserAdInteractionExt$Button$Type forNumber(int i) {
        switch (i) {
            case 0:
                return NONE;
            case 1:
                return CLOSE;
            case 2:
                return SKIP;
            case 3:
                return MUTE;
            case 4:
                return UNMUTE;
            case 5:
                return CTA;
            case 6:
                return REPLAY;
            case 7:
                return DEC_SKIP;
            case 8:
                return AD_BADGE;
            default:
                return null;
        }
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return C4950OooO0oo.OooO0O0;
    }

    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static UserIntent$UserAdInteractionExt$Button$Type valueOf(int i) {
        return forNumber(i);
    }
}
