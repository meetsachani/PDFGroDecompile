package com.inmobi.media;

import java.util.ArrayList;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class K7 extends C5918m8 {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public K7(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str, String str2, String str3, String str4, int i9, String str5, ArrayList arrayList, C5963p8 p8Var) {
        super(i, i2, i3, i4, i5, i6, i7, i8, str, str2, str3, str4, 12, (byte) 0, "#ff000000", OooOO0O.o00o0O("none"), p8Var);
        C8255OooO0o0.OooOOO0(str, "borderStrokeStyle");
        C8255OooO0o0.OooOOO0(str2, "borderCornerStyle");
        C8255OooO0o0.OooOOO0(str3, "borderColor");
        C8255OooO0o0.OooOOO0(str4, TtmlNode.ATTR_TTS_BACKGROUND_COLOR);
        C8255OooO0o0.OooOOO0(str5, "textColor");
        C8255OooO0o0.OooOOO0(arrayList, "textStyles");
        C8255OooO0o0.OooOOO0(p8Var, "nativeAnimationTimer");
        this.l = i9;
        this.n = str5.length() == 0 ? "#ff000000" : str5;
        int min = Math.min(arrayList.size(), 1);
        this.o = new ArrayList();
        if (min >= 0) {
            int i10 = 0;
            while (true) {
                this.o.add(arrayList.get(i10));
                if (i10 != min) {
                    i10++;
                } else {
                    return;
                }
            }
        }
    }
}
