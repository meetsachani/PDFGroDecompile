package com.bytedance.sdk.openadsdk.core.PLq.vDE;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.utils.SSI;
import com.bytedance.sdk.openadsdk.core.PLq.vDE.Is;
import com.bytedance.sdk.openadsdk.core.PLq.vDE.vDE;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

public class Eq {
    /* access modifiers changed from: private */
    public static final Map<String, vDE> eV = new ConcurrentHashMap();
    private static final AtomicBoolean rJU = new AtomicBoolean(false);
    private boolean EM;
    private boolean Eq;
    private final String Is;
    private C0076Eq vDE;

    /* renamed from: com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq$Eq  reason: collision with other inner class name */
    public enum C0076Eq {
        TRACKING_URL,
        QUARTILE_EVENT
    }

    public static class Is {
        private boolean Eq = false;
        private final String Is;
        private C0076Eq vDE = C0076Eq.TRACKING_URL;

        public Is(String str) {
            this.Is = str;
        }

        public Is Is(boolean z) {
            this.Eq = z;
            return this;
        }

        public Eq Is() {
            return new Eq(this.Is, this.vDE, Boolean.valueOf(this.Eq));
        }
    }

    public static class vDE {
        float Eq;
        String Is;
        feP vDE;

        public vDE(String str, feP fep) {
            this(str, fep, -1.0f);
        }

        public vDE(String str, feP fep, float f) {
            this.Is = str;
            this.vDE = fep;
            this.Eq = f;
        }
    }

    static {
        SSI.Is((SSI.Is) new SSI.Is() {
            public void Is(Context context, Intent intent, boolean z, int i) {
                if (i != 0 && Eq.eV.size() > 0) {
                    Eq.vDE();
                }
            }
        }, uQ.Is());
    }

    public Eq(String str, C0076Eq eq, Boolean bool) {
        this.Is = str;
        this.vDE = eq;
        this.Eq = bool.booleanValue();
    }

    public static void vDE(@NonNull List<Eq> list, @Nullable com.bytedance.sdk.openadsdk.core.PLq.Is.Is is, @Nullable long j, @Nullable String str) {
        Is(list, is, j, str, (vDE) null);
    }

    public boolean EM() {
        return this.Eq;
    }

    public String Eq() {
        return this.Is;
    }

    public boolean eV() {
        return this.EM;
    }

    public void m_() {
        this.EM = true;
    }

    public static List<Is> Eq(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new Is.C0077Is(optJSONObject.optString("content"), optJSONObject.optLong("trackingMilliseconds", 0)).Is());
                }
            }
        }
        return arrayList;
    }

    public static List<String> Is(@NonNull List<Eq> list, @Nullable com.bytedance.sdk.openadsdk.core.PLq.Is.Is is, @Nullable long j, @Nullable String str) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (Eq next : list) {
            if (next != null && (!next.eV() || next.EM())) {
                arrayList.add(next.Eq());
                next.m_();
            }
        }
        return new com.bytedance.sdk.openadsdk.core.PLq.Eq.Eq(arrayList).Is(is).Is(j).Is(str).Is();
    }

    /* access modifiers changed from: private */
    public static void vDE() {
        if (rJU.compareAndSet(false, true)) {
            Map<String, vDE> map = eV;
            HashSet hashSet = new HashSet(map.entrySet());
            map.clear();
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (entry != null) {
                    Is((String) entry.getKey(), (vDE) entry.getValue(), true);
                }
            }
            rJU.set(false);
        }
    }

    /* access modifiers changed from: private */
    public static void vDE(boolean z, String str, String str2, vDE vde, String str3, boolean z2) {
        final vDE vde2 = vde;
        final boolean z3 = z;
        final String str4 = str;
        final String str5 = str3;
        final boolean z4 = z2;
        final String str6 = str2;
        com.bytedance.sdk.openadsdk.EM.Eq.Is((Da) new Da("dsp_track_link_result") {
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", vde2.Is);
                    jSONObject.put("success", z3);
                    if (!TextUtils.isEmpty(str4)) {
                        jSONObject.put("description", str4);
                    }
                    jSONObject.put("url", str5);
                    float f = vde2.Eq;
                    if (f >= 0.0f) {
                        jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, ((double) Math.round(f * 100.0f)) / 100.0d);
                    }
                    if (z4) {
                        jSONObject.put("retry", true);
                    }
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.EM.Eq.vDE(vde2.vDE, str6, "dsp_track_link_result", jSONObject);
            }
        });
    }

    public static List<vDE> vDE(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new vDE.Is(optJSONObject.optString("content"), (float) optJSONObject.optDouble("trackingFraction", 0.0d)).Is());
                }
            }
        }
        return arrayList;
    }

    public static void Is(@NonNull List<Eq> list, @Nullable com.bytedance.sdk.openadsdk.core.PLq.Is.Is is, @Nullable long j, @Nullable String str, vDE vde) {
        Is(Is(list, is, j, str), vde);
    }

    public static void Is(List<String> list, vDE vde) {
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            if (!TextUtils.isEmpty(str)) {
                Is(str, vde, false);
            }
        }
    }

    private static void Is(final String str, final vDE vde, final boolean z) {
        com.bytedance.sdk.component.bTR.vDE.vDE Eq2 = com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().Eq();
        if (Eq2 != null) {
            Eq2.Is(true);
            Eq2.vDE(str);
            Eq2.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.Is() {
                public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, com.bytedance.sdk.component.bTR.vDE vde) {
                    boolean z;
                    vDE vde2 = vde;
                    if (vde2 != null && vde2.vDE != null) {
                        String str = null;
                        if (vde == null || !vde.rJU()) {
                            z = false;
                            if (vde != null) {
                                str = vde.Is() + ":" + vde.vDE();
                                if (!z && (vde.Is() <= 300 || vde.Is() >= 400)) {
                                    Eq.eV.put(str, vde);
                                }
                            }
                        } else {
                            z = true;
                        }
                        Eq.vDE(z, str, sp.Eq(vde.vDE.WE()), vde, str, z);
                        if (vde != null && vde.Is() == 200 && Eq.eV.size() > 0) {
                            Eq.vDE();
                        }
                    }
                }

                public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, IOException iOException) {
                    feP fep;
                    vDE vde = vde;
                    if (!(vde == null || (fep = vde.vDE) == null)) {
                        Eq.vDE(false, iOException != null ? iOException.getMessage() : null, sp.Eq(fep.WE()), vde, str, z);
                    }
                    if (!z && vde != null) {
                        Eq.eV.put(str, vde);
                    }
                }
            });
        }
    }

    public static JSONArray Is(List<Eq> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            jSONArray.put(list.get(i).Eq());
        }
        return jSONArray;
    }

    public static List<Eq> Is(JSONArray jSONArray) {
        return Is(jSONArray, false);
    }

    public static List<Eq> Is(JSONArray jSONArray, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String optString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    arrayList.add(new Is(optString).Is(z).Is());
                }
            }
        }
        return arrayList;
    }
}
