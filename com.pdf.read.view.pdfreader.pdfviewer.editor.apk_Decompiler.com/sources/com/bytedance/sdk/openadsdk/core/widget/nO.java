package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.feP;

public class nO extends bTR {
    private long Is;
    private long vDE;

    public nO(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setClickable(true);
    }

    public boolean EM() {
        return this.Is > 0 && this.vDE > 0;
    }

    public void Eq() {
        setVisibility(8);
        if (this.Is != 0) {
            this.vDE = SystemClock.elapsedRealtime();
        }
    }

    public boolean Is() {
        return false;
    }

    public long getDisplayDuration() {
        if (this.Is == 0) {
            return 0;
        }
        if (this.vDE == 0) {
            this.vDE = SystemClock.elapsedRealtime();
        }
        return this.vDE - this.Is;
    }

    public void vDE(feP fep, int i) {
        if (!isShown()) {
            vDE();
            setVisibility(0);
            this.Is = SystemClock.elapsedRealtime();
            Is(fep, i);
        }
    }
}
