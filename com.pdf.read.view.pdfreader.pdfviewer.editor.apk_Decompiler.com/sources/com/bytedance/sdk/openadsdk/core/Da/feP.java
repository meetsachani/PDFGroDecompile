package com.bytedance.sdk.openadsdk.core.Da;

import android.view.View;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.vDE.Bm;
import com.bytedance.sdk.component.adexpress.vDE.Eq;
import com.bytedance.sdk.component.adexpress.vDE.Is;
import com.bytedance.sdk.component.adexpress.vDE.bTR;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.util.concurrent.atomic.AtomicBoolean;

public class feP extends Is<Is> {
    private Eq EM;
    private final View Eq;
    AtomicBoolean Is = new AtomicBoolean(false);
    private bTR eV;
    private final vZ rJU;
    private Is vDE;

    public feP(View view, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, vZ vZVar) {
        this.Eq = view;
        this.rJU = vZVar;
    }

    /* access modifiers changed from: private */
    public void vDE() {
        if (!this.Is.get()) {
            Eq eq = this.EM;
            if (eq == null || !eq.Is((ySz) this.Eq, 0)) {
                this.eV.Is(107, "backup false");
                return;
            }
            this.rJU.eV().bTR();
            Is is = (Is) this.Eq.findViewWithTag("tt_express_backup_fl_tag_26");
            this.vDE = is;
            if (is != null) {
                Bm bm = new Bm();
                Is is2 = this.vDE;
                float f = 0.0f;
                float realWidth = is2 == null ? 0.0f : is2.getRealWidth();
                Is is3 = this.vDE;
                if (is3 != null) {
                    f = is3.getRealHeight();
                }
                bm.Is(true);
                bm.Is((double) realWidth);
                bm.vDE((double) f);
                this.eV.Is((View) this.vDE, bm);
                return;
            }
            this.eV.Is(107, "backupview is null");
        }
    }

    public void Is(bTR btr) {
        this.eV = btr;
        jT.Is((Runnable) new Runnable() {
            public void run() {
                feP.this.vDE();
            }
        });
    }

    /* renamed from: Is */
    public Is eV() {
        return this.vDE;
    }

    public void Is(Eq eq) {
        this.EM = eq;
    }
}
