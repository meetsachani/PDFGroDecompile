package com.bytedance.sdk.openadsdk.activity;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.utils.eV;

public class TTBaseLandingPageActivity extends TTBaseActivity {
    private long Is;
    private long vDE;

    public void onDestroy() {
        super.onDestroy();
        long j = this.Is;
        if (j > 0) {
            eV.Is(j);
        }
    }

    public void onPause() {
        super.onPause();
        if (this.vDE > 0) {
            this.Is = (SystemClock.elapsedRealtime() - this.vDE) + this.Is;
            this.vDE = 0;
        }
    }

    public void onResume() {
        super.onResume();
        if (eV.Eq()) {
            this.vDE = SystemClock.elapsedRealtime();
        }
    }
}
