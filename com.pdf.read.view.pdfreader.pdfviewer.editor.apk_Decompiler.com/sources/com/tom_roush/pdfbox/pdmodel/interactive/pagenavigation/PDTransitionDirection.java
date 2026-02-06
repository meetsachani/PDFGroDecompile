package com.tom_roush.pdfbox.pdmodel.interactive.pagenavigation;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.oOOoOOO0.C9559OooO00o;
import oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

public enum PDTransitionDirection {
    LEFT_TO_RIGHT(0),
    BOTTOM_TO_TOP(90),
    RIGHT_TO_LEFT(180),
    TOP_TO_BOTTOM(270),
    TOP_LEFT_TO_BOTTOM_RIGHT(Sdk$SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE),
    NONE(0) {
        public C9574Wja3o2vx62 getCOSBase() {
            return C9559OooO00o.o00O000o;
        }
    };
    
    private final int degrees;

    public C9574Wja3o2vx62 getCOSBase() {
        return C9571OyIbF7L6XB.Oooo00O((long) this.degrees);
    }

    private PDTransitionDirection(int i) {
        this.degrees = i;
    }
}
