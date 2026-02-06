package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import com.ironsource.d9;

public final class OooO {
    public static p HISPj7KHQ7(String str) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 3387192) {
                if (hashCode != 729267099) {
                    if (hashCode == 1430647483 && str.equals(d9.h.C)) {
                        return p.Landscape;
                    }
                } else if (str.equals(d9.h.D)) {
                    return p.Portrait;
                }
            } else if (str.equals("none")) {
                return p.None;
            }
        }
        return null;
    }
}
