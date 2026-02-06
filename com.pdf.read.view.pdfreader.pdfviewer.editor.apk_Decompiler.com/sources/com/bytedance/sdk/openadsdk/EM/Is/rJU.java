package com.bytedance.sdk.openadsdk.EM.Is;

import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.multipro.EM.Is;
import com.bytedance.sdk.openadsdk.sWS.Eq;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

public class rJU {
    public static AtomicInteger Da = new AtomicInteger(0);
    public static AtomicInteger EM = new AtomicInteger(0);
    public static AtomicInteger Eq = new AtomicInteger(0);
    public static AtomicInteger Is = new AtomicInteger(0);
    public static AtomicInteger VH = new AtomicInteger(0);
    public static AtomicInteger bTR = new AtomicInteger(0);
    public static AtomicInteger eV = new AtomicInteger(0);
    public static AtomicInteger rJU = new AtomicInteger(0);
    public static AtomicInteger vDE = new AtomicInteger(0);

    public static JSONObject EM() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("load_times", Is.get());
            jSONObject.put("load_success", vDE.get());
            jSONObject.put("load_fail", Eq.get());
            jSONObject.put("load_fail_in_background", VH.get());
            jSONObject.put("load_success_and_parse_success", EM.get());
            jSONObject.put("load_success_and_parse_fail", eV.get());
            jSONObject.put("load_success_and_no_ad", rJU.get());
            jSONObject.put("load_fail_by_no_net", bTR.get());
            jSONObject.put("load_fail_by_io", Da.get());
            jSONObject.put("load_get_ad_version", BuildConfig.VERSION_CODE);
            return jSONObject;
        } catch (Throwable unused) {
            return new JSONObject();
        }
    }

    public static void Eq() {
        try {
            Is.Is("tt_sdk_event_get_ad", "get_ad_event_key", EM().toString());
        } catch (Throwable unused) {
        }
    }

    public static void Is() {
        try {
            long Is2 = Is.Is("tt_sdk_event_get_ad", "get_ad_event_time_key", 0);
            int i = (Is2 > 0 ? 1 : (Is2 == 0 ? 0 : -1));
            if (i <= 0 || System.currentTimeMillis() - Is2 < SignalManager.TWENTY_FOUR_HOURS_MILLIS) {
                if (i <= 0 || Is2 > System.currentTimeMillis()) {
                    Is.Is("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
                }
                JSONObject jSONObject = new JSONObject(Is.vDE("tt_sdk_event_get_ad", "get_ad_event_key", ""));
                int optInt = jSONObject.optInt("load_get_ad_version", 0);
                if (optInt >= 5702) {
                    if (optInt < 5800 || optInt >= 5802) {
                        Is.addAndGet(jSONObject.optInt("load_times"));
                        vDE.addAndGet(jSONObject.optInt("load_success"));
                        Eq.addAndGet(jSONObject.optInt("load_fail"));
                        EM.addAndGet(jSONObject.optInt("load_success_and_parse_success"));
                        eV.addAndGet(jSONObject.optInt("load_success_and_parse_fail"));
                        rJU.addAndGet(jSONObject.optInt("load_success_and_no_ad"));
                        bTR.addAndGet(jSONObject.optInt("load_fail_by_no_net"));
                        Da.addAndGet(jSONObject.optInt("load_fail_by_io"));
                        VH.addAndGet(jSONObject.optInt("load_fail_in_background"));
                        return;
                    }
                }
                Is.Is("tt_sdk_event_get_ad");
                return;
            }
            vDE();
            Is.Is("tt_sdk_event_get_ad", "get_ad_event_time_key", Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable unused) {
        }
    }

    public static void eV() {
        try {
            if (!DeviceUtils.vDE()) {
                VH.incrementAndGet();
            }
        } catch (Throwable unused) {
        }
    }

    public static void vDE() {
        try {
            Eq.Is().Is("pangle_sdk_get_ad_track", Is.vDE("tt_sdk_event_get_ad", "get_ad_event_key", ""));
            Is.Is("tt_sdk_event_get_ad");
        } catch (Throwable unused) {
        }
    }

    public static void Is(int i, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            jSONObject.put("msg", str);
            Eq.Is().Is("pangle_sdk_client_load_error", jSONObject);
        } catch (Throwable unused) {
        }
    }
}
