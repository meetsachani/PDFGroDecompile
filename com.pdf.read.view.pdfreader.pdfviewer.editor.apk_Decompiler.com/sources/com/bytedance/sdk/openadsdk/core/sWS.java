package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import com.bytedance.sdk.openadsdk.ApmHelper;

public class sWS {
    private final com.bytedance.sdk.openadsdk.utils.Is Is = new com.bytedance.sdk.openadsdk.utils.Is();
    private boolean vDE;

    public static class Is {
        /* access modifiers changed from: private */
        public static final sWS Is = new sWS();
    }

    public static sWS Is() {
        return Is.Is;
    }

    public boolean EM() {
        return this.Is.Is();
    }

    public boolean Eq() {
        return this.vDE;
    }

    public com.bytedance.sdk.openadsdk.utils.Is eV() {
        return this.Is;
    }

    public void vDE() {
        try {
            Context Is2 = uQ.Is();
            if (Is2 instanceof Application) {
                ((Application) Is2).registerActivityLifecycleCallbacks(this.Is);
                this.vDE = true;
            } else if (Is2 != null && Is2.getApplicationContext() != null) {
                ((Application) Is2.getApplicationContext()).registerActivityLifecycleCallbacks(this.Is);
                this.vDE = true;
            }
        } catch (Throwable th) {
            ApmHelper.reportCustomError("registerActivityLifecycleError", "registerActivityLifecycle", th);
        }
    }

    public boolean Is(boolean z) {
        return this.Is.Is(z);
    }
}
