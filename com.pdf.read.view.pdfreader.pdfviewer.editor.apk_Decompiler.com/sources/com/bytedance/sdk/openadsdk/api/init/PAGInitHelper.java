package com.bytedance.sdk.openadsdk.api.init;

import android.content.Context;
import android.provider.Settings;
import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.Is.vDE.vDE;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.bytedance.sdk.openadsdk.common.eV;
import com.bytedance.sdk.openadsdk.core.Eq;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.act.Is;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.multipro.EM.EM;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.Xfp;
import com.bytedance.sdk.openadsdk.utils.by;
import com.ironsource.ne;
import java.util.ArrayList;
import java.util.List;

public class PAGInitHelper {
    public static final List<PAGSdk.PAGInitCallback> CALLBACK_LIST = new ArrayList();
    public static float animationScale = 1.0f;

    private static void Is(Context context) {
        Eq.Is(context).Is("uuid", Xfp.Is());
    }

    public static void initAPM() {
        if (!eV.Is()) {
            try {
                String EM = VH.vDE().EM();
                if (!TextUtils.isEmpty(EM)) {
                    ApmHelper.initApm(uQ.Is(), new PAGConfig.Builder().appId(EM).build());
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void initAnimationScale(Context context) {
        try {
            float f = Settings.System.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
            animationScale = f;
            if (f <= 0.0f) {
                animationScale = 1.0f;
            }
        } catch (Throwable unused) {
            animationScale = 1.0f;
        }
    }

    public static void initMemoryData() {
        uQ.EM();
        EM.Is("ttopenadsdk", "a", 0);
        EM.Is("sp_global_file", "a", 0);
        EM.Is("sp_global_privacy", "a", 0);
        EM.Is("sp_global_app_id", "a", 0);
        EM.Is("sp_global_icon_id", "a", 0);
        EM.Is("tpl_fetch_model", "a", 0);
        EM.Is("tt_sp", "a", 0);
        EM.Is("tt_sdk_event_net_ad", "a", 0);
        EM.Is("tt_sdk_event_net_state", "a", 0);
        EM.Is("tt_sdk_event_net_trail", "a", 0);
        EM.Is("tt_sdk_event_db_ad", "a", 0);
        EM.Is("tt_sdk_event_db_state", "a", 0);
        EM.Is("tt_sdk_event_db_trail", "a", 0);
        EM.Is("pag_sp_bad_par", "did");
        EM.Is("pag_sp_bad_par", ne.T0);
    }

    public static void maybeAsyncInitTask(Context context) {
        Is.Is(context);
        by.Is();
        Ayh.Is(context);
        Is(context);
        uQ.eV();
        String Is = eAq.Is(context);
        com.bytedance.sdk.openadsdk.core.VH.Eq.vDE(Is);
        com.bytedance.sdk.openadsdk.EM.Is.EM.Is(Is, true);
        vDE.Is();
        com.bytedance.sdk.openadsdk.core.eAq.Eq.Is.Is().vDE();
        initAnimationScale(context);
    }
}
