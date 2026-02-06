package com.bytedance.sdk.openadsdk.core.Da;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.nO.bTR.Eq;
import com.ironsource.d9;
import java.util.concurrent.atomic.AtomicBoolean;

public class HO implements Eq {
    private String EM = null;
    private int Eq = 0;
    private long Is = 0;
    private final AtomicBoolean bTR = new AtomicBoolean(false);
    private String eV = null;
    private String rJU;
    private long vDE = 0;

    public void Is(String str) {
        this.rJU = str;
        this.Is = SystemClock.elapsedRealtime();
    }

    public void vDE(String str) {
        this.eV = str;
        this.vDE = SystemClock.elapsedRealtime();
        this.bTR.set(true);
    }

    public void Is(int i, String str, String str2) {
        this.Eq = i;
        this.EM = str;
        this.eV = str2;
        this.vDE = SystemClock.elapsedRealtime();
        this.bTR.set(false);
    }

    public void Is(feP fep, String str) {
        if (this.bTR.get()) {
            com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, false, str, "success", this.vDE - this.Is, this.eV, this.rJU, 0, (String) null);
            return;
        }
        com.bytedance.sdk.openadsdk.EM.Eq.Is(fep, false, str, d9.f.e, this.vDE - this.Is, this.eV, this.rJU, this.Eq, this.EM);
    }
}
