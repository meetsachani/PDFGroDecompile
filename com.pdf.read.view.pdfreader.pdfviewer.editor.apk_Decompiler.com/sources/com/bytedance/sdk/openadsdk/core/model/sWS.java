package com.bytedance.sdk.openadsdk.core.model;

import android.text.TextUtils;
import org.json.JSONObject;

public class sWS {
    private Is Is;

    public sWS(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject != null && (optJSONObject = jSONObject.optJSONObject("easy_playable")) != null) {
            this.Is = new Is(optJSONObject.optJSONObject("components"));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x000b, code lost:
        r1 = (r1 = r1.Uy()).Is;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean Is(com.bytedance.sdk.openadsdk.core.model.feP r1) {
        /*
            r0 = 0
            if (r1 != 0) goto L_0x0004
            return r0
        L_0x0004:
            com.bytedance.sdk.openadsdk.core.model.sWS r1 = r1.Uy()
            if (r1 != 0) goto L_0x000b
            return r0
        L_0x000b:
            com.bytedance.sdk.openadsdk.core.model.sWS$Is r1 = r1.Is
            if (r1 == 0) goto L_0x0017
            boolean r1 = r1.Is()
            if (r1 == 0) goto L_0x0017
            r1 = 1
            return r1
        L_0x0017:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.model.sWS.Is(com.bytedance.sdk.openadsdk.core.model.feP):boolean");
    }

    public static Is vDE(feP fep) {
        sWS Uy;
        if (fep == null || (Uy = fep.Uy()) == null) {
            return null;
        }
        return Uy.Is;
    }

    public static class Is {
        C0082Is Is;
        C0082Is vDE;

        /* renamed from: com.bytedance.sdk.openadsdk.core.model.sWS$Is$Is  reason: collision with other inner class name */
        public static class C0082Is {
            String Is;

            public C0082Is(JSONObject jSONObject) {
                if (jSONObject != null) {
                    this.Is = jSONObject.optString("entry");
                }
            }

            public boolean Is() {
                return !TextUtils.isEmpty(this.Is);
            }
        }

        public Is(JSONObject jSONObject) {
            if (jSONObject != null) {
                if (jSONObject.has("vertical")) {
                    this.Is = new C0082Is(jSONObject.optJSONObject("vertical"));
                }
                if (jSONObject.has("horizontal")) {
                    this.vDE = new C0082Is(jSONObject.optJSONObject("horizontal"));
                }
            }
        }

        public boolean Is() {
            C0082Is is = this.vDE;
            if (is != null && is.Is()) {
                return true;
            }
            C0082Is is2 = this.Is;
            if (is2 == null || !is2.Is()) {
                return false;
            }
            return true;
        }

        public String Is(boolean z) {
            if (z) {
                C0082Is is = this.Is;
                if (is != null) {
                    return is.Is;
                }
                return "";
            }
            C0082Is is2 = this.vDE;
            if (is2 != null) {
                return is2.Is;
            }
            return "";
        }
    }
}
