package com.bytedance.sdk.openadsdk.core.nO.VH;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.EM.rJU;
import com.bytedance.adsdk.ugeno.core.PLq;
import com.bytedance.adsdk.ugeno.core.YWK;
import com.bytedance.adsdk.ugeno.core.eAq;
import com.bytedance.adsdk.ugeno.core.sWS;
import com.bytedance.adsdk.ugeno.core.vZ;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.nO.bTR.EM;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import org.json.JSONObject;

public class Is implements YWK, sWS {
    private Eq Eq;
    private Context Is;
    private eAq vDE;

    public Is(Context context) {
        this.Is = context;
    }

    /* access modifiers changed from: private */
    public void vDE(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, EM em) {
        this.vDE = new eAq(this.Is);
        Is();
        this.vDE.Is((sWS) this);
        this.vDE.Is((YWK) this);
        if (jSONObject != null && jSONObject2 != null) {
            try {
                Eq<View> Is2 = this.vDE.Is(jSONObject, jSONObject2, jSONObject3);
                this.Eq = Is2;
                if (Is2 != null) {
                    em.Is(Is2);
                } else if (em != null) {
                    em.Is(IronSourceError.ERROR_CAPPING_VALIDATION_FAILED, "ugen render fail");
                }
            } catch (UnsatisfiedLinkError unused) {
                if (em != null) {
                    em.Is(139, "ugen render yoga error");
                }
            } catch (NoClassDefFoundError unused2) {
                if (em != null) {
                    em.Is(138, "ugen render yoga error");
                }
            } catch (Throwable unused3) {
                if (em != null) {
                    em.Is(138, "ugen render error");
                }
            }
        } else if (em != null) {
            em.Is(Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, "template or data is null");
        }
    }

    public void Is(vZ vZVar, sWS.vDE vde, sWS.Is is) {
    }

    public void Is(Eq eq, MotionEvent motionEvent) {
    }

    public void Is(Eq eq, String str, rJU.Is is) {
    }

    public void Is(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, EM em) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            vDE(jSONObject, jSONObject2, jSONObject3, em);
            return;
        }
        final JSONObject jSONObject4 = jSONObject;
        final JSONObject jSONObject5 = jSONObject2;
        final JSONObject jSONObject6 = jSONObject3;
        final EM em2 = em;
        jT.Is((Runnable) new Runnable() {
            public void run() {
                Is.this.vDE(jSONObject4, jSONObject5, jSONObject6, em2);
            }
        });
    }

    private void Is() {
        PLq pLq = new PLq();
        pLq.Is(this.Is);
        this.vDE.Is("page", pLq);
    }
}
