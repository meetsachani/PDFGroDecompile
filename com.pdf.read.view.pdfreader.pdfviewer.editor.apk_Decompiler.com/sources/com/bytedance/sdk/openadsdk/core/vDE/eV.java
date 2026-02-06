package com.bytedance.sdk.openadsdk.core.vDE;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;

public abstract class eV extends Is {
    public eV(@NonNull Context context, @NonNull feP fep, @NonNull String str, int i) {
        super(context, fep, str, i);
    }

    public abstract void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, int i, int i2, int i3, boolean z);

    public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
        View view2 = view;
        if (Is(view, z)) {
            Is(view, f, f2, f3, f4, sparseArray, this.aW, this.hi, this.zN, z);
        }
        super.Is(view, f, f2, f3, f4, sparseArray, z);
    }
}
