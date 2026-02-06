package com.bytedance.sdk.openadsdk.core.nO.EM;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.EM.rJU;
import com.bytedance.adsdk.ugeno.core.YWK;
import com.bytedance.adsdk.ugeno.core.sWS;
import com.bytedance.adsdk.ugeno.core.vZ;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import com.bytedance.sdk.openadsdk.core.nO.bTR.EM;
import com.bytedance.sdk.openadsdk.utils.jT;
import org.json.JSONObject;

public class Is implements YWK, sWS {
    private YWK EM;
    private C0083Is Eq;
    private final Context Is;
    private Eq<View> vDE;

    /* renamed from: com.bytedance.sdk.openadsdk.core.nO.EM.Is$Is  reason: collision with other inner class name */
    public interface C0083Is {
        void Is(vZ vZVar);
    }

    public Is(Context context) {
        this.Is = context;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:8|(1:10)|11|(3:13|14|15)|16|17|(2:19|24)(1:25)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:16:0x0042 */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void vDE(org.json.JSONObject r4, org.json.JSONObject r5, com.bytedance.sdk.openadsdk.core.nO.bTR.EM r6) {
        /*
            r3 = this;
            r0 = 3000(0xbb8, float:4.204E-42)
            com.bytedance.adsdk.ugeno.core.eAq r1 = new com.bytedance.adsdk.ugeno.core.eAq     // Catch:{ Exception -> 0x0019 }
            android.content.Context r2 = r3.Is     // Catch:{ Exception -> 0x0019 }
            r1.<init>(r2)     // Catch:{ Exception -> 0x0019 }
            com.bytedance.adsdk.ugeno.vDE.Eq r4 = r1.Is((org.json.JSONObject) r4)     // Catch:{ Exception -> 0x0019 }
            r3.vDE = r4     // Catch:{ Exception -> 0x0019 }
            if (r4 != 0) goto L_0x001c
            if (r6 == 0) goto L_0x001b
            java.lang.String r4 = "ugen render fail"
            r6.Is(r0, r4)     // Catch:{ Exception -> 0x0019 }
            goto L_0x001b
        L_0x0019:
            r4 = move-exception
            goto L_0x004d
        L_0x001b:
            return
        L_0x001c:
            android.view.View r4 = r4.PLq()     // Catch:{ Exception -> 0x0019 }
            if (r4 == 0) goto L_0x002a
            com.bytedance.sdk.openadsdk.core.nO.EM.Is$2 r2 = new com.bytedance.sdk.openadsdk.core.nO.EM.Is$2     // Catch:{ Exception -> 0x0019 }
            r2.<init>()     // Catch:{ Exception -> 0x0019 }
            r4.setOnClickListener(r2)     // Catch:{ Exception -> 0x0019 }
        L_0x002a:
            r1.Is((com.bytedance.adsdk.ugeno.core.sWS) r3)     // Catch:{ Exception -> 0x0019 }
            r1.Is((com.bytedance.adsdk.ugeno.core.YWK) r3)     // Catch:{ Exception -> 0x0019 }
            if (r5 == 0) goto L_0x0042
            java.lang.String r4 = "language"
            java.lang.String r2 = com.bytedance.sdk.openadsdk.core.eAq.vDE()     // Catch:{ JSONException -> 0x0042 }
            r5.put(r4, r2)     // Catch:{ JSONException -> 0x0042 }
            java.lang.String r4 = "os"
            java.lang.String r2 = "Android"
            r5.put(r4, r2)     // Catch:{ JSONException -> 0x0042 }
        L_0x0042:
            r1.vDE((org.json.JSONObject) r5)     // Catch:{ Exception -> 0x0019 }
            if (r6 == 0) goto L_0x004c
            com.bytedance.adsdk.ugeno.vDE.Eq<android.view.View> r4 = r3.vDE
            r6.Is(r4)
        L_0x004c:
            return
        L_0x004d:
            if (r6 == 0) goto L_0x0064
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "ugen render fail exception is"
            r5.<init>(r1)
            java.lang.String r4 = r4.getMessage()
            r5.append(r4)
            java.lang.String r4 = r5.toString()
            r6.Is(r0, r4)
        L_0x0064:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.nO.EM.Is.vDE(org.json.JSONObject, org.json.JSONObject, com.bytedance.sdk.openadsdk.core.nO.bTR.EM):void");
    }

    public void Is(Eq eq, String str, rJU.Is is) {
    }

    public void Is(final JSONObject jSONObject, final JSONObject jSONObject2, final EM em) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            vDE(jSONObject, jSONObject2, em);
        } else {
            jT.Is((Runnable) new Runnable() {
                public void run() {
                    Is.this.vDE(jSONObject, jSONObject2, em);
                }
            });
        }
    }

    public void Is(C0083Is is) {
        this.Eq = is;
    }

    public void Is(YWK ywk) {
        this.EM = ywk;
    }

    public void Is(vZ vZVar, sWS.vDE vde, sWS.Is is) {
        C0083Is is2;
        if (vZVar != null) {
            if ((vZVar.vDE() == 1 || vZVar.vDE() == 4) && (is2 = this.Eq) != null) {
                is2.Is(vZVar);
            }
            if (vde != null && vZVar.EM() != null) {
                vde.Is(vZVar.EM());
            }
        }
    }

    public void Is(Eq eq, MotionEvent motionEvent) {
        YWK ywk = this.EM;
        if (ywk != null) {
            ywk.Is(eq, motionEvent);
        }
    }
}
