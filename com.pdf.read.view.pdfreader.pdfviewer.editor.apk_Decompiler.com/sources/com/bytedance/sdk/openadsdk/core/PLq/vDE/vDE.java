package com.bytedance.sdk.openadsdk.core.PLq.vDE;

import com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq;
import org.json.JSONException;
import org.json.JSONObject;

public class vDE extends Eq implements Comparable<vDE> {
    private final float Is;

    public static class Is {
        private boolean EM = false;
        private Eq.C0076Eq Eq = Eq.C0076Eq.TRACKING_URL;
        private final String Is;
        private final float vDE;

        public Is(String str, float f) {
            this.Is = str;
            this.vDE = f;
        }

        public vDE Is() {
            return new vDE(this.vDE, this.Is, this.Eq, Boolean.valueOf(this.EM));
        }
    }

    public boolean Is(float f) {
        return this.Is <= f && !eV();
    }

    public void m_() {
        super.m_();
    }

    public JSONObject vDE() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("content", Eq());
        jSONObject.put("trackingFraction", (double) this.Is);
        return jSONObject;
    }

    private vDE(float f, String str, Eq.C0076Eq eq, Boolean bool) {
        super(str, eq, bool);
        this.Is = f;
    }

    /* renamed from: Is */
    public int compareTo(vDE vde) {
        if (vde == null) {
            return 1;
        }
        float f = this.Is;
        float f2 = vde.Is;
        if (f > f2) {
            return 1;
        }
        return f < f2 ? -1 : 0;
    }
}
