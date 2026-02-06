package com.bytedance.sdk.openadsdk.rJU;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.Da;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.YWK.Is;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.sWS.Eq;
import com.bytedance.sdk.openadsdk.sWS.Is.EM;
import com.bytedance.sdk.openadsdk.utils.by;
import com.ironsource.m5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

public class vDE {
    private static volatile vDE Is;
    /* access modifiers changed from: private */
    public int Da = 0;
    private volatile boolean EM = false;
    /* access modifiers changed from: private */
    public Is Eq = null;
    /* access modifiers changed from: private */
    public volatile long VH = 0;
    /* access modifiers changed from: private */
    public String bTR = "";
    private volatile HandlerThread eV = null;
    /* access modifiers changed from: private */
    public final Runnable nO = new Runnable() {
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                try {
                    if (Is.Is().eV()) {
                        Set<String> keySet = vDE.this.vDE.keySet();
                        if (keySet.size() > vDE.this.Da) {
                            int unused = vDE.this.Da = keySet.size();
                        }
                        HashSet hashSet = new HashSet(5);
                        ArrayList arrayList = new ArrayList(keySet.size());
                        arrayList.addAll(vDE.this.vDE.values());
                        Collections.sort(arrayList);
                        int i = 0;
                        while (i < arrayList.size() && i < 5) {
                            hashSet.add(((Is) arrayList.get(i)).vDE());
                            i++;
                        }
                        for (String str : keySet) {
                            Is is = (Is) vDE.this.vDE.get(str);
                            if (is != null) {
                                JSONObject Is2 = is.Is(jSONObject2);
                                if (hashSet.contains(str)) {
                                    jSONObject.put(str, Is2);
                                }
                            }
                        }
                        jSONObject.put("common", jSONObject2);
                        String unused2 = vDE.this.bTR = jSONObject.toString();
                        vDE vde = vDE.this;
                        vde.Is(vde.nO, (long) Is.Is().EM());
                    }
                    try {
                        if (vDE.this.Eq != null) {
                            jSONObject.put("common", vDE.this.Eq.Is(jSONObject2));
                        }
                    } catch (JSONException e) {
                        ySz.Eq(e.getMessage(), new Object[0]);
                    }
                    String unused3 = vDE.this.bTR = jSONObject.toString();
                    vDE vde2 = vDE.this;
                    vde2.Is(vde2.nO, (long) Is.Is().EM());
                } catch (JSONException e2) {
                    ySz.Eq(e2.getMessage(), new Object[0]);
                } catch (Throwable th) {
                    ySz.Eq(th.getMessage(), new Object[0]);
                }
            } catch (OutOfMemoryError e3) {
                ySz.Eq(e3.getMessage(), new Object[0]);
            }
        }
    };
    private volatile Handler rJU = null;
    /* access modifiers changed from: private */
    public final ConcurrentHashMap<String, Is> vDE = new ConcurrentHashMap<>();

    private vDE() {
    }

    private void eV() {
        if (!this.EM) {
            this.EM = true;
            Is(this.nO, (long) Is.Is().EM());
        }
    }

    private void EM() {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.VH > 10000) {
            Eq.Is("track_feature_result", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
                @Nullable
                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    long unused = vDE.this.VH = elapsedRealtime;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("msg", String.valueOf(vDE.this.Da));
                    return EM.vDE().Is("track_feature_result").vDE(jSONObject.toString());
                }
            });
        }
    }

    private Handler Eq() {
        if (this.eV == null || !this.eV.isAlive()) {
            synchronized (Bm.class) {
                try {
                    if (this.eV != null) {
                        if (!this.eV.isAlive()) {
                        }
                    }
                    this.eV = Da.Is("csj_feature", -1);
                    this.rJU = new Handler(this.eV.getLooper());
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (this.rJU == null) {
            synchronized (Bm.class) {
                try {
                    if (this.rJU == null) {
                        this.rJU = new Handler(this.eV.getLooper());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.rJU;
    }

    public void vDE() {
        try {
            if (Is.Is().Eq()) {
                Is((Runnable) new Runnable() {
                    public void run() {
                        if (Is.Is().eV()) {
                            for (String str : vDE.this.vDE.keySet()) {
                                Is is = (Is) vDE.this.vDE.get(str);
                                if (is != null) {
                                    is.Is();
                                }
                            }
                        } else if (vDE.this.Eq != null) {
                            vDE.this.Eq.Is();
                        }
                    }
                });
            }
        } catch (OutOfMemoryError e) {
            ySz.Eq(e.getMessage(), new Object[0]);
        }
    }

    private void Is(Runnable runnable) {
        if (!by.Is && runnable != null) {
            try {
                Eq().post(runnable);
            } catch (Throwable unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(Runnable runnable, long j) {
        if (!by.Is && runnable != null) {
            try {
                Eq().postDelayed(runnable, j);
            } catch (Throwable unused) {
            }
        }
    }

    public static vDE Is() {
        if (Is == null) {
            synchronized (com.bytedance.sdk.openadsdk.core.Eq.class) {
                try {
                    if (Is == null) {
                        Is = new vDE();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Is;
    }

    public void Is(JSONObject jSONObject) {
        if (Is.Is().Eq()) {
            try {
                jSONObject.put("feature_data", this.bTR);
                EM();
            } catch (JSONException e) {
                ySz.Eq(e.getMessage(), new Object[0]);
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(@NonNull String str, @NonNull String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (Is.Is().Eq()) {
                    eV();
                    if (Is.Is().eV()) {
                        Is is = this.vDE.get(str2);
                        if (is == null) {
                            is = new Is(str2);
                        }
                        is.Is(str, str3);
                        this.vDE.put(str2, is);
                        return;
                    }
                    if (this.Eq == null) {
                        this.Eq = new Is(str2);
                    }
                    this.Eq.Is(str, str3);
                }
            }
        } catch (OutOfMemoryError e) {
            ySz.Eq(e.getMessage(), new Object[0]);
        }
    }

    public void Is(@NonNull final String str, @NonNull final String str2, final String str3, String str4) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && Is.Is().Eq()) {
            if (m5.v.equals(str) || "click".equals(str) || "dislike".equals(str)) {
                Is((Runnable) new Runnable() {
                    public void run() {
                        vDE.this.Is(str, str2, str3);
                    }
                });
                return;
            }
            if (Is.Is().ID()) {
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                if (!"rewarded_video".equals(str4) && !"fullscreen_interstitial_ad".equals(str4) && !"open_ad".equals(str4)) {
                    return;
                }
            }
            if ("feed_play".equals(str) || "feed_pause".equals(str) || "feed_continue".equals(str) || "feed_over".equals(str) || "feed_break".equals(str) || "play_error".equals(str)) {
                Is((Runnable) new Runnable() {
                    public void run() {
                        vDE.this.Is(str, str2, str3);
                    }
                });
            }
        }
    }

    public void Is(@NonNull final String str, final feP fep) {
        if (!TextUtils.isEmpty(str) && Is.Is().Eq() && feP.eV(fep)) {
            if (Is.Is().ID() && fep.sYD() != 8 && fep.sYD() != 7 && fep.sYD() != 3) {
                return;
            }
            if ("videoPercent30".equals(str) || "videoForceBreak".equals(str)) {
                Is((Runnable) new Runnable() {
                    public void run() {
                        String Vf = fep.Vf();
                        String EX = fep.EX();
                        if (!TextUtils.isEmpty(Vf)) {
                            vDE.this.Is(str, Vf, EX);
                        }
                    }
                });
            }
        }
    }

    public void Is(@NonNull final String str, final feP fep, final String str2) {
        if (!TextUtils.isEmpty(str) && Is.Is().Eq()) {
            if ("landingStart".equals(str) || "landingFinish".equals(str) || "landingContinue".equals(str) || "landingPause".equals(str)) {
                Is((Runnable) new Runnable() {
                    public void run() {
                        feP fep = fep;
                        if (fep != null && !TextUtils.isEmpty(fep.Vf())) {
                            vDE vde = vDE.this;
                            String str = str;
                            String Vf = fep.Vf();
                            vde.Is(str, Vf, fep.EX() + str2);
                        }
                    }
                });
            }
        }
    }
}
