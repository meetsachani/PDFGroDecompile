package com.bytedance.sdk.component.adexpress.vDE;

import android.content.Context;
import android.view.View;
import com.bytedance.sdk.component.adexpress.vDE.nO;

public class rJU implements nO {
    private vZ Eq;
    private Context Is;
    /* access modifiers changed from: private */
    public Is vDE;

    public rJU(Context context, vZ vZVar, Is is) {
        this.Is = context;
        this.vDE = is;
        this.Eq = vZVar;
    }

    public void Is() {
    }

    public boolean Is(final nO.Is is) {
        this.Eq.eV().rJU();
        this.vDE.Is(new bTR() {
            public void Is(View view, Bm bm) {
                if (!is.Eq()) {
                    sWS vDE2 = is.vDE();
                    if (vDE2 != null) {
                        vDE2.Is(rJU.this.vDE, bm);
                    }
                    is.Is(true);
                }
            }

            public void Is(int i, String str) {
                sWS vDE2 = is.vDE();
                if (vDE2 != null) {
                    vDE2.a_(i);
                }
            }
        });
        return true;
    }

    public void Is(Eq eq) {
        this.vDE.Is(eq);
    }
}
