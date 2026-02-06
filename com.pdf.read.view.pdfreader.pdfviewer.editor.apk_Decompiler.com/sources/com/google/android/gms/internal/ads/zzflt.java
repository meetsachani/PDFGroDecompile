package com.google.android.gms.internal.ads;

import com.ironsource.d9;

public enum zzflt {
    DEFINED_BY_JAVASCRIPT("definedByJavaScript"),
    UNSPECIFIED("unspecified"),
    LOADED(d9.h.r),
    BEGIN_TO_RENDER("beginToRender"),
    ONE_PIXEL("onePixel"),
    VIEWABLE("viewable"),
    AUDIBLE("audible"),
    OTHER("other");
    
    private final String zzj;

    private zzflt(String str) {
        this.zzj = str;
    }

    public final String toString() {
        return this.zzj;
    }
}
