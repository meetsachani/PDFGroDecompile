package com.bytedance.sdk.openadsdk.core.nO.rJU;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.Eq.vDE;
import com.bytedance.adsdk.ugeno.core.vZ;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.core.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.widget.eV;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

public class EM {
    /* access modifiers changed from: private */
    public boolean Bm;
    private final feP Da;
    private Eq EM;
    private Eq Eq;
    /* access modifiers changed from: private */
    public int Is = -1;
    private JSONObject PLq;
    private final String VH;
    private JSONArray YWK;
    private final Context bTR;
    private final JSONObject eAq;
    private Eq eV;
    private eV nO;
    private final String rJU = "UGenSwiperEvent";
    /* access modifiers changed from: private */
    public boolean sWS;
    /* access modifiers changed from: private */
    public int vDE = -1;
    /* access modifiers changed from: private */
    public boolean vZ;

    public EM(Context context, feP fep, String str, JSONObject jSONObject) {
        this.bTR = context;
        this.Da = fep;
        this.VH = str;
        this.eAq = jSONObject;
    }

    public JSONObject EM() {
        return this.PLq;
    }

    public void Eq() {
        int i;
        Eq eq = this.eV;
        if ((eq instanceof com.bytedance.adsdk.ugeno.Eq) && (i = this.Is) != -1) {
            ((com.bytedance.adsdk.ugeno.Eq) eq).Is(i + 1);
        }
    }

    public void vDE() {
        int i;
        Eq eq = this.eV;
        if ((eq instanceof com.bytedance.adsdk.ugeno.Eq) && (i = this.Is) != -1) {
            ((com.bytedance.adsdk.ugeno.Eq) eq).Is(i - 1);
        }
    }

    public void Is(Eq<View> eq) {
        Eq<View> EM2 = eq.EM("swiperLayout");
        this.eV = EM2;
        if (EM2 instanceof com.bytedance.adsdk.ugeno.Eq) {
            this.YWK = this.eAq.optJSONArray("dpa_data");
            this.Eq = eq.EM("swiperLeftArrow");
            this.EM = eq.EM("swiperRightArrow");
            ((com.bytedance.adsdk.ugeno.Eq) this.eV).Is((com.bytedance.adsdk.ugeno.rJU.Eq) new com.bytedance.adsdk.ugeno.rJU.Eq() {
                public void Is(boolean z, int i) {
                }

                public void Is(boolean z, int i, float f, int i2) {
                }

                public void Is(boolean z, int i, int i2, boolean z2, boolean z3) {
                    int unused = EM.this.vDE = i;
                    int unused2 = EM.this.Is = i2;
                    boolean unused3 = EM.this.vZ = z;
                    boolean unused4 = EM.this.Bm = z2;
                    boolean unused5 = EM.this.sWS = z3;
                    EM.this.Is(z, z2, z3);
                    EM.this.Is(i);
                }
            });
        }
    }

    public void Is() {
        Is(this.vZ, this.Bm, this.sWS);
    }

    /* access modifiers changed from: private */
    public void Is(boolean z, boolean z2, boolean z3) {
        Eq eq = this.Eq;
        if (eq != null && this.EM != null) {
            View PLq2 = eq.PLq();
            View PLq3 = this.EM.PLq();
            JSONArray jSONArray = this.YWK;
            if (jSONArray != null && jSONArray.length() == 1) {
                PLq2.setVisibility(8);
                PLq3.setVisibility(8);
            } else if (z) {
            } else {
                if (z2) {
                    if (PLq2 instanceof TextView) {
                        Is((TextView) PLq2, 90);
                    }
                    if (PLq3 instanceof TextView) {
                        Is((TextView) PLq3, 255);
                    }
                } else if (z3) {
                    if (PLq2 instanceof TextView) {
                        Is((TextView) PLq2, 255);
                    }
                    if (PLq3 instanceof TextView) {
                        Is((TextView) PLq3, 90);
                    }
                } else {
                    if (PLq2 instanceof TextView) {
                        Is((TextView) PLq2, 255);
                    }
                    if (PLq3 instanceof TextView) {
                        Is((TextView) PLq3, 255);
                    }
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(int i) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(FirebaseAnalytics.Param.INDEX, i);
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.EM.Eq.vDE(this.Da, this.VH, "carousel_show", jSONObject);
    }

    private void Is(TextView textView, int i) {
        int currentTextColor = textView.getCurrentTextColor();
        textView.setTextColor(Color.argb(i, Color.red(currentTextColor), Color.green(currentTextColor), Color.blue(currentTextColor)));
    }

    public void Is(eV eVVar) {
        this.nO = eVVar;
    }

    public boolean Is(vZ vZVar) {
        JSONObject optJSONObject;
        this.PLq = null;
        int i = this.vDE;
        if (!(i == -1 || i == 0)) {
            try {
                JSONObject Eq2 = vZVar.Eq();
                if (!(Eq2 == null || (optJSONObject = Eq2.optJSONObject("related_dpa_click")) == null)) {
                    boolean optBoolean = optJSONObject.optBoolean("enableOpenExternalUrl");
                    int optInt = optJSONObject.optInt("landingStyle");
                    if (optBoolean) {
                        if (optInt != -1) {
                            if (this.YWK != null) {
                                String Is2 = vDE.Is(optJSONObject.optString("url"), this.YWK.optJSONObject(this.vDE));
                                String Is3 = vDE.Is(optJSONObject.optString("fallback_url"), this.YWK.optJSONObject(this.vDE));
                                optJSONObject.put("url", Is2);
                                optJSONObject.put("fallback_url", Is3);
                                Is(optJSONObject, this.YWK.optJSONObject(this.vDE));
                            }
                            Is(optJSONObject, vZVar.Is().PLq());
                            return true;
                        }
                    }
                    return false;
                }
            } catch (Throwable th) {
                ySz.Eq("UGenSwiperEvent", th.getMessage());
            }
        }
        return false;
    }

    private void Is(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            JSONObject optJSONObject = jSONObject.optJSONObject("clickInfo");
            this.PLq = optJSONObject;
            if (optJSONObject != null) {
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    try {
                        this.PLq.putOpt(next, vDE.Is((String) this.PLq.opt(next), jSONObject2));
                    } catch (Throwable unused) {
                    }
                }
                try {
                    jSONObject.putOpt("clickInfo", this.PLq);
                } catch (Throwable unused2) {
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0008, code lost:
        if (r4 != 3) goto L_0x0026;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean Is(int r4, java.lang.String r5, java.lang.String r6) {
        /*
            r3 = this;
            r0 = 0
            r1 = 1
            if (r4 == r1) goto L_0x001f
            r2 = 2
            if (r4 == r2) goto L_0x000b
            r6 = 3
            if (r4 == r6) goto L_0x001f
            goto L_0x0026
        L_0x000b:
            boolean r4 = android.text.TextUtils.isEmpty(r5)
            if (r4 == 0) goto L_0x0018
            boolean r4 = android.text.TextUtils.isEmpty(r6)
            if (r4 == 0) goto L_0x0018
            goto L_0x0027
        L_0x0018:
            boolean r4 = com.bytedance.sdk.component.utils.ID.Is((java.lang.String) r6)
            if (r4 != 0) goto L_0x0026
            goto L_0x0027
        L_0x001f:
            boolean r4 = com.bytedance.sdk.component.utils.ID.Is((java.lang.String) r5)
            if (r4 != 0) goto L_0x0026
            goto L_0x0027
        L_0x0026:
            r0 = r1
        L_0x0027:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.nO.rJU.EM.Is(int, java.lang.String, java.lang.String):boolean");
    }

    private void Is(JSONObject jSONObject, View view) {
        if (Is(jSONObject.optInt("landingStyle"), jSONObject.optString("url"), jSONObject.optString("fallback_url"))) {
            JSONObject jSONObject2 = jSONObject;
            ID.Is(Is(view), this.bTR instanceof Activity, jSONObject2, this.Da, this.VH, sp.Is(this.VH), (WebView) null, this.nO);
        }
    }

    private Context Is(View view) {
        Activity Is2 = view != null ? com.bytedance.sdk.component.utils.vDE.Is(view) : null;
        return Is2 == null ? this.bTR : Is2;
    }
}
