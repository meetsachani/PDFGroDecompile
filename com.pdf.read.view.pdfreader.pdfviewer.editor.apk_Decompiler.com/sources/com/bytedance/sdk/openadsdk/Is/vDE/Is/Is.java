package com.bytedance.sdk.openadsdk.Is.vDE.Is;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.Eq;
import com.bytedance.sdk.openadsdk.core.Da.ySz;
import com.bytedance.sdk.openadsdk.core.model.Bm;

public class Is extends com.bytedance.sdk.openadsdk.core.Da.Is {
    private ySz Is;
    private com.bytedance.sdk.openadsdk.Is.vDE.Is vZ;

    public Is(@NonNull Context context) {
        super(context);
    }

    public void Is(View view, int i, Bm bm) {
        ySz ysz = this.Is;
        if (ysz != null) {
            ysz.Is(view, i, (Eq) bm);
        }
    }

    public void setExtraFuncationHelper(com.bytedance.sdk.openadsdk.Is.vDE.Is is) {
        this.vZ = is;
    }

    public void Is(ySz ysz) {
        this.Is = ysz;
        ysz.addView(this, new FrameLayout.LayoutParams(-1, -1));
    }
}
