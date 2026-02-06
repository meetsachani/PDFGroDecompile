package com.inmobi.media;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class L7 extends C5933n8 {
    public /* synthetic */ L7(String str, String str2, K7 k7, String str3, String str4) {
        this(str, str2, k7, str3, new ArrayList(), str4);
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public L7(String str, String str2, K7 k7, String str3, List list, String str4) {
        super(str, str2, "CTA", k7, str3);
        C8255OooO0o0.OooOOO0(str, "assetId");
        C8255OooO0o0.OooOOO0(str2, "assetName");
        C8255OooO0o0.OooOOO0(k7, "assetStyle");
        C8255OooO0o0.OooOOO0(list, "trackers");
        C8255OooO0o0.OooOOO0(str4, "interactionMode");
        this.s.addAll(list);
        this.g = str4;
    }
}
