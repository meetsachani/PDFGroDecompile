package com.bytedance.sdk.openadsdk.Xfp.vDE;

import android.view.View;
import com.bytedance.sdk.openadsdk.core.by;

public class rJU {
    public static boolean Is(View view, int i) {
        return Is(view, false, i);
    }

    public static boolean Is(View view, boolean z, int i) {
        if (view == null) {
            return false;
        }
        return by.Is(view, z ? 30 : 50, i, false);
    }
}
