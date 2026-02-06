package com.bytedance.sdk.openadsdk.Xfp.vDE;

import android.view.View;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;
import java.lang.ref.WeakReference;

public class Eq extends vDE {
    private int EM = -1;

    public Eq(Integer num, View view, feP fep, eV.Is is) {
        super(num, view, fep, 1000, is);
        vDE(view);
    }

    public void EM() {
        super.EM();
    }

    public boolean Eq() {
        WeakReference<View> weakReference = this.Is;
        boolean z = false;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        View view = this.Is.get();
        if (this.EM == -1) {
            vDE(view);
        }
        if (this.EM == 1) {
            z = true;
        }
        return rJU.Is(view, z, this.vDE.sYD());
    }

    public int rJU() {
        feP fep = this.vDE;
        return (fep == null || !fep.sp() || this.vDE.WE() != 1) ? 100 : 1000;
    }

    public void vDE(int i) {
    }

    private void vDE(View view) {
        if (view != null) {
            int width = view.getWidth();
            int height = view.getHeight();
            if (width > 0 && height > 0) {
                this.EM = width * height >= 242500 ? 1 : 0;
            }
        }
    }
}
