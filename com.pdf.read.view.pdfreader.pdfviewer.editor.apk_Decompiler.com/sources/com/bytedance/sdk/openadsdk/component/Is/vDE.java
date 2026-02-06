package com.bytedance.sdk.openadsdk.component.Is;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.bTR;
import com.bytedance.sdk.openadsdk.component.Da.Is;
import com.bytedance.sdk.openadsdk.core.Da.Da;
import com.bytedance.sdk.openadsdk.core.Da.VH;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.vDE.Eq;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;

public class vDE {
    public static Is Is(feP fep, Activity activity, Is is) {
        Is is2 = new Is(activity.getApplicationContext(), fep, "open_ad", 4, is);
        is2.Is(activity.findViewById(16908290));
        is2.vDE(activity.findViewById(520093713));
        Is(activity.getApplicationContext(), fep, (com.bytedance.sdk.openadsdk.core.vDE.vDE) is2);
        Is(is2, fep);
        return is2;
    }

    public static Da vDE(feP fep, Activity activity, Is is, com.bytedance.sdk.openadsdk.component.VH.vDE vde) {
        final Is is2 = is;
        AnonymousClass2 r0 = new Da(activity.getApplicationContext(), fep, "open_ad", 4) {
            public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
                HashMap hashMap = new HashMap();
                hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(is2.Eq()));
                Is((Map<String, Object>) hashMap);
                super.Is(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        r0.Is((View) vde);
        Is(activity.getApplicationContext(), fep, (com.bytedance.sdk.openadsdk.core.vDE.vDE) r0);
        Is(r0, fep);
        return r0;
    }

    public static VH Is(feP fep, Activity activity, Is is, com.bytedance.sdk.openadsdk.component.VH.vDE vde) {
        final Is is2 = is;
        AnonymousClass1 r0 = new VH(activity, fep, "open_ad", 4) {
            public void Is(View view, float f, float f2, float f3, float f4, SparseArray<Eq.Is> sparseArray, boolean z) {
                HashMap hashMap = new HashMap();
                hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(is2.Eq()));
                Is((Map<String, Object>) hashMap);
                super.Is(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        r0.Is((View) vde);
        Is(activity.getApplicationContext(), fep, (com.bytedance.sdk.openadsdk.core.vDE.vDE) r0);
        Is(r0, fep);
        return r0;
    }

    public static void Is(com.bytedance.sdk.openadsdk.core.vDE.vDE vde, feP fep) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_area", Integer.valueOf(fep.sO()));
        hashMap.put("openad_creative_type", feP.eV(fep) ? "video_normal_ad" : "image_normal_ad");
        hashMap.put("click_scence", Integer.valueOf(SSI.Eq(fep) ? 3 : 1));
        vde.Is((Map<String, Object>) hashMap);
    }

    private static void Is(Context context, feP fep, com.bytedance.sdk.openadsdk.core.vDE.vDE vde) {
        if (fep != null && fep.tm() == 4) {
            vde.Is(bTR.Is(context, "open_ad"));
        }
    }
}
