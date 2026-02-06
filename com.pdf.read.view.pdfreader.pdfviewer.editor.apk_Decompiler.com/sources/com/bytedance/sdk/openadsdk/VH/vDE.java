package com.bytedance.sdk.openadsdk.VH;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.eV.YWK;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.uQ.EM;
import com.bytedance.sdk.openadsdk.uQ.Eq;
import com.bytedance.sdk.openadsdk.uQ.vDE.Is;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.x4;
import oOOO0O0O.o00oO0o.C3038OoooO;
import org.json.JSONObject;

public class vDE<T> implements YWK<T> {
    /* access modifiers changed from: private */
    public final feP EM;
    private final YWK<T> Eq;
    private final long Is = SystemClock.elapsedRealtime();
    /* access modifiers changed from: private */
    public final String vDE;

    public vDE(final feP fep, String str, YWK<T> ywk) {
        this.Eq = ywk;
        this.EM = fep;
        this.vDE = str;
        if (EM.vDE()) {
            Eq.Is((EM) new EM() {
                public Is generatorModel() {
                    Is cWbN6pumKk = C3038OoooO.cWbN6pumKk("load_img");
                    feP fep = fep;
                    if (fep != null) {
                        cWbN6pumKk.Eq(fep.vW(x4.f));
                        cWbN6pumKk.EM(sp.Eq(fep.sYD()));
                    }
                    cWbN6pumKk.Is(BuildConfig.VERSION_NAME);
                    return cWbN6pumKk;
                }
            });
        }
    }

    public void Is(PLq<T> pLq) {
        YWK<T> ywk = this.Eq;
        if (ywk != null) {
            ywk.Is(pLq);
        }
        if (this.EM != null) {
            final long elapsedRealtime = SystemClock.elapsedRealtime() - this.Is;
            final int bTR = pLq.bTR() / 1024;
            final int i = pLq.rJU() ? 1 : 0;
            com.bytedance.sdk.openadsdk.sWS.Eq.Is("load_image_success", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
                @Nullable
                public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
                    jSONObject.put("url", vDE.this.vDE);
                    jSONObject.put("preload_size", bTR);
                    jSONObject.put("local_cache", i);
                    jSONObject.put("image_mode", vDE.this.EM.sLi());
                    jSONObject.put("use_new_img", EM.vDE() ? 1 : 0);
                    return com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().Is("load_image_success").Is(vDE.this.EM.sYD()).vDE(jSONObject.toString());
                }
            });
            if (EM.vDE()) {
                Eq.vDE(new EM() {
                    public Is generatorModel() {
                        Is cWbN6pumKk = C3038OoooO.cWbN6pumKk("load_img");
                        if (vDE.this.EM != null) {
                            cWbN6pumKk.Eq(vDE.this.EM.vW(x4.f));
                            cWbN6pumKk.EM(sp.Eq(vDE.this.EM.sYD()));
                        }
                        cWbN6pumKk.Is(BuildConfig.VERSION_NAME);
                        return cWbN6pumKk;
                    }
                });
            }
        }
    }

    public void Is(int i, String str, @Nullable Throwable th) {
        YWK<T> ywk = this.Eq;
        if (ywk != null) {
            ywk.Is(i, str, th);
        }
        feP fep = this.EM;
        if (fep != null) {
            if (!TextUtils.isEmpty(sp.Is(fep))) {
                final long elapsedRealtime = SystemClock.elapsedRealtime() - this.Is;
                final int i2 = i;
                final Throwable th2 = th;
                final String str2 = str;
                com.bytedance.sdk.openadsdk.sWS.Eq.Is("load_image_error", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
                    @Nullable
                    public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, elapsedRealtime);
                        jSONObject.put("url", vDE.this.vDE);
                        jSONObject.put("error_code", i2);
                        Throwable th = th2;
                        if (th instanceof NullPointerException) {
                            ApmHelper.reportCustomError("image load fail", "image_load", th);
                        }
                        jSONObject.put("error_message", str2);
                        jSONObject.put("image_mode", vDE.this.EM.sLi());
                        jSONObject.put("use_new_img", EM.vDE() ? 1 : 0);
                        return com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().Is("load_image_error").Is(vDE.this.EM.sYD()).vDE(jSONObject.toString());
                    }
                });
            }
            if (EM.vDE()) {
                Eq.Eq(new EM() {
                    public Is generatorModel() {
                        Is cWbN6pumKk = C3038OoooO.cWbN6pumKk("load_img");
                        if (vDE.this.EM != null) {
                            cWbN6pumKk.Eq(vDE.this.EM.vW(x4.f));
                            cWbN6pumKk.EM(sp.Eq(vDE.this.EM.sYD()));
                        }
                        cWbN6pumKk.Is(BuildConfig.VERSION_NAME);
                        return cWbN6pumKk;
                    }
                });
            }
        }
    }
}
