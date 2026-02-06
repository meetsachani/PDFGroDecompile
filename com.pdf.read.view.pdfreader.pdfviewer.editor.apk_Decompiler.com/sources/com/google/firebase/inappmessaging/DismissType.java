package com.google.firebase.inappmessaging;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum DismissType implements C6132Oooo {
    UNKNOWN_DISMISS_TYPE(0),
    AUTO(1),
    CLICK(2),
    SWIPE(3);
    
    public static final int AUTO_VALUE = 1;
    public static final int CLICK_VALUE = 2;
    public static final int SWIPE_VALUE = 3;
    public static final int UNKNOWN_DISMISS_TYPE_VALUE = 0;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    public static final class DismissTypeVerifier implements C6142OoooO0 {
        static final C6142OoooO0 INSTANCE = null;

        static {
            INSTANCE = new DismissTypeVerifier();
        }

        private DismissTypeVerifier() {
        }

        public boolean isInRange(int i) {
            return DismissType.forNumber(i) != null;
        }
    }

    static {
        internalValueMap = new C6143OoooO00() {
            public DismissType findValueByNumber(int i) {
                return DismissType.forNumber(i);
            }
        };
    }

    private DismissType(int i) {
        this.value = i;
    }

    public static DismissType forNumber(int i) {
        if (i == 0) {
            return UNKNOWN_DISMISS_TYPE;
        }
        if (i == 1) {
            return AUTO;
        }
        if (i == 2) {
            return CLICK;
        }
        if (i != 3) {
            return null;
        }
        return SWIPE;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return DismissTypeVerifier.INSTANCE;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DismissType valueOf(int i) {
        return forNumber(i);
    }
}
