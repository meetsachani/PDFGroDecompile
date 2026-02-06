package com.google.firebase.inappmessaging;

import oOOO0O0O.o0o00oo0.C6132Oooo;
import oOOO0O0O.o0o00oo0.C6142OoooO0;
import oOOO0O0O.o0o00oo0.C6143OoooO00;

public enum RenderErrorReason implements C6132Oooo {
    UNSPECIFIED_RENDER_ERROR(0),
    IMAGE_FETCH_ERROR(1),
    IMAGE_DISPLAY_ERROR(2),
    IMAGE_UNSUPPORTED_FORMAT(3);
    
    public static final int IMAGE_DISPLAY_ERROR_VALUE = 2;
    public static final int IMAGE_FETCH_ERROR_VALUE = 1;
    public static final int IMAGE_UNSUPPORTED_FORMAT_VALUE = 3;
    public static final int UNSPECIFIED_RENDER_ERROR_VALUE = 0;
    private static final C6143OoooO00 internalValueMap = null;
    private final int value;

    public static final class RenderErrorReasonVerifier implements C6142OoooO0 {
        static final C6142OoooO0 INSTANCE = null;

        static {
            INSTANCE = new RenderErrorReasonVerifier();
        }

        private RenderErrorReasonVerifier() {
        }

        public boolean isInRange(int i) {
            return RenderErrorReason.forNumber(i) != null;
        }
    }

    static {
        internalValueMap = new C6143OoooO00() {
            public RenderErrorReason findValueByNumber(int i) {
                return RenderErrorReason.forNumber(i);
            }
        };
    }

    private RenderErrorReason(int i) {
        this.value = i;
    }

    public static RenderErrorReason forNumber(int i) {
        if (i == 0) {
            return UNSPECIFIED_RENDER_ERROR;
        }
        if (i == 1) {
            return IMAGE_FETCH_ERROR;
        }
        if (i == 2) {
            return IMAGE_DISPLAY_ERROR;
        }
        if (i != 3) {
            return null;
        }
        return IMAGE_UNSUPPORTED_FORMAT;
    }

    public static C6143OoooO00 internalGetValueMap() {
        return internalValueMap;
    }

    public static C6142OoooO0 internalGetVerifier() {
        return RenderErrorReasonVerifier.INSTANCE;
    }

    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static RenderErrorReason valueOf(int i) {
        return forNumber(i);
    }
}
