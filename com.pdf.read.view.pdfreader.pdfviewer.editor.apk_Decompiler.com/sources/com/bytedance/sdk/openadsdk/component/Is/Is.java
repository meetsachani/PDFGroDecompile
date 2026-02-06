package com.bytedance.sdk.openadsdk.component.Is;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.Xfp.vDE.eV;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

public class Is extends com.bytedance.sdk.openadsdk.core.vDE.Is {
    private final com.bytedance.sdk.openadsdk.component.Da.Is Is;

    public Is(@NonNull Context context, @NonNull feP fep, @NonNull String str, int i, com.bytedance.sdk.openadsdk.component.Da.Is is) {
        super(context, fep, str, i);
        this.Is = is;
    }

    public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
        if (view.getTag() == "open_ad_click_button_tag") {
            Is("click_bar");
        } else {
            Is("click_material");
        }
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(this.Is.Eq()));
        Is((Map<String, Object>) hashMap);
        super.Is(view, f, f2, f3, f4, sparseArray, z);
        eV.Is(this.rJU, 9);
    }
}
