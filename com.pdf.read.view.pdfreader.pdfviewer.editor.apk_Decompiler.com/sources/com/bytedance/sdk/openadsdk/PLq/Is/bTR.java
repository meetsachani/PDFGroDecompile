package com.bytedance.sdk.openadsdk.PLq.Is;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.Is.eV;
import com.bytedance.sdk.component.Is.rJU;
import com.bytedance.sdk.component.Is.uQ;
import com.bytedance.sdk.openadsdk.core.vW;
import com.ironsource.d9;
import org.json.JSONObject;

public class bTR extends eV<JSONObject, JSONObject> {
    private final String Is;
    private final vW vDE;

    public bTR(String str, vW vWVar) {
        this.vDE = vWVar;
        this.Is = str;
    }

    public static void Is(uQ uQVar, vW vWVar) {
        uQVar.Is("appInfo", (eV<?, ?>) new bTR("appInfo", vWVar));
        uQVar.Is("adInfo", (eV<?, ?>) new bTR("adInfo", vWVar));
        uQVar.Is("sendLog", (eV<?, ?>) new bTR("sendLog", vWVar));
        uQVar.Is("playable_style", (eV<?, ?>) new bTR("playable_style", vWVar));
        uQVar.Is("getTemplateInfo", (eV<?, ?>) new bTR("getTemplateInfo", vWVar));
        uQVar.Is("getTeMaiAds", (eV<?, ?>) new bTR("getTeMaiAds", vWVar));
        uQVar.Is(d9.h.o, (eV<?, ?>) new bTR(d9.h.o, vWVar));
        uQVar.Is("getScreenSize", (eV<?, ?>) new bTR("getScreenSize", vWVar));
        uQVar.Is("getCloseButtonInfo", (eV<?, ?>) new bTR("getCloseButtonInfo", vWVar));
        uQVar.Is("getVolume", (eV<?, ?>) new bTR("getVolume", vWVar));
        uQVar.Is("removeLoading", (eV<?, ?>) new bTR("removeLoading", vWVar));
        uQVar.Is("sendReward", (eV<?, ?>) new bTR("sendReward", vWVar));
        uQVar.Is("subscribe_app_ad", (eV<?, ?>) new bTR("subscribe_app_ad", vWVar));
        uQVar.Is("download_app_ad", (eV<?, ?>) new bTR("download_app_ad", vWVar));
        uQVar.Is("cancel_download_app_ad", (eV<?, ?>) new bTR("cancel_download_app_ad", vWVar));
        uQVar.Is("unsubscribe_app_ad", (eV<?, ?>) new bTR("unsubscribe_app_ad", vWVar));
        uQVar.Is("landscape_click", (eV<?, ?>) new bTR("landscape_click", vWVar));
        uQVar.Is("clickEvent", (eV<?, ?>) new bTR("clickEvent", vWVar));
        uQVar.Is("renderDidFinish", (eV<?, ?>) new bTR("renderDidFinish", vWVar));
        uQVar.Is("dynamicTrack", (eV<?, ?>) new bTR("dynamicTrack", vWVar));
        uQVar.Is("skipVideo", (eV<?, ?>) new bTR("skipVideo", vWVar));
        uQVar.Is("muteVideo", (eV<?, ?>) new bTR("muteVideo", vWVar));
        uQVar.Is("changeVideoState", (eV<?, ?>) new bTR("changeVideoState", vWVar));
        uQVar.Is("getCurrentVideoState", (eV<?, ?>) new bTR("getCurrentVideoState", vWVar));
        uQVar.Is("send_temai_product_ids", (eV<?, ?>) new bTR("send_temai_product_ids", vWVar));
        uQVar.Is("getMaterialMeta", (eV<?, ?>) new bTR("getMaterialMeta", vWVar));
        uQVar.Is("endcard_load", (eV<?, ?>) new bTR("endcard_load", vWVar));
        uQVar.Is("pauseWebView", (eV<?, ?>) new bTR("pauseWebView", vWVar));
        uQVar.Is("pauseWebViewTimers", (eV<?, ?>) new bTR("pauseWebViewTimers", vWVar));
        uQVar.Is("webview_time_track", (eV<?, ?>) new bTR("webview_time_track", vWVar));
        uQVar.Is("openPrivacy", (eV<?, ?>) new bTR("openPrivacy", vWVar));
        uQVar.Is("openAdLandPageLinks", (eV<?, ?>) new bTR("openAdLandPageLinks", vWVar));
        uQVar.Is("getNativeSiteCustomData", (eV<?, ?>) new bTR("getNativeSiteCustomData", vWVar));
        uQVar.Is("close", (eV<?, ?>) new bTR("close", vWVar));
    }

    @Nullable
    public JSONObject Is(@NonNull JSONObject jSONObject, @NonNull rJU rju) throws Exception {
        vW.vDE vde = new vW.vDE();
        vde.Is = NotificationCompat.CATEGORY_CALL;
        vde.Eq = this.Is;
        vde.EM = jSONObject;
        return this.vDE.Is(vde, 3);
    }
}
