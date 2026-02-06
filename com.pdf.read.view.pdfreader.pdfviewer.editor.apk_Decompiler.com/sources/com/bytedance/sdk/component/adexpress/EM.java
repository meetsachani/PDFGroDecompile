package com.bytedance.sdk.component.adexpress;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.Is.Is.Eq;
import com.bytedance.sdk.component.adexpress.Is.Is.Is;

public class EM {
    public static int EM() {
        Eq Eq = Is.Is().Eq();
        if (Eq == null) {
            return 0;
        }
        return Eq.ID();
    }

    public static int Eq() {
        return Is.Is().Eq().eAq();
    }

    public static Context Is() {
        if (Is.Is().Eq() == null) {
            return null;
        }
        return Is.Is().Eq().vDE();
    }

    public static boolean vDE() {
        Eq Eq = Is.Is().Eq();
        return Eq != null && Eq.VH() == 1;
    }
}
