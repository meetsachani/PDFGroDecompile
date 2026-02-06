package com.inmobi.media;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.tc  reason: case insensitive filesystem */
public abstract class C6023tc {
    public static final short a(C5764c4 c4Var) {
        C8255OooO0o0.OooOOO0(c4Var, IronSourceConstants.EVENTS_ERROR_CODE);
        int ordinal = c4Var.ordinal();
        if (ordinal != 0) {
            if (ordinal == 18) {
                return 2229;
            }
            switch (ordinal) {
                case 12:
                    return 2123;
                case 13:
                    return 2124;
                case 14:
                    return 2125;
                case 15:
                    return 2126;
                case 16:
                    return 2127;
            }
        }
        return 2122;
    }
}
