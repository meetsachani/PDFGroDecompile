package com.bytedance.sdk.component.adexpress.vDE;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.EM;
import com.bytedance.sdk.component.adexpress.dynamic.Is.Is;
import com.bytedance.sdk.component.adexpress.dynamic.eV.Da;
import com.bytedance.sdk.component.adexpress.dynamic.eV.bTR;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.component.adexpress.vDE.nO;

public class vDE implements nO {
    private Da EM;
    private ThemeStatusBroadcastReceiver Eq;
    private Context Is;
    /* access modifiers changed from: private */
    public vZ eV;
    /* access modifiers changed from: private */
    public int rJU;
    /* access modifiers changed from: private */
    public Is vDE;

    public vDE(Context context, vZ vZVar, ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver, boolean z, Da da, Da da2, com.bytedance.sdk.component.adexpress.dynamic.rJU.Is is, Is is2) {
        this.Is = context;
        this.eV = vZVar;
        this.Eq = themeStatusBroadcastReceiver;
        this.EM = da2;
        if (is2 != null) {
            this.vDE = is2;
        } else {
            this.vDE = new Is(context, themeStatusBroadcastReceiver, z, da, vZVar, is);
        }
        this.vDE.Is(this.EM);
        if (da instanceof bTR) {
            this.rJU = 3;
        } else {
            this.rJU = 2;
        }
    }

    public boolean Is(final nO.Is is) {
        this.eV.eV().Is(this.rJU);
        this.vDE.Is((bTR) new bTR() {
            public void Is(View view, Bm bm) {
                if (!is.Eq()) {
                    vDE.this.eV.eV().eV(vDE.this.rJU);
                    vDE.this.eV.eV().rJU(vDE.this.rJU);
                    vDE.this.eV.eV().nO();
                    sWS vDE2 = is.vDE();
                    if (vDE2 != null) {
                        vDE2.Is(vDE.this.vDE, bm);
                        is.Is(true);
                    }
                }
            }

            public void Is(int i, String str) {
                vDE.this.eV.eV().Is(vDE.this.rJU, i, str, is.vDE(vDE.this));
                if (is.vDE(vDE.this)) {
                    is.Is((nO) vDE.this);
                    return;
                }
                sWS vDE2 = is.vDE();
                if (vDE2 != null) {
                    vDE2.a_(i);
                }
            }
        });
        return true;
    }

    public EM vDE() {
        Is is = this.vDE;
        if (is != null) {
            return is.EM();
        }
        return null;
    }

    public void Is() {
        Is is = this.vDE;
        if (is != null) {
            is.vDE();
        }
    }
}
