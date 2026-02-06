package com.bytedance.sdk.openadsdk.core;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.sWS;
import com.bytedance.sdk.component.utils.vDE;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.EM;
import com.bytedance.sdk.openadsdk.Dv.Is.Is.rJU;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.EM.eAq;
import com.bytedance.sdk.openadsdk.EM.vDE;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.activity.TTLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTPlayableLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.TTVideoLandingPageLink2Activity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.Eq.Is;
import com.bytedance.sdk.openadsdk.core.model.PLq;
import com.bytedance.sdk.openadsdk.core.model.SSI;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.multipro.vDE.Is;
import com.bytedance.sdk.openadsdk.sWS.Is.vDE;
import com.bytedance.sdk.openadsdk.utils.HO;
import com.bytedance.sdk.openadsdk.utils.eV;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

public class Tf {
    private static boolean Is = false;

    public static void Is(boolean z) {
        Is = z;
    }

    private static vDE Is(int i, feP fep) {
        vDE vde = new vDE();
        vde.Is(vDE.Is.Is);
        vde.Is(fep);
        vde.vDE(sp.Is(fep));
        vde.Is(i);
        vde.Is(false);
        vde.vDE(fep.tm());
        return vde;
    }

    public static boolean Is(Context context, feP fep, int i, @Nullable PAGNativeAd pAGNativeAd, @Nullable Is is, String str, @Nullable rJU rju, boolean z, int i2) {
        String Is2;
        Context context2 = context;
        feP fep2 = fep;
        String str2 = str;
        rJU rju2 = rju;
        int i3 = i2;
        Eq.Is(Is(-1, fep));
        boolean z2 = false;
        if (context2 == null || fep2 == null || i == -1) {
            Eq.Is(Is(1, fep));
            return false;
        }
        PLq iek = fep.iek();
        HashMap hashMap = new HashMap();
        if (fep.lv() == 0) {
            if (i3 >= 11) {
                z2 = true;
            }
            hashMap.put("dpl_probability_jump", Boolean.valueOf(z2));
        }
        if (i3 != 0 && fep.sZy()) {
            hashMap.put("dsp_click_type", Integer.valueOf(i2));
        }
        if (iek == null || TextUtils.isEmpty(iek.Is())) {
            Is2 = Is(fep);
        } else if (Is(context, fep, i, str, z, (Map<String, Object>) hashMap)) {
            Eq.Is(Is(2, fep));
            eV.Is(fep);
            return true;
        } else {
            if (iek.Eq() != 2 || fep.sLi() == 5 || fep.sLi() == 15) {
                if (iek.Eq() != 1 || TextUtils.isEmpty(iek.vDE())) {
                    Is2 = Is(fep);
                } else {
                    Is2 = iek.vDE();
                }
            } else if (rju2 == null) {
                Is2 = Is(iek, fep);
            } else if (rju2.Is(fep)) {
                Eq.Is(fep, str2, "open_fallback_url", (Map<String, Object>) hashMap);
                Eq.Is(Is(3, fep));
                eV.Is(fep);
                return true;
            } else if (rju2.EM(fep)) {
                Eq.Is(fep, str2, "open_fallback_url", (Map<String, Object>) hashMap);
                Eq.Is(Is(3, fep));
                eV.Is(fep);
                return true;
            } else {
                Is2 = Is(iek, fep);
                Eq.Is(Is(3, fep));
            }
            Eq.Is(fep, str2, "open_fallback_url", (Map<String, Object>) hashMap);
        }
        String str3 = Is2;
        if (fep.lv() != 0 || TextUtils.isEmpty(str3) || !str3.contains("play.google.com/store")) {
            boolean Is3 = Is(context, fep, i, pAGNativeAd, is, str, z, str3);
            if (Is3) {
                eV.Is(fep);
            }
            return Is3;
        }
        String substring = str3.substring(str3.indexOf("?id=") + 4);
        Eq.Is(Is(4, fep));
        boolean Is4 = EM.Is(context, str3, substring, str2, fep);
        if (Is4) {
            eV.Is(fep);
        }
        return Is4;
    }

    private static String Is(PLq pLq, feP fep) {
        if (!TextUtils.isEmpty(pLq.vDE())) {
            return pLq.vDE();
        }
        return Is(fep);
    }

    private static String Is(feP fep) {
        if (!fep.sZy() || fep.LCB() == null) {
            return fep.iM();
        }
        return fep.LCB().VH();
    }

    public static boolean Is(Context context, feP fep, int i, String str, boolean z, Map<String, Object> map) {
        if (fep == null) {
            return false;
        }
        PLq iek = fep.iek();
        if (iek == null || TextUtils.isEmpty(iek.Is())) {
            EM.Is(fep, str, iek == null ? -1 : -2, iek != null ? iek.EM() : null);
            return false;
        }
        if (map == null) {
            map = new HashMap<>();
        }
        Map<String, Object> map2 = map;
        String Is2 = iek.Is();
        if (com.bytedance.sdk.openadsdk.Dv.Is.Is.Eq.Is()) {
            return com.bytedance.sdk.openadsdk.Dv.Is.Is.Eq.Is(context, Is2, fep, i, map2, z);
        }
        Uri parse = Uri.parse(Is2);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(parse);
        if (sp.Da(context)) {
            sp.vDE Is3 = sp.Is(context, intent);
            if (Is3.vDE > 0) {
                if (uQ.EM().Da()) {
                    sp.Is(fep, str);
                }
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                map2.put("can_query_install", 1);
                map2.put("matched_count", Integer.valueOf(Is3.vDE));
                map2.put("url", Is2);
                ComponentName componentName = Is3.Is;
                if (componentName != null) {
                    intent.setComponent(componentName);
                }
                Eq.Is(fep, str, "open_url_app", map2);
                try {
                    context.startActivity(intent);
                    eAq.Is().Is(map2).Is(fep, str);
                    Eq.Is("dp_start_act_success", fep, str, map2);
                    return true;
                } catch (Exception e) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("exception", e.getMessage());
                        jSONObject.put(SDKConstants.PARAM_INTENT, intent.toString());
                        jSONObject.put("can_query_install", 1);
                    } catch (Exception unused) {
                    }
                    EM.Is(fep, str, -4, jSONObject);
                    if (!uQ.EM().Da()) {
                        Is(context, fep.iM(), fep, i, str, z);
                    }
                    return false;
                }
            } else {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(SDKConstants.PARAM_INTENT, intent.toString());
                    jSONObject2.put("can_query_install", 1);
                } catch (Exception unused2) {
                }
                EM.Is(fep, str, -3, jSONObject2);
            }
        } else {
            try {
                if (uQ.EM().Da()) {
                    sp.Is(fep, str);
                }
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                map2.put("can_query_install", 0);
                Eq.Is(fep, str, "open_url_app", map2);
                context.startActivity(intent);
                eAq.Is().Is(map2).Is(fep, str);
                return true;
            } catch (Throwable unused3) {
            }
        }
        return false;
    }

    public static boolean Is(Context context, feP fep, int i, PAGNativeAd pAGNativeAd, Is is, String str, boolean z, String str2) {
        Context context2 = context;
        feP fep2 = fep;
        if (!TextUtils.isEmpty(str2) || SSI.vDE(fep)) {
            int tm = fep.tm();
            if (tm == 2 || tm == 8) {
                return HO.Is(context, str2, fep, vDE.Is.Is);
            }
            com.bytedance.sdk.component.utils.vDE.Is(context, Is(context, str2, fep, i, pAGNativeAd, is, str, z), (vDE.C0060vDE) null);
            Is = false;
            return true;
        }
        Eq.Is(Is(5, fep));
        return false;
    }

    public static void Is(Context context, String str, feP fep, int i, String str2, boolean z) {
        com.bytedance.sdk.component.utils.vDE.Is(context, Is(context, str, fep, i, (PAGNativeAd) null, (Is) null, str2, z), (vDE.C0060vDE) null);
    }

    public static void Is(Context context, String str, final feP fep, int i, final String str2, boolean z, Dv dv) {
        String str3 = str2;
        Context context2 = context;
        com.bytedance.sdk.component.utils.vDE.Is(context, Is(context, str, fep, i, (PAGNativeAd) null, (Is) null, str2, z, true, dv), new vDE.C0060vDE() {
            public void Is() {
                Eq.Is(fep, str2, 3, (JSONObject) null);
            }

            public void Is(Throwable th) {
                Eq.Is(fep, str2, -2, (JSONObject) null);
            }
        });
    }

    private static Intent Is(Context context, String str, feP fep, int i, @Nullable PAGNativeAd pAGNativeAd, Is is, String str2, boolean z) {
        return Is(context, str, fep, i, pAGNativeAd, is, str2, z, false, (Dv) null);
    }

    public static boolean Is(Context context, feP fep, String str, int i, int i2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_countdown_remaining", i2);
            Eq.Da(fep, str, jSONObject);
            Intent Is2 = Is(context, fep, str, i);
            if (Is2 == null) {
                return false;
            }
            return com.bytedance.sdk.component.utils.vDE.Is(context, Is2, (vDE.C0060vDE) null, false);
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Intent Is(Context context, feP fep, String str, int i) {
        if (context == null || fep == null || !SSI.vDE(fep)) {
            return null;
        }
        Intent intent = new Intent(context, TTPlayableLandingPageActivity.class);
        intent.putExtra("ad_pending_download", false);
        String eAq = SSI.eAq(fep);
        if (!TextUtils.isEmpty(eAq)) {
            if (eAq.contains("?")) {
                eAq = eAq.concat("&orientation=portrait");
            } else {
                eAq = eAq.concat("?orientation=portrait");
            }
        }
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            intent.putExtra("url", eAq);
            intent.putExtra("event_tag", str);
            intent.putExtra("source", i);
            intent.putExtra("gecko_id", fep.kGI());
            intent.putExtra("web_title", fep.qw());
            intent.putExtra("adid", fep.GVh());
            intent.putExtra("log_extra", fep.TO());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, fep.FWH().toString());
        } else {
            fep.eV(eAq);
            fep.rJU(str);
            fep.Is(i);
            intent.putExtra("meta_index", DaZ.Is().Is(fep));
        }
        return intent;
    }

    private static Intent Is(Context context, String str, feP fep, int i, @Nullable PAGNativeAd pAGNativeAd, Is is, String str2, boolean z, boolean z2, Dv dv) {
        Intent intent;
        if (!z2 && SSI.vDE(fep) && (pAGNativeAd != null || is != null)) {
            intent = new Intent(context, TTPlayableLandingPageActivity.class);
            boolean Is2 = Is(fep, z);
            intent.putExtra("ad_pending_download", Is2);
            String eAq = SSI.eAq(fep);
            if (!TextUtils.isEmpty(eAq)) {
                if (eAq.contains("?")) {
                    str = eAq.concat("&orientation=portrait");
                } else {
                    str = eAq.concat("?orientation=portrait");
                }
            }
            fep.vDE(Is2);
        } else if (z2 || fep.tm() != 3 || ((fep.SFV() != 2 && (fep.SFV() != 1 || !Is)) || fep.kUj())) {
            intent = new Intent(context, TTLandingPageActivity.class);
        } else {
            intent = new Intent(context, TTVideoLandingPageLink2Activity.class);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (com.bytedance.sdk.openadsdk.multipro.vDE.Eq()) {
            intent.putExtra("url", str);
            intent.putExtra("event_tag", str2);
            intent.putExtra("source", i);
            intent.putExtra("gecko_id", fep.kGI());
            if (!z2 || dv == null) {
                intent.putExtra("web_title", fep.qw());
            } else {
                intent.putExtra("web_title", dv.vDE());
                intent.putExtra("only_loading", dv.Is());
            }
            intent.putExtra("adid", fep.GVh());
            intent.putExtra("log_extra", fep.TO());
            intent.putExtra(TTAdConstant.MULTI_PROCESS_MATERIALMETA, fep.FWH().toString());
        } else {
            if (z2 && dv != null) {
                fep.ySz(dv.vDE());
                fep.Is(dv.Is());
            }
            fep.eV(str);
            fep.rJU(str2);
            fep.Is(i);
            intent.putExtra("meta_index", DaZ.Is().Is(fep));
        }
        if (fep.sLi() == 5 || fep.sLi() == 15 || fep.sLi() == 50) {
            com.bytedance.sdk.openadsdk.multipro.vDE.Is is2 = null;
            if (pAGNativeAd != null) {
                if (pAGNativeAd instanceof Is.C0089Is) {
                    is2 = ((Is.C0089Is) pAGNativeAd).rJU();
                } else if (pAGNativeAd instanceof com.bytedance.sdk.openadsdk.Is.vDE.Is.vDE) {
                    is2 = ((com.bytedance.sdk.openadsdk.Is.vDE.Is.vDE) pAGNativeAd).vDE();
                }
                if (is2 != null) {
                    intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, is2.Is().toString());
                }
            }
            if (!(is == null || !is.vDE() || (is2 = is.Eq()) == null)) {
                intent.putExtra(TTAdConstant.MULTI_PROCESS_DATA, is2.Is().toString());
            }
            if (is2 != null) {
                intent.putExtra("video_is_auto_play", is2.EM);
                if (sWS.EM()) {
                    is2.Is().toString();
                }
            }
        }
        return intent;
    }

    private static boolean Is(feP fep, boolean z) {
        if (z && fep != null && fep.tm() == 4) {
            return SSI.vDE(fep);
        }
        return false;
    }
}
