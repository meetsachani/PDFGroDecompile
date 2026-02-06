package com.bytedance.sdk.openadsdk.core.settings;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.Da.Da;
import com.bytedance.sdk.component.bTR.vDE.EM;
import com.bytedance.sdk.component.utils.SSI;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.ID.vDE;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.eAq;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.zN;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.sWS.Is.eV;
import com.bytedance.sdk.openadsdk.uQ.Eq;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.feP;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.d9;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.download.Command;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O0OOoO.C3798Wja3o2vx62;
import org.json.JSONObject;

public class PLq extends Da {
    private final Set<eV> Eq;
    /* access modifiers changed from: private */
    public final Is Is;
    private final nO vDE;

    public interface Is {
        void Is(boolean z);
    }

    public PLq(Is is, nO nOVar, eV... eVVarArr) {
        super("SetF");
        HashSet hashSet = new HashSet();
        this.Eq = hashSet;
        this.Is = is;
        this.vDE = nOVar;
        hashSet.addAll(Arrays.asList(eVVarArr));
    }

    private JSONObject vDE(JSONObject jSONObject) {
        return com.bytedance.sdk.component.utils.Is.Is(jSONObject);
    }

    public void run() {
        Log.d("TTAD.SdkSettingsFetch", "Start Try");
        int Is2 = SSI.Is(uQ.Is(), 0);
        if (Is2 == 0) {
            Log.d("TTAD.SdkSettingsFetch", "No net");
            this.Is.Is(false);
            return;
        }
        JSONObject Is3 = Is(Is2);
        EM vDE2 = vDE.Is().vDE().vDE();
        try {
            vDE2.vDE(com.bytedance.sdk.openadsdk.Da.EM.Is(vDE2, sp.Is("/api/ad/union/sdk/settings/", false, true)));
            vDE2.vDE(Command.HTTP_HEADER_USER_AGENT, sp.EM());
        } catch (Exception unused) {
        }
        String jSONObject = vDE(Is3).toString();
        if (uQ.EM().UYW() && zN.Is().EM() == 1) {
            sp.Is("Pangle_Debug_Mode", jSONObject, uQ.Is());
        }
        vDE2.Is(jSONObject, uQ.EM().YWK());
        vDE2.Is(6);
        vDE2.Is("setting");
        Eq.Is((com.bytedance.sdk.openadsdk.uQ.EM) new com.bytedance.sdk.openadsdk.uQ.EM() {
            public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                return C3038OoooO.cWbN6pumKk("settings_fetch");
            }
        });
        vDE2.Is((com.bytedance.sdk.component.bTR.Is.Is) new com.bytedance.sdk.component.bTR.Is.Is() {
            /* JADX WARNING: Can't wrap try/catch for region: R(8:17|(2:19|(3:21|22|23))|24|25|26|27|28|30) */
            /* JADX WARNING: Failed to process nested try/catch */
            /* JADX WARNING: Missing exception handler attribute for start block: B:24:0x005e */
            /* JADX WARNING: Missing exception handler attribute for start block: B:26:0x0067 */
            /* Code decompiled incorrectly, please refer to instructions dump. */
            public void Is(com.bytedance.sdk.component.bTR.vDE.Eq r7, com.bytedance.sdk.component.bTR.vDE r8) {
                /*
                    r6 = this;
                    int r0 = r8.Is()
                    java.lang.String r1 = r8.EM()
                    com.bytedance.sdk.openadsdk.core.settings.rJU r2 = com.bytedance.sdk.openadsdk.core.uQ.EM()
                    boolean r2 = r2.UYW()
                    r3 = 1
                    if (r2 == 0) goto L_0x0026
                    com.bytedance.sdk.openadsdk.core.hi r2 = com.bytedance.sdk.openadsdk.core.zN.Is()
                    int r2 = r2.EM()
                    if (r2 != r3) goto L_0x0026
                    java.lang.String r2 = "Pangle_Debug_Mode"
                    android.content.Context r4 = com.bytedance.sdk.openadsdk.core.uQ.Is()
                    com.bytedance.sdk.openadsdk.utils.sp.Is((java.lang.String) r2, (java.lang.String) r1, (android.content.Context) r4)
                L_0x0026:
                    boolean r2 = r8.rJU()
                    if (r2 == 0) goto L_0x008c
                    boolean r2 = android.text.TextUtils.isEmpty(r1)
                    if (r2 != 0) goto L_0x008c
                    r2 = 0
                    org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0039 }
                    r4.<init>(r1)     // Catch:{ JSONException -> 0x0039 }
                    goto L_0x003a
                L_0x0039:
                    r4 = r2
                L_0x003a:
                    if (r4 == 0) goto L_0x009d
                    java.lang.String r1 = "cypher"
                    r5 = -1
                    int r1 = r4.optInt(r1, r5)
                    if (r1 == r5) goto L_0x009d
                    r7 = 3
                    if (r1 != r7) goto L_0x005e
                    java.lang.String r7 = "message"
                    java.lang.String r7 = r4.optString(r7)
                    java.lang.String r2 = com.bytedance.sdk.component.utils.Is.Eq(r7)
                    boolean r7 = android.text.TextUtils.isEmpty(r2)
                    if (r7 != 0) goto L_0x005e
                    org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ all -> 0x005e }
                    r7.<init>(r2)     // Catch:{ all -> 0x005e }
                    r4 = r7
                L_0x005e:
                    java.util.Map r7 = r8.Eq()     // Catch:{ all -> 0x0067 }
                    com.bytedance.sdk.openadsdk.core.settings.PLq r8 = com.bytedance.sdk.openadsdk.core.settings.PLq.this     // Catch:{ all -> 0x0067 }
                    r8.Is(r2, r7)     // Catch:{ all -> 0x0067 }
                L_0x0067:
                    com.bytedance.sdk.openadsdk.core.settings.PLq r7 = com.bytedance.sdk.openadsdk.core.settings.PLq.this     // Catch:{ all -> 0x0082 }
                    r7.Is((org.json.JSONObject) r4)     // Catch:{ all -> 0x0082 }
                    com.bytedance.sdk.openadsdk.core.settings.rJU r7 = com.bytedance.sdk.openadsdk.core.uQ.EM()     // Catch:{ all -> 0x0082 }
                    long r0 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0082 }
                    r7.Is((long) r0)     // Catch:{ all -> 0x0082 }
                    com.bytedance.sdk.openadsdk.core.settings.PLq$2$1 r7 = new com.bytedance.sdk.openadsdk.core.settings.PLq$2$1     // Catch:{ all -> 0x0082 }
                    r7.<init>()     // Catch:{ all -> 0x0082 }
                    com.bytedance.sdk.openadsdk.uQ.Eq.vDE(r7)     // Catch:{ all -> 0x0082 }
                    com.bytedance.sdk.openadsdk.utils.feP.vDE()     // Catch:{ all -> 0x0082 }
                L_0x0082:
                    com.bytedance.sdk.openadsdk.core.settings.PLq r7 = com.bytedance.sdk.openadsdk.core.settings.PLq.this
                    com.bytedance.sdk.openadsdk.core.settings.PLq$Is r7 = r7.Is
                    r7.Is(r3)
                    return
                L_0x008c:
                    com.bytedance.sdk.openadsdk.core.settings.PLq$2$2 r1 = new com.bytedance.sdk.openadsdk.core.settings.PLq$2$2
                    r1.<init>()
                    com.bytedance.sdk.openadsdk.uQ.Eq.Eq(r1)
                    if (r7 == 0) goto L_0x009d
                    java.lang.String r1 = r7.EM()
                    com.bytedance.sdk.openadsdk.utils.feP.Is(r1)
                L_0x009d:
                    boolean r1 = r8.rJU()
                    if (r1 != 0) goto L_0x00b0
                    java.lang.String r7 = r7.EM()
                    java.lang.String r8 = r8.vDE()
                    java.lang.String r1 = "settings_fetch"
                    com.bytedance.sdk.openadsdk.sWS.Is.eV.Is(r1, r7, r0, r8)
                L_0x00b0:
                    com.bytedance.sdk.openadsdk.core.settings.PLq r7 = com.bytedance.sdk.openadsdk.core.settings.PLq.this
                    com.bytedance.sdk.openadsdk.core.settings.PLq$Is r7 = r7.Is
                    r8 = 0
                    r7.Is(r8)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.settings.PLq.AnonymousClass2.Is(com.bytedance.sdk.component.bTR.vDE.Eq, com.bytedance.sdk.component.bTR.vDE):void");
            }

            public void Is(com.bytedance.sdk.component.bTR.vDE.Eq eq, IOException iOException) {
                PLq.this.Is.Is(false);
                Eq.Eq(new com.bytedance.sdk.openadsdk.uQ.EM() {
                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                        return C3038OoooO.cWbN6pumKk("settings_fetch");
                    }
                });
                if (eq != null) {
                    feP.Is(eq.EM());
                    eV.Is("settings_fetch", eq.EM(), -1, iOException != null ? iOException.getMessage() : null);
                }
            }
        });
        com.bytedance.sdk.openadsdk.core.PLq.vDE(eAq.Is(uQ.Is()));
        DeviceUtils.PLq();
    }

    /* access modifiers changed from: private */
    public void Is(String str, Map<String, String> map) {
        int i = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                HashMap hashMap = new HashMap();
                for (Map.Entry next : map.entrySet()) {
                    String str2 = (String) next.getKey();
                    if (str2 != null) {
                        hashMap.put(str2.toLowerCase(Locale.US), next.getValue());
                    }
                }
                int parseInt = Integer.parseInt((String) hashMap.get("active-control"));
                long parseLong = Long.parseLong((String) hashMap.get("ts"));
                String str3 = (String) hashMap.get("pst");
                String HISPj7KHQ7 = C3798Wja3o2vx62.HISPj7KHQ7(str + parseInt + parseLong);
                if (HISPj7KHQ7 != null && HISPj7KHQ7.equalsIgnoreCase(str3)) {
                    i = parseInt;
                }
            }
        } catch (Throwable unused) {
        }
        VH.Is(i);
    }

    public static JSONObject Is(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            rJU EM = uQ.EM();
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("device_city", sp.Dv());
            com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(jSONObject);
            jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, VH.vDE().nO());
            jSONObject.put("pa_consent", VH.vDE().PLq());
            if (EM.hi("mcc")) {
                jSONObject.put("mcc", com.bytedance.sdk.openadsdk.utils.zN.vDE());
            }
            Context Is2 = uQ.Is();
            jSONObject.put("conn_type", sp.bTR(i));
            jSONObject.put(ne.E, 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("aos_api_level", Build.VERSION.SDK_INT);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("language", eAq.vDE());
            jSONObject.put("time_zone", sp.HO());
            jSONObject.put("package_name", sp.rJU());
            jSONObject.put(d9.h.L, sp.Is() ? 1 : 2);
            jSONObject.put("app_version", sp.Da());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("uuid", eAq.Eq(Is2));
            String EM2 = VH.vDE().EM();
            if (EM2 != null) {
                jSONObject.put("app_id", EM2);
            }
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", currentTimeMillis);
            String str = "";
            if (EM2 != null) {
                str = EM2.concat(String.valueOf(currentTimeMillis)).concat(BuildConfig.VERSION_NAME);
            }
            jSONObject.put("req_sign", com.bytedance.sdk.component.utils.eV.Is(str));
            jSONObject.put("tcstring", vZ.Eq(Is2));
            jSONObject.put("tcf_gdpr", vZ.vDE(Is2));
            jSONObject.put("lmt", DeviceUtils.Eq());
            jSONObject.put("locale_language", DeviceUtils.EM());
            jSONObject.put("channel", d9.h.Z);
            JSONObject eV = EM.eV();
            if (eV != null) {
                jSONObject.put("digest", eV);
            }
            jSONObject.put("data_time", EM.rJU());
            jSONObject.put("app_set_id_scope", EM.vDE());
            jSONObject.put("app_set_id", EM.Eq());
            jSONObject.put("installed_source", EM.EM());
            if (EM.hi(ne.T0)) {
                jSONObject.put("did", eAq.Is(uQ.Is()));
            }
            jSONObject.put(ne.T0, com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().vDE());
            String bTR = VH.vDE().bTR();
            if (!TextUtils.isEmpty(bTR)) {
                jSONObject.put("mediation", bTR);
            }
            jSONObject.put("device", DeviceUtils.Is(Is2, true));
            jSONObject.put("adx_id", VH.vDE().SSI());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public boolean Is(@NonNull JSONObject jSONObject) {
        this.vDE.Is(jSONObject);
        for (eV next : this.Eq) {
            if (next != null) {
                next.Is(jSONObject);
            }
        }
        return this.vDE.Eq;
    }

    public static boolean Is() {
        return BinderPoolService.Is;
    }
}
