package com.inmobi.media;

import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class J9 {
    public static final I9 a(byte b2) {
        if (b2 == 1) {
            return I9.PORTRAIT;
        }
        if (b2 == 2) {
            return I9.REVERSE_PORTRAIT;
        }
        if (b2 == 3) {
            return I9.LANDSCAPE;
        }
        if (b2 == 4) {
            return I9.REVERSE_LANDSCAPE;
        }
        return I9.PORTRAIT;
    }

    public static final boolean b(I9 i9) {
        C8255OooO0o0.OooOOO0(i9, "<this>");
        return i9 == I9.LANDSCAPE || i9 == I9.REVERSE_LANDSCAPE;
    }

    public static final int a(I9 i9) {
        C8255OooO0o0.OooOOO0(i9, "<this>");
        int ordinal = i9.ordinal();
        if (ordinal == 0) {
            return 0;
        }
        if (ordinal == 1) {
            return 90;
        }
        if (ordinal == 2) {
            return 180;
        }
        if (ordinal == 3) {
            return 270;
        }
        throw new NoWhenBranchMatchedException();
    }
}
