package com.bytedance.sdk.openadsdk.Xfp.Is;

import android.os.Handler;
import android.os.SystemClock;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

public class vDE {
    private final Runnable Da = new Runnable() {
        public void run() {
            vDE.this.EM();
        }
    };
    /* access modifiers changed from: private */
    public final AtomicBoolean EM = new AtomicBoolean(true);
    private final AtomicBoolean Eq = new AtomicBoolean(false);
    private int Is = Eq.vDE;
    private long bTR = 0;
    private final AtomicInteger eV = new AtomicInteger(0);
    private long rJU = 0;
    /* access modifiers changed from: private */
    public final feP vDE;

    public vDE(feP fep) {
        this.vDE = fep;
    }

    /* access modifiers changed from: private */
    public void rJU() {
        if (this.eV.get() == 1 && this.rJU != 0) {
            Handler Is2 = Is.Is();
            if (Is2 != null) {
                Is2.removeCallbacks(this.Da);
            }
            this.bTR = (SystemClock.elapsedRealtime() - this.rJU) + this.bTR;
            this.rJU = 0;
            this.eV.set(2);
        }
    }

    /* access modifiers changed from: private */
    public void EM() {
        if (this.Eq.compareAndSet(false, true)) {
            vDE();
            final long elapsedRealtime = (SystemClock.elapsedRealtime() - this.rJU) + this.bTR;
            this.bTR = elapsedRealtime;
            jT.Eq(new Da("ev_tracker") {
                public void run() {
                    String Is2 = sp.Is(vDE.this.vDE);
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ev_wait_time_server", vDE.this.vDE.maS() * 1000);
                        jSONObject.put("ev_wait_time_client", elapsedRealtime);
                    } catch (JSONException e) {
                        ySz.Eq("EvTracker", e.getMessage());
                    }
                    Eq.vDE(vDE.this.vDE, Is2, vDE.this.vDE.Bv(), jSONObject);
                }
            });
        }
    }

    /* access modifiers changed from: private */
    public void eV() {
        if (this.eV.get() == 2) {
            this.rJU = SystemClock.elapsedRealtime();
            Handler Is2 = Is.Is();
            if (Is2 != null) {
                Is2.postDelayed(this.Da, ((long) this.Is) - this.bTR);
            }
            this.eV.set(1);
        }
    }

    public boolean Eq() {
        return this.eV.get() == 3;
    }

    public void Is() {
        if (this.eV.get() == 0) {
            this.Is = this.vDE.maS() * 1000;
            this.eV.set(1);
            this.rJU = SystemClock.elapsedRealtime();
            Handler Is2 = Is.Is();
            if (Is2 != null) {
                Is2.postDelayed(this.Da, (long) this.Is);
            }
        }
    }

    public void vDE() {
        this.eV.set(3);
        Handler Is2 = Is.Is();
        if (Is2 != null) {
            Is2.removeCallbacks(this.Da);
        }
    }

    public void Is(final int i) {
        Handler Is2;
        if (this.eV.get() != 3 && (Is2 = Is.Is()) != null) {
            Is2.post(new Runnable() {
                public void run() {
                    if (i != 4 || !vDE.this.EM.get()) {
                        int i = i;
                        if (i == 8) {
                            vDE.this.rJU();
                        } else if (i == 5) {
                            vDE.this.EM();
                        }
                    } else {
                        vDE.this.eV();
                    }
                }
            });
        }
    }

    public void Is(boolean z) {
        this.EM.set(z);
    }
}
