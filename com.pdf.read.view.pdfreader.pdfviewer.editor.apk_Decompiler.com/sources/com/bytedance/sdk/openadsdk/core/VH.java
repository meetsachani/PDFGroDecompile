package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.Eq.nO;
import com.bytedance.sdk.openadsdk.core.Eq.bTR;
import com.bytedance.sdk.openadsdk.core.eAq.Eq.Eq;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.multipro.EM.EM;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import com.bytedance.sdk.openadsdk.utils.DaZ;
import com.bytedance.sdk.openadsdk.utils.eAq;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class VH {
    public static vZ Is = null;
    private static boolean uQ = false;
    public static final Set<String> vDE = new HashSet<String>() {
        {
            add("8025677");
            add("5001121");
        }
    };
    private Bitmap Bm;
    private boolean Da;
    private boolean Dv;
    @NonNull
    private String EM;
    private boolean Eq;
    private volatile ConcurrentHashMap<String, bTR.Is> HO;
    private String ID;
    private int PLq;
    @Nullable
    private String VH;
    private int YWK;
    private int bTR;
    private boolean eAq;
    private String eV;
    private Eq feP;
    @Nullable
    private String nO;
    @NonNull
    private String rJU;
    private Integer sWS;
    private boolean vZ;
    private String ySz;

    public static class Is {
        /* access modifiers changed from: private */
        public static final VH Is = new VH();
    }

    public static void DaZ() {
    }

    public static boolean Xfp() {
        return uQ;
    }

    public static int eV() {
        try {
            String Is2 = Is("domain_index", Long.MAX_VALUE);
            if (!TextUtils.isEmpty(Is2)) {
                return Integer.valueOf(Is2).intValue();
            }
            return 0;
        } catch (Throwable th) {
            th.getMessage();
            return 0;
        }
    }

    public static int rJU() {
        try {
            String Is2 = Is("config_fail_times", Long.MAX_VALUE);
            if (!TextUtils.isEmpty(Is2)) {
                return Integer.valueOf(Is2).intValue();
            }
            return 0;
        } catch (Throwable th) {
            th.getMessage();
            return 0;
        }
    }

    @NonNull
    public static VH vDE() {
        return Is.Is;
    }

    @Nullable
    public String Bm() {
        return vDE.Eq() ? EM.vDE("sp_global_file", "keywords", (String) null) : this.VH;
    }

    @NonNull
    public String Da() {
        if (TextUtils.isEmpty(this.rJU)) {
            this.rJU = Is(uQ.Is());
        }
        return this.rJU;
    }

    public boolean Dv() {
        return vDE.contains(this.EM);
    }

    @Nullable
    public String EM() {
        if (TextUtils.isEmpty(this.EM)) {
            String Is2 = Is("app_id", Long.MAX_VALUE);
            if (!TextUtils.isEmpty(Is2)) {
                this.EM = Is2;
            }
        }
        return this.EM;
    }

    public boolean Eq() {
        return EM.Is("sp_global_file", "sdk_activate_init", true);
    }

    public String HO() {
        if (!TextUtils.isEmpty(this.ySz)) {
            return this.ySz;
        }
        String Is2 = eAq.Is();
        this.ySz = Is2;
        if (!TextUtils.isEmpty(Is2)) {
            return this.ySz;
        }
        String valueOf = String.valueOf(System.currentTimeMillis());
        eAq.Is(valueOf);
        this.ySz = valueOf;
        return valueOf;
    }

    public Bitmap ID() {
        return vDE.Eq() ? com.bytedance.sdk.component.utils.EM.Is(EM.vDE("sp_global_file", "pause_icon", (String) null)) : this.Bm;
    }

    public int PLq() {
        return this.YWK;
    }

    public String SSI() {
        return vDE.Eq() ? EM.vDE("sp_global_file", "adx_id", "") : this.ID;
    }

    public int VH() {
        if (vDE.Eq()) {
            return EM.Is("sp_global_icon_id", "icon_id", 0);
        }
        return this.bTR;
    }

    public Eq YWK() {
        if (this.feP == null) {
            this.feP = new Eq(10, 8);
        }
        return this.feP;
    }

    public String bTR() {
        String str = this.eV;
        if (str != null) {
            return str;
        }
        String Is2 = Is("mediation_info", Long.MAX_VALUE);
        this.eV = Is2;
        if (Is2 == null) {
            this.eV = "";
        }
        return this.eV;
    }

    public boolean eAq() {
        int i = this.YWK;
        return i < -1 || i > 1;
    }

    public boolean feP() {
        return "com.union_test.internationad".equals(sp.rJU());
    }

    public void iEF() {
        try {
            if (this.HO != null && this.HO.size() == 0) {
                this.HO = null;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public int nO() {
        Integer num = this.sWS;
        if (num != null) {
            return num.intValue();
        }
        return EM.Is("sp_global_privacy", "tt_gdpr", -1);
    }

    @Nullable
    public String sWS() {
        return vDE.Eq() ? EM.vDE("sp_global_file", "extra_data", (String) null) : this.nO;
    }

    public boolean uQ() {
        return true;
    }

    public boolean vZ() {
        return vDE.Eq() ? EM.Is("sp_global_file", "is_paid", false) : this.Da;
    }

    public boolean ySz() {
        return "5001121".contains(this.EM);
    }

    private VH() {
        this.Eq = false;
        this.PLq = 0;
        this.eAq = true;
        this.vZ = false;
        this.Bm = null;
        this.sWS = null;
        this.YWK = -1;
        this.HO = null;
    }

    private static void PLq(String str) {
        if (!TextUtils.isEmpty(str) && str.length() > 1000) {
            vZ vZVar = Is;
            if (vZVar != null) {
                vZVar.fail(4000, "Data is very long, the longest is 1000");
            }
            ySz.Eq("TTAD.GlobalInfo", "Data is very long, the longest is 1000");
        }
    }

    private static JSONObject eAq(String str) {
        String vDE2 = EM.vDE("sp_global_file", str, (String) null);
        if (TextUtils.isEmpty(vDE2)) {
            return null;
        }
        try {
            return new JSONObject(vDE2);
        } catch (JSONException e) {
            ySz.Eq("TTAD.GlobalInfo", e.getMessage());
            return null;
        }
    }

    public void Eq(int i) {
        if (vDE.Eq()) {
            EM.Is("sp_global_icon_id", "icon_id", Integer.valueOf(i));
        }
        this.bTR = i;
    }

    public void vDE(boolean z) {
        EM.Is("sp_global_file", "sdk_activate_init", Boolean.valueOf(z));
    }

    public static void Is(vZ vZVar) {
        Is = vZVar;
    }

    public static void vDE(int i) {
        if (i >= 0) {
            Is("config_fail_times", String.valueOf(i));
        }
    }

    /* access modifiers changed from: private */
    public void VH(String str) {
        if (!TextUtils.isEmpty(this.nO)) {
            try {
                HashMap hashMap = new HashMap();
                JSONArray jSONArray = new JSONArray(this.nO);
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    if (optJSONObject != null) {
                        String optString = optJSONObject.optString("name");
                        if (!TextUtils.isEmpty(optString)) {
                            hashMap.put(optString, optJSONObject);
                        }
                    }
                }
                JSONArray jSONArray2 = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    JSONObject optJSONObject2 = jSONArray2.optJSONObject(i2);
                    if (optJSONObject2 != null) {
                        String optString2 = optJSONObject2.optString("name");
                        String optString3 = optJSONObject2.optString("value");
                        if (!TextUtils.isEmpty(optString2) && !TextUtils.isEmpty(optString3)) {
                            hashMap.put(optString2, optJSONObject2);
                        }
                    }
                }
                Collection<JSONObject> values = hashMap.values();
                JSONArray jSONArray3 = new JSONArray();
                for (JSONObject put : values) {
                    jSONArray3.put(put);
                }
                this.nO = jSONArray3.toString();
            } catch (Throwable th) {
                th.getMessage();
            }
        } else {
            this.nO = str;
        }
        if (vDE.Eq()) {
            EM.Is("sp_global_file", "extra_data", this.nO);
        }
    }

    private static void nO(String str) {
        vZ vZVar;
        if (TextUtils.isEmpty(str) && (vZVar = Is) != null) {
            vZVar.fail(4000, "appid cannot be empty");
        }
        ySz.Eq("TTAD.GlobalInfo", "appid cannot be empty");
    }

    public void Da(String str) {
        if (vDE.Eq()) {
            EM.Is("sp_global_file", "adx_id", str);
        }
        this.ID = str;
    }

    public boolean Is() {
        return this.Dv;
    }

    public void vDE(String str) {
        this.eV = str;
        if (!TextUtils.isEmpty(str)) {
            Is("mediation_info", str);
        }
    }

    public static boolean bTR(String str) {
        if (!TextUtils.isEmpty(str) && DaZ.Is && !str.contains("sp_full_screen_video") && !str.contains("sp_reward_video") && !str.contains("tt_openad") && !str.contains("pag_sp_bad_par")) {
            return true;
        }
        return false;
    }

    public void Eq(@Nullable final String str) {
        PLq(str);
        if (jT.rJU()) {
            Bm.vDE().post(new Runnable() {
                public void run() {
                    VH.this.VH(str);
                }
            });
        } else {
            VH(str);
        }
    }

    public void Is(boolean z) {
        this.Dv = z;
    }

    public void eV(int i) {
        this.YWK = i;
    }

    public void rJU(int i) {
        if (vDE.Eq()) {
            EM.Is("sp_global_file", "title_bar_theme", Integer.valueOf(i));
        }
        this.PLq = i;
    }

    public static void Is(int i) {
        if (i >= 0) {
            Is("domain_index", String.valueOf(i));
        }
    }

    public void EM(final int i) {
        if (i == 1) {
            i = 0;
        } else if (i == 0) {
            i = 1;
        }
        if (i == 0 || i == 1 || i == -1) {
            final Integer num = this.sWS;
            if (num == null || num.intValue() != i) {
                this.sWS = Integer.valueOf(i);
                if (!jT.rJU()) {
                    Is(num, i);
                } else {
                    Bm.vDE().post(new Runnable() {
                        public void run() {
                            VH.this.Is(num, i);
                        }
                    });
                }
            }
        }
    }

    public bTR.Is eV(String str) {
        try {
            if (this.HO == null || str == null) {
                return null;
            }
            return this.HO.get(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public void Is(@NonNull String str) {
        nO(str);
        this.EM = str;
        if (!TextUtils.isEmpty(str)) {
            Is("app_id", str);
            vZ.eC().EM(7);
        }
    }

    public void rJU(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (vDE.Eq()) {
                nO.Is(6, str);
            } else if (this.HO != null) {
                this.HO.remove(str);
            }
        } catch (Throwable unused) {
        }
    }

    public void Eq(boolean z) {
        this.Eq = z;
    }

    public static Pair<String, Long> EM(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject eAq2 = eAq(str);
            if (eAq2 == null) {
                return null;
            }
            return new Pair<>(eAq2.getString("value"), Long.valueOf(eAq2.getLong("time")));
        } catch (JSONException e) {
            ySz.Eq("TTAD.GlobalInfo", e.getMessage());
            return null;
        }
    }

    private String Is(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    /* access modifiers changed from: private */
    public void Is(Integer num, int i) {
        if (num != null) {
            EM.Is("sp_global_privacy", "tt_gdpr", Integer.valueOf(i));
            vZ.eC().Is(4, true);
        } else if (EM.Is("sp_global_privacy", "tt_gdpr", -1) != i) {
            EM.Is("sp_global_privacy", "tt_gdpr", Integer.valueOf(i));
            vZ.eC().Is(4, true);
        }
    }

    public static void Is(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("value", str2);
                jSONObject.put("time", System.currentTimeMillis());
                EM.Is("sp_global_file", str, jSONObject.toString());
            } catch (JSONException e) {
                ySz.Eq("TTAD.GlobalInfo", e.getMessage());
            }
        }
    }

    public static String Is(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject eAq2 = eAq(str);
            if (eAq2 == null) {
                return null;
            }
            if (System.currentTimeMillis() - eAq2.getLong("time") <= j) {
                return eAq2.getString("value");
            }
            return null;
        } catch (JSONException e) {
            ySz.Eq("TTAD.GlobalInfo", e.getMessage());
        }
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void Is(java.lang.String r3, com.bytedance.sdk.openadsdk.core.Eq.bTR.Is r4) {
        /*
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch:{  }
            if (r0 != 0) goto L_0x0035
            if (r4 == 0) goto L_0x0035
            boolean r0 = com.bytedance.sdk.openadsdk.multipro.vDE.Eq()     // Catch:{  }
            if (r0 == 0) goto L_0x0013
            r0 = 6
            com.bytedance.sdk.openadsdk.Eq.nO.Is(r0, r3, r4)     // Catch:{  }
            return
        L_0x0013:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.openadsdk.core.Eq.bTR$Is> r0 = r2.HO     // Catch:{ all -> 0x0035 }
            if (r0 != 0) goto L_0x002c
            java.lang.Class<com.bytedance.sdk.openadsdk.core.VH> r0 = com.bytedance.sdk.openadsdk.core.VH.class
            monitor-enter(r0)     // Catch:{ all -> 0x0035 }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.openadsdk.core.Eq.bTR$Is> r1 = r2.HO     // Catch:{ all -> 0x0026 }
            if (r1 != 0) goto L_0x0028
            java.util.concurrent.ConcurrentHashMap r1 = new java.util.concurrent.ConcurrentHashMap     // Catch:{ all -> 0x0026 }
            r1.<init>()     // Catch:{ all -> 0x0026 }
            r2.HO = r1     // Catch:{ all -> 0x0026 }
            goto L_0x0028
        L_0x0026:
            r3 = move-exception
            goto L_0x002a
        L_0x0028:
            monitor-exit(r0)     // Catch:{ all -> 0x0026 }
            goto L_0x002c
        L_0x002a:
            monitor-exit(r0)     // Catch:{ all -> 0x0035 }
            throw r3     // Catch:{ all -> 0x0035 }
        L_0x002c:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.openadsdk.core.Eq.bTR$Is> r0 = r2.HO     // Catch:{ all -> 0x0035 }
            if (r0 == 0) goto L_0x0035
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.sdk.openadsdk.core.Eq.bTR$Is> r0 = r2.HO     // Catch:{ all -> 0x0035 }
            r0.put(r3, r4)     // Catch:{ all -> 0x0035 }
        L_0x0035:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.VH.Is(java.lang.String, com.bytedance.sdk.openadsdk.core.Eq.bTR$Is):void");
    }
}
