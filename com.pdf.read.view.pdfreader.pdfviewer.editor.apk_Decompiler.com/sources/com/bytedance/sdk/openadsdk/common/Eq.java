package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.feP;

public class Eq extends eAq {
    public Eq(@NonNull Context context) {
        super(context);
        this.vDE = false;
    }

    public void Is() {
        post(new Runnable() {
            public void run() {
                Eq eq = Eq.this;
                if (eq.Is != null) {
                    eq.setVisibility(0);
                }
            }
        });
    }

    public void Is(feP fep, String str, int i, String str2, long j, boolean z, int i2, long j2) {
        if (getVisibility() != 8) {
            com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, str, i, str2, SystemClock.elapsedRealtime() - j, z, i2, j2);
            super.vDE();
        }
    }
}
