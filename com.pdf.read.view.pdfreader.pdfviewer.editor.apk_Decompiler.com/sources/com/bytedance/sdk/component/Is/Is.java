package com.bytedance.sdk.component.Is;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.Is.bTR;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.json.JSONObject;

public abstract class Is {
    private final Map<String, bTR> Da = new HashMap();
    protected Handler EM = new Handler(Looper.getMainLooper());
    protected Da Eq;
    protected Context Is;
    bTR bTR;
    protected String eV;
    protected volatile boolean rJU = false;
    protected vZ vDE;

    public abstract Context Is(nO nOVar);

    public abstract String Is();

    public abstract void Is(String str);

    public void invokeMethod(final String str) {
        if (!this.rJU) {
            this.EM.post(new Runnable() {
                public void run() {
                    YWK ywk;
                    if (!Is.this.rJU) {
                        try {
                            ywk = Is.this.Is(new JSONObject(str));
                        } catch (Exception unused) {
                            ywk = null;
                        }
                        if (YWK.Is(ywk)) {
                            Objects.toString(ywk);
                            if (ywk != null) {
                                Is.this.vDE(Xfp.Is((Throwable) new ID(ywk.Is, "Failed to parse invocation.")), ywk);
                                return;
                            }
                            return;
                        }
                        Is.this.Is(ywk);
                    }
                }
            });
        }
    }

    public void vDE() {
        this.bTR.Is();
        for (bTR Is2 : this.Da.values()) {
            Is2.Is();
        }
        this.EM.removeCallbacksAndMessages((Object) null);
        this.rJU = true;
    }

    public abstract void vDE(nO nOVar);

    public void Is(String str, YWK ywk) {
        Is(str);
    }

    public final void Is(YWK ywk) {
        String Is2;
        if (!this.rJU && (Is2 = Is()) != null) {
            bTR vDE2 = vDE(ywk.bTR);
            if (vDE2 == null) {
                ywk.toString();
                if (this.vDE != null) {
                    Is();
                }
                vDE(Xfp.Is((Throwable) new ID(-4, C2371HISPj7KHQ7.OooO0oO(new StringBuilder("Namespace "), ywk.bTR, " unknown."))), ywk);
                return;
            }
            rJU rju = new rJU();
            rju.vDE = Is2;
            rju.Is = this.Is;
            rju.Eq = vDE2;
            try {
                bTR.Is Is3 = vDE2.Is(ywk, rju);
                if (Is3 == null) {
                    ywk.toString();
                    if (this.vDE != null) {
                        Is();
                    }
                    vDE(Xfp.Is((Throwable) new ID(-2, "Function " + ywk.EM + " is not registered.")), ywk);
                    return;
                }
                if (Is3.Is) {
                    vDE(Is3.vDE, ywk);
                }
                if (this.vDE != null) {
                    Is();
                }
            } catch (Exception e) {
                ywk.toString();
                vDE(Xfp.Is((Throwable) e), ywk);
            }
        }
    }

    public final void vDE(String str, YWK ywk) {
        JSONObject jSONObject;
        if (!this.rJU && !TextUtils.isEmpty(ywk.rJU)) {
            if (!str.startsWith("{") || !str.endsWith("}")) {
                VH.Is(new IllegalArgumentException("Illegal callback data: ".concat(str)));
            }
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception unused) {
                jSONObject = new JSONObject();
            }
            Is(sWS.Is().Is("__msg_type", "callback").Is("__callback_id", ywk.rJU).Is("__params", jSONObject).vDE(), ywk);
        }
    }

    private bTR vDE(String str) {
        if (TextUtils.equals(str, this.eV) || TextUtils.isEmpty(str)) {
            return this.bTR;
        }
        return this.Da.get(str);
    }

    public final void Is(nO nOVar, feP fep) {
        this.Is = Is(nOVar);
        this.Eq = nOVar.EM;
        this.vDE = nOVar.VH;
        this.bTR = new bTR(nOVar, this, fep);
        this.eV = nOVar.PLq;
        vDE(nOVar);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:20|21) */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        r0 = r8.optString("params");
     */
    /* JADX WARNING: Missing exception handler attribute for start block: B:20:0x0042 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.bytedance.sdk.component.Is.YWK Is(org.json.JSONObject r8) {
        /*
            r7 = this;
            java.lang.String r0 = "params"
            boolean r1 = r7.rJU
            r2 = 0
            if (r1 == 0) goto L_0x0008
            return r2
        L_0x0008:
            java.lang.String r1 = "__callback_id"
            java.lang.String r1 = r8.optString(r1)
            java.lang.String r3 = "func"
            java.lang.String r3 = r8.optString(r3)
            java.lang.String r4 = r7.Is()
            if (r4 != 0) goto L_0x001b
            return r2
        L_0x001b:
            java.lang.String r2 = "__msg_type"
            java.lang.String r2 = r8.getString(r2)     // Catch:{ JSONException -> 0x007d }
            java.lang.String r4 = ""
            java.lang.Object r5 = r8.opt(r0)     // Catch:{ all -> 0x0042 }
            if (r5 == 0) goto L_0x003b
            boolean r4 = r5 instanceof org.json.JSONObject     // Catch:{ all -> 0x0042 }
            if (r4 == 0) goto L_0x0034
            org.json.JSONObject r5 = (org.json.JSONObject) r5     // Catch:{ all -> 0x0042 }
            java.lang.String r0 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0042 }
            goto L_0x0046
        L_0x0034:
            boolean r4 = r5 instanceof java.lang.String     // Catch:{ all -> 0x0042 }
            if (r4 == 0) goto L_0x003d
            r4 = r5
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0042 }
        L_0x003b:
            r0 = r4
            goto L_0x0046
        L_0x003d:
            java.lang.String r4 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0042 }
            goto L_0x003b
        L_0x0042:
            java.lang.String r0 = r8.optString(r0)     // Catch:{ JSONException -> 0x007d }
        L_0x0046:
            java.lang.String r4 = "JSSDK"
            java.lang.String r4 = r8.getString(r4)     // Catch:{ JSONException -> 0x007d }
            java.lang.String r5 = "namespace"
            java.lang.String r5 = r8.optString(r5)     // Catch:{ JSONException -> 0x007d }
            java.lang.String r6 = "__iframe_url"
            java.lang.String r8 = r8.optString(r6)     // Catch:{ JSONException -> 0x007d }
            com.bytedance.sdk.component.Is.YWK$Is r6 = com.bytedance.sdk.component.Is.YWK.Is()     // Catch:{ JSONException -> 0x007d }
            com.bytedance.sdk.component.Is.YWK$Is r4 = r6.Is((java.lang.String) r4)     // Catch:{ JSONException -> 0x007d }
            com.bytedance.sdk.component.Is.YWK$Is r2 = r4.vDE((java.lang.String) r2)     // Catch:{ JSONException -> 0x007d }
            com.bytedance.sdk.component.Is.YWK$Is r2 = r2.Eq((java.lang.String) r3)     // Catch:{ JSONException -> 0x007d }
            com.bytedance.sdk.component.Is.YWK$Is r0 = r2.EM((java.lang.String) r0)     // Catch:{ JSONException -> 0x007d }
            com.bytedance.sdk.component.Is.YWK$Is r0 = r0.eV((java.lang.String) r1)     // Catch:{ JSONException -> 0x007d }
            com.bytedance.sdk.component.Is.YWK$Is r0 = r0.rJU((java.lang.String) r5)     // Catch:{ JSONException -> 0x007d }
            com.bytedance.sdk.component.Is.YWK$Is r8 = r0.bTR((java.lang.String) r8)     // Catch:{ JSONException -> 0x007d }
            com.bytedance.sdk.component.Is.YWK r8 = r8.Is()     // Catch:{ JSONException -> 0x007d }
            return r8
        L_0x007d:
            r8 = -1
            com.bytedance.sdk.component.Is.YWK r8 = com.bytedance.sdk.component.Is.YWK.Is(r1, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.Is.Is.Is(org.json.JSONObject):com.bytedance.sdk.component.Is.YWK");
    }
}
