package com.google.common.hash;

import oOOO0O0O.o0Oooo0o.C5455OooO0oO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

enum Funnels$UnencodedCharsFunnel implements Funnel<CharSequence> {
    INSTANCE;

    public String toString() {
        return "Funnels.unencodedCharsFunnel()";
    }

    public void funnel(CharSequence charSequence, C5455OooO0oO oooO0oO) {
        C8253OooO0Oo oooO0Oo = (C8253OooO0Oo) oooO0oO;
        oooO0Oo.getClass();
        int length = charSequence.length();
        for (int i = 0; i < length; i++) {
            oooO0Oo.OooOooo(charSequence.charAt(i));
        }
    }
}
