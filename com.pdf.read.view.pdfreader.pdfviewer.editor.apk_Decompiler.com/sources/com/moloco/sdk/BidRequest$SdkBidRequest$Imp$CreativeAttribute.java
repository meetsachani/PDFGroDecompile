package com.moloco.sdk;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum BidRequest$SdkBidRequest$Imp$CreativeAttribute implements C6132Oooo {
    AUDIO_AUTO_PLAY(1),
    AUDIO_USER_INITIATED(2),
    EXPANDABLE_AUTOMATIC(3),
    EXPANDABLE_CLICK_INITIATED(4),
    EXPANDABLE_ROLLOVER_INITIATED(5),
    VIDEO_IN_BANNER_AUTO_PLAY(6),
    VIDEO_IN_BANNER_USER_INITIATED(7),
    POP(8),
    PROVOCATIVE_OR_SUGGESTIVE(9),
    ANNOYING(10),
    SURVEYS(11),
    TEXT_ONLY(12),
    USER_INTERACTIVE(13),
    WINDOWS_DIALOG_OR_ALERT_STYLE(14),
    HAS_AUDIO_ON_OFF_BUTTON(15),
    AD_CAN_BE_SKIPPED(16),
    FLASH(17),
    RESPONSIVE(18);
    
    public static final int AD_CAN_BE_SKIPPED_VALUE = 16;
    public static final int ANNOYING_VALUE = 10;
    public static final int AUDIO_AUTO_PLAY_VALUE = 1;
    public static final int AUDIO_USER_INITIATED_VALUE = 2;
    public static final int EXPANDABLE_AUTOMATIC_VALUE = 3;
    public static final int EXPANDABLE_CLICK_INITIATED_VALUE = 4;
    public static final int EXPANDABLE_ROLLOVER_INITIATED_VALUE = 5;
    public static final int FLASH_VALUE = 17;
    public static final int HAS_AUDIO_ON_OFF_BUTTON_VALUE = 15;
    public static final int POP_VALUE = 8;
    public static final int PROVOCATIVE_OR_SUGGESTIVE_VALUE = 9;
    public static final int RESPONSIVE_VALUE = 18;
    public static final int SURVEYS_VALUE = 11;
    public static final int TEXT_ONLY_VALUE = 12;
    public static final int USER_INTERACTIVE_VALUE = 13;
    public static final int VIDEO_IN_BANNER_AUTO_PLAY_VALUE = 6;
    public static final int VIDEO_IN_BANNER_USER_INITIATED_VALUE = 7;
    public static final int WINDOWS_DIALOG_OR_ALERT_STYLE_VALUE = 14;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    static {
        internalValueMap = new HISPj7KHQ7(13);
    }

    private BidRequest$SdkBidRequest$Imp$CreativeAttribute(int i) {
        this.value = i;
    }

    public static BidRequest$SdkBidRequest$Imp$CreativeAttribute forNumber(int i) {
        switch (i) {
            case 1:
                return AUDIO_AUTO_PLAY;
            case 2:
                return AUDIO_USER_INITIATED;
            case 3:
                return EXPANDABLE_AUTOMATIC;
            case 4:
                return EXPANDABLE_CLICK_INITIATED;
            case 5:
                return EXPANDABLE_ROLLOVER_INITIATED;
            case 6:
                return VIDEO_IN_BANNER_AUTO_PLAY;
            case 7:
                return VIDEO_IN_BANNER_USER_INITIATED;
            case 8:
                return POP;
            case 9:
                return PROVOCATIVE_OR_SUGGESTIVE;
            case 10:
                return ANNOYING;
            case 11:
                return SURVEYS;
            case 12:
                return TEXT_ONLY;
            case 13:
                return USER_INTERACTIVE;
            case 14:
                return WINDOWS_DIALOG_OR_ALERT_STYLE;
            case 15:
                return HAS_AUDIO_ON_OFF_BUTTON;
            case 16:
                return AD_CAN_BE_SKIPPED;
            case 17:
                return FLASH;
            case 18:
                return RESPONSIVE;
            default:
                return null;
        }
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return Wja3o2vx62.OooO0o;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static BidRequest$SdkBidRequest$Imp$CreativeAttribute valueOf(int i) {
        return forNumber(i);
    }
}
