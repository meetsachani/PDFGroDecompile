package com.tom_roush.pdfbox.pdmodel.graphics.optionalcontent;

import oOOO0O0O.oOOoOOO0.C9559OooO00o;

public enum PDOptionalContentProperties$BaseState {
    ON(C9559OooO00o.o00O00oO),
    OFF(C9559OooO00o.o00O00o),
    UNCHANGED(C9559OooO00o.o00OO0OO);
    
    private final C9559OooO00o name;

    private PDOptionalContentProperties$BaseState(C9559OooO00o oooO00o) {
        this.name = oooO00o;
    }

    public C9559OooO00o getName() {
        return this.name;
    }

    public static PDOptionalContentProperties$BaseState valueOf(C9559OooO00o oooO00o) {
        if (oooO00o == null) {
            return ON;
        }
        return valueOf(oooO00o.OooOOOo().toUpperCase());
    }
}
