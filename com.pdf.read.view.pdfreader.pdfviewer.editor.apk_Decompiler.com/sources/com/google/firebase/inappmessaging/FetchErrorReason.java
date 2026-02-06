package com.google.firebase.inappmessaging;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum FetchErrorReason implements C6132Oooo {
    UNSPECIFIED_FETCH_ERROR(0),
    SERVER_ERROR(1),
    CLIENT_ERROR(2),
    NETWORK_ERROR(3);
    
    public static final int CLIENT_ERROR_VALUE = 2;
    public static final int NETWORK_ERROR_VALUE = 3;
    public static final int SERVER_ERROR_VALUE = 1;
    public static final int UNSPECIFIED_FETCH_ERROR_VALUE = 0;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    public static final class FetchErrorReasonVerifier implements C6142OoooO0 {
        static final C6142OoooO0 INSTANCE = null;

        static {
            INSTANCE = new FetchErrorReasonVerifier();
        }

        private FetchErrorReasonVerifier() {
        }

        public boolean isInRange(int i) {
            return FetchErrorReason.forNumber(i) != null;
        }
    }

    static {
        internalValueMap = new C6143OoooO00() {
            public FetchErrorReason findValueByNumber(int i) {
                return FetchErrorReason.forNumber(i);
            }
        };
    }

    private FetchErrorReason(int i) {
        this.value = i;
    }

    public static FetchErrorReason forNumber(int i) {
        if (i == 0) {
            return UNSPECIFIED_FETCH_ERROR;
        }
        if (i == 1) {
            return SERVER_ERROR;
        }
        if (i == 2) {
            return CLIENT_ERROR;
        }
        if (i != 3) {
            return null;
        }
        return NETWORK_ERROR;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return FetchErrorReasonVerifier.INSTANCE;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static FetchErrorReason valueOf(int i) {
        return forNumber(i);
    }
}
