package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.EM.Eq;
import com.bytedance.sdk.openadsdk.core.model.EM;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.sWS.Eq.Is;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

public class eV {
    private static boolean Eq;
    private static WeakReference<feP> Is;
    private static long vDE;

    public static boolean Eq() {
        WeakReference<feP> weakReference = Is;
        if (weakReference == null || weakReference.get() == null) {
            return false;
        }
        Eq = true;
        return true;
    }

    public static void Is(feP fep) {
        EM Ucx = fep.Ucx();
        if (Ucx != null && !TextUtils.isEmpty(Ucx.Is())) {
            Is = new WeakReference<>(fep);
        }
    }

    private static void vDE(final long j) {
        feP fep;
        WeakReference<feP> weakReference = Is;
        if (weakReference != null && j > 0 && (fep = weakReference.get()) != null) {
            Eq.Is(System.currentTimeMillis(), fep, fep.Eq(), "store_duration", (Is) new Is() {
                public JSONObject Is() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
                    } catch (JSONException unused) {
                    }
                    return jSONObject;
                }
            });
            Is = null;
            Eq = false;
        }
    }

    public static void Is(long j) {
        vDE(j);
    }

    public static void Is() {
        if (Is != null && !Eq) {
            if (vDE > 0) {
                vDE(SystemClock.elapsedRealtime() - vDE);
            }
            Is = null;
            vDE = 0;
        }
    }

    public static void vDE() {
        if (Is != null && !Eq) {
            vDE = SystemClock.elapsedRealtime();
        }
    }
}
