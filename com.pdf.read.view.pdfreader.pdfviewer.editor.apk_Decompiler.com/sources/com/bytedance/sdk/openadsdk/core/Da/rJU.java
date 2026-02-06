package com.bytedance.sdk.openadsdk.core.Da;

import android.content.Context;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.adexpress.dynamic.Is.Is;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.vDE.bTR;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.utils.jT;

public class rJU extends Is {
    /* access modifiers changed from: private */
    public final Runnable EM = new Runnable() {
        public void run() {
            if (rJU.this.vDE != null) {
                rJU rju = rJU.this;
                rJU.super.Is(rju.vDE);
            }
        }
    };
    private final Da Eq = new Da("dynamic_render_template") {
        public void run() {
            rJU.this.Is.Eq();
            Bm.Eq().post(rJU.this.EM);
        }
    };
    /* access modifiers changed from: private */
    public final vZ Is;
    /* access modifiers changed from: private */
    public bTR vDE;

    public rJU(Context context, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, com.bytedance.sdk.component.adexpress.dynamic.eV.Da da, vZ vZVar, com.bytedance.sdk.component.adexpress.dynamic.rJU.Is is) {
        super(context, themeStatusBroadcastReceiver, z, da, vZVar, is);
        this.Is = vZVar;
    }

    public void vDE() {
        super.vDE();
        Bm.Eq().removeCallbacks(this.EM);
    }

    public void Is(bTR btr) {
        this.vDE = btr;
        jT.vDE(this.Eq);
    }
}
