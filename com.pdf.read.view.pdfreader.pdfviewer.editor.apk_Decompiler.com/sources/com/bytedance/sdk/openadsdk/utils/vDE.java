package com.bytedance.sdk.openadsdk.utils;

import com.bytedance.sdk.openadsdk.core.model.feP;
import java.lang.ref.SoftReference;

public class vDE {
    public static SoftReference<feP> Is;

    public static feP Is() {
        SoftReference<feP> softReference = Is;
        if (softReference != null) {
            return softReference.get();
        }
        return null;
    }

    public static void Is(feP fep) {
        if (fep != null) {
            Is = new SoftReference<>(fep);
        }
    }
}
