package com.bytedance.sdk.openadsdk.core.vDE;

import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.PLq.Is;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.utils.YWK;

public abstract class bTR extends Eq {
    private Eq Eq;
    private final String Is;
    private final Is vDE;

    public bTR(String str, Is is) {
        this(str, is, (Eq) null);
    }

    public void Is(Eq eq) {
        this.Eq = eq;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        return super.onTouch(view, motionEvent);
    }

    public bTR(String str, Is is, Eq eq) {
        this.Is = str;
        this.vDE = is;
        this.Eq = eq;
    }

    public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
        View view2 = view;
        Is is = this.vDE;
        if (is != null) {
            is.eV(this.Is);
        }
        if (view2 != null) {
            if (view.getId() == YWK.Eq) {
                view.setTag(570425345, "VAST_TITLE");
            } else if (view.getId() == YWK.bTR) {
                view.setTag(570425345, "VAST_DESCRIPTION");
            } else {
                view.setTag(570425345, this.Is);
            }
        }
        Eq eq = this.Eq;
        if (eq != null) {
            eq.DaZ = this.DaZ;
            eq.SSI = this.SSI;
            eq.hi = this.hi;
            int i = this.hi;
            eq.zN = i;
            eq.aW = i;
            eq.Is(view, f, f2, f3, f4, sparseArray, z);
        }
    }
}
