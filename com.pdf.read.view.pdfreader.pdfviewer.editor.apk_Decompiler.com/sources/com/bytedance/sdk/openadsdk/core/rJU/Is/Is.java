package com.bytedance.sdk.openadsdk.core.rJU.Is;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.adexpress.vDE.PLq;
import com.bytedance.sdk.openadsdk.core.model.Bm;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import java.lang.ref.WeakReference;

public class Is extends Eq implements com.bytedance.sdk.component.adexpress.dynamic.rJU.Is {
    private PLq Eq;
    protected WeakReference<View> Is;
    protected WeakReference<View> vDE;

    public void Is(PLq pLq) {
        this.Eq = pLq;
    }

    public void vDE(View view) {
        this.vDE = new WeakReference<>(view);
    }

    public void Is(View view) {
        this.Is = new WeakReference<>(view);
    }

    public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
        Is(view, ((Integer) view.getTag()).intValue(), f, f2, f3, f4, sparseArray);
    }

    private void Is(View view, int i, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray) {
        if (this.Eq != null) {
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            WeakReference<View> weakReference = this.vDE;
            if (weakReference != null) {
                int[] Is2 = Ayh.Is(weakReference.get());
                if (Is2 != null) {
                    iArr = Is2;
                }
                int[] Eq2 = Ayh.Eq(this.vDE.get());
                if (Eq2 != null) {
                    iArr2 = Eq2;
                }
            }
            String str = "";
            try {
                int i2 = com.bytedance.sdk.component.adexpress.dynamic.Is.feP;
                if (view.getTag(i2) != null) {
                    str = String.valueOf(view.getTag(i2));
                }
            } catch (Exception unused) {
            }
            this.Eq.Is(view, i, new Bm.Is().EM(f).Eq(f2).vDE(f3).Is(f4).vDE(this.DaZ).Is(this.SSI).EM(iArr[0]).eV(iArr[1]).rJU(iArr2[0]).bTR(iArr2[1]).Is(sparseArray).Is(this.by).Is(str).Is());
        }
    }
}
