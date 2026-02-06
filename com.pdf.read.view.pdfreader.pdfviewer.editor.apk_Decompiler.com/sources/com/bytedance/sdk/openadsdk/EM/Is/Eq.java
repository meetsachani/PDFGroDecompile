package com.bytedance.sdk.openadsdk.EM.Is;

import android.content.Context;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.settings.rJU;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.SSI;
import com.bytedance.sdk.openadsdk.utils.iEF;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.bytedance.sdk.openadsdk.utils.zN;
import com.ironsource.d9;
import com.ironsource.fl;
import com.ironsource.ne;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import oOOO0O0O.oO0OooOO.C8027R7N8DF4OVS;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class Eq {
    private final boolean EM;
    private final Context Eq;
    private long Is;
    private final String eV;
    private int vDE;

    public static class Is {
        /* access modifiers changed from: private */
        public static final Eq Is = new Eq();
    }

    private int EM() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / 3600000;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }

    private boolean Eq() {
        try {
            return new File("/system/bin/su").exists() || new File("/system/xbin/su").exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public static Eq Is() {
        return Is.Is;
    }

    private String eV() {
        return DeviceUtils.Eq(this.Eq) ? C8027R7N8DF4OVS.o0000Oo : DeviceUtils.vDE(this.Eq) ? "android_pad" : "android";
    }

    private String rJU() {
        StringBuilder sb = new StringBuilder();
        try {
            if (SSI.eV()) {
                sb.append("MIUI-");
            } else if (SSI.vDE()) {
                sb.append("FLYME-");
            } else {
                String Bm = SSI.Bm();
                if (SSI.Is(Bm)) {
                    sb.append("EMUI-");
                }
                if (!TextUtils.isEmpty(Bm)) {
                    sb.append(Bm);
                    sb.append("-");
                }
            }
            sb.append(Build.VERSION.INCREMENTAL);
        } catch (Throwable unused) {
        }
        return sb.toString();
    }

    public List<com.bytedance.sdk.openadsdk.EM.Is> vDE(List<com.bytedance.sdk.openadsdk.EM.Is> list) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.EM.Is next : list) {
            try {
                JSONObject Eq2 = next.Eq();
                Eq2.putOpt("_ad_staging_flag", 1);
                arrayList.add(new com.bytedance.sdk.openadsdk.EM.Is(next.Is, Eq2));
            } catch (Exception e) {
                ySz.Eq("AdLogParamsGenerate", e.getMessage());
            }
        }
        return arrayList;
    }

    private Eq() {
        this.EM = Eq();
        this.Eq = uQ.Is().getApplicationContext();
        this.eV = eV();
    }

    public String Is(List<com.bytedance.sdk.openadsdk.EM.Is> list) {
        String str;
        if (list.size() <= 0 || list.get(0) == null || list.get(0).Eq() == null) {
            str = "";
        } else {
            str = list.get(0).Eq().optString("app_log_url");
        }
        return sp.eV(str);
    }

    private void Is(com.bytedance.sdk.openadsdk.EM.Is is, boolean z) {
        String str;
        if (is != null) {
            if (z) {
                try {
                    str = is.Eq().optJSONObject("params").optString("log_extra", "");
                } catch (Exception e) {
                    ySz.Eq("AdLogParamsGenerate", "getInfoFromLogExtra exception", e.getMessage());
                    return;
                }
            } else {
                str = is.Eq().optString("log_extra", "");
            }
            long Is2 = feP.Is(str);
            int EM2 = feP.EM(str);
            if (Is2 == 0) {
                Is2 = this.Is;
            }
            this.Is = Is2;
            if (EM2 == 0) {
                EM2 = this.vDE;
            }
            this.vDE = EM2;
        }
    }

    public JSONObject vDE() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(ne.c0, sp.EM());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_version", sp.Da());
            jSONObject.put("sim_op", Is(this.Eq));
            jSONObject.put("root", this.EM ? 1 : 0);
            jSONObject.put("timezone", EM());
            jSONObject.put("access", iEF.Is(this.Eq));
            jSONObject.put(ne.E, d9.d);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("device_type", this.eV);
            jSONObject.put("device_model", Build.MODEL);
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put("resolution", Ayh.eV(this.Eq) + "x" + Ayh.Eq(this.Eq));
            jSONObject.put("display_density", Is(Ayh.VH(this.Eq)));
            jSONObject.put("density_dpi", Ayh.VH(this.Eq));
            jSONObject.put(fl.f4760b, "1371");
            jSONObject.put("device_id", eAq.Is(this.Eq));
            jSONObject.put("rom", rJU());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("ut", this.vDE);
            jSONObject.put("uid", this.Is);
            jSONObject.put("google_aid", com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().vDE());
            jSONObject.put("locale_language", DeviceUtils.EM());
            jSONObject.put("screen_bright", Math.ceil((double) (DeviceUtils.eV() * 10.0f)) / 10.0d);
            jSONObject.put("is_screen_off", DeviceUtils.vDE() ^ true ? 1 : 0);
            rJU EM2 = uQ.EM();
            jSONObject.put("force_language", com.bytedance.sdk.component.utils.iEF.Is(this.Eq, "tt_choose_language"));
            if (EM2.hi("mnc")) {
                jSONObject.put("mnc", zN.Eq());
            }
            if (EM2.hi("mcc")) {
                jSONObject.put("mcc", zN.vDE());
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public JSONObject Is(List<com.bytedance.sdk.openadsdk.EM.Is> list, long j, JSONObject jSONObject, boolean z) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Is(list.get(0), z);
            jSONObject2.put("header", jSONObject);
            JSONArray jSONArray = new JSONArray();
            for (com.bytedance.sdk.openadsdk.EM.Is Is2 : list) {
                jSONArray.put(Is2.Is(z));
            }
            if (z) {
                jSONObject2.put("event_v3", jSONArray);
                jSONObject2.put("magic_tag", "ss_app_log");
            } else {
                jSONObject2.put(NotificationCompat.CATEGORY_EVENT, jSONArray);
            }
            jSONObject2.put("_gen_time", j);
            jSONObject2.put("local_time", j / 1000);
        } catch (JSONException unused) {
        }
        return jSONObject2;
    }

    public List<com.bytedance.sdk.openadsdk.EM.Is> Is(List<com.bytedance.sdk.openadsdk.EM.Is> list, boolean z) {
        ArrayList arrayList = new ArrayList();
        for (com.bytedance.sdk.openadsdk.EM.Is next : list) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject Eq2 = next.Eq();
                jSONObject.putOpt(NotificationCompat.CATEGORY_EVENT, Eq2.optString("label"));
                long optLong = Eq2.optLong("event_ts", System.currentTimeMillis());
                jSONObject.putOpt("local_time_ms", Long.valueOf(optLong));
                jSONObject.putOpt("datetime", com.bytedance.sdk.openadsdk.EM.rJU.Eq.format(new Date(optLong)));
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> keys = Eq2.keys();
                while (keys.hasNext()) {
                    String next2 = keys.next();
                    if (!TextUtils.equals(next2, "label")) {
                        jSONObject2.putOpt(next2, Eq2.opt(next2));
                    }
                }
                if (z) {
                    jSONObject2.putOpt("_ad_staging_flag", 3);
                }
                jSONObject.putOpt("params", jSONObject2);
                arrayList.add(new com.bytedance.sdk.openadsdk.EM.rJU(next.Is, jSONObject));
            } catch (Exception e) {
                ySz.Eq("AdLogParamsGenerate", e.getMessage());
            }
        }
        return arrayList;
    }

    private String Is(Context context) {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            return telephonyManager.getSimOperator();
        } catch (Throwable unused) {
            return "";
        }
    }

    private String Is(int i) {
        if (i == 120) {
            return "ldpi";
        }
        if (i == 160) {
            return "mdpi";
        }
        if (i == 240) {
            return "hdpi";
        }
        if (i == 320) {
            return "xhdpi";
        }
        if (i == 480) {
            return "xxhdpi";
        }
        if (i != 640) {
            return "mdpi";
        }
        return "xxxhdpi";
    }
}
