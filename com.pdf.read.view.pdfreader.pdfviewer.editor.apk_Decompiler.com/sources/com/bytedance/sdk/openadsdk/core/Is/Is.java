package com.bytedance.sdk.openadsdk.core.Is;

import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.ySz;
import com.bytedance.sdk.openadsdk.uQ.EM;
import com.bytedance.sdk.openadsdk.uQ.Eq;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;

public class Is implements ySz.Is {
    private final boolean Eq;
    /* access modifiers changed from: private */
    public final ySz.Is Is;
    /* access modifiers changed from: private */
    public final AdSlot vDE;

    public Is(ySz.Is is, AdSlot adSlot, boolean z) {
        this.Is = is;
        this.vDE = adSlot;
        this.Eq = z;
    }

    public void Is(final int i, final String str) {
        AdSlot adSlot;
        if (this.Is != null) {
            if (jT.rJU() || !((adSlot = this.vDE) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.feP.Is.Is("getads_callback_async", 0) != 1)) {
                this.Is.Is(i, str);
            } else {
                jT.Is((Runnable) new Runnable() {
                    public void run() {
                        Is.this.Is.Is(i, str);
                    }
                });
            }
            if (this.Eq && this.vDE != null) {
                Eq.Eq(new EM() {
                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                        com.bytedance.sdk.openadsdk.uQ.vDE.Is cWbN6pumKk = C3038OoooO.cWbN6pumKk(C7804OooO0Oo.LOAD_AD);
                        cWbN6pumKk.Eq(Is.this.vDE.getCodeId());
                        cWbN6pumKk.EM(sp.Eq(Is.this.vDE.getDurationSlotType()));
                        cWbN6pumKk.Is(BuildConfig.VERSION_NAME);
                        cWbN6pumKk.bTR(sp.Is(Is.this.vDE).toString());
                        return cWbN6pumKk;
                    }
                });
            }
        }
    }

    public void Is(final com.bytedance.sdk.openadsdk.core.model.Is is, final com.bytedance.sdk.openadsdk.core.model.Eq eq) {
        AdSlot adSlot;
        if (this.Is != null) {
            if (jT.rJU() || !((adSlot = this.vDE) == null || adSlot.getDurationSlotType() == 5 || com.bytedance.sdk.openadsdk.feP.Is.Is("getads_callback_async", 0) != 1)) {
                this.Is.Is(is, eq);
            } else {
                jT.Is((Runnable) new Runnable() {
                    public void run() {
                        Is.this.Is.Is(is, eq);
                    }
                });
            }
            if (this.Eq && this.vDE != null) {
                Eq.vDE(new EM() {
                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                        com.bytedance.sdk.openadsdk.uQ.vDE.Is cWbN6pumKk = C3038OoooO.cWbN6pumKk(C7804OooO0Oo.LOAD_AD);
                        cWbN6pumKk.Eq(Is.this.vDE.getCodeId());
                        cWbN6pumKk.EM(sp.Eq(Is.this.vDE.getDurationSlotType()));
                        cWbN6pumKk.Is(BuildConfig.VERSION_NAME);
                        cWbN6pumKk.bTR(sp.Is(Is.this.vDE).toString());
                        return cWbN6pumKk;
                    }
                });
            }
        }
    }
}
