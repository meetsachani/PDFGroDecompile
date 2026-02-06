package com.bytedance.sdk.openadsdk.core.nO.rJU;

import com.bytedance.adsdk.ugeno.core.ID;
import com.bytedance.sdk.component.adexpress.vDE.vZ;
import org.json.JSONObject;

public class Is extends vZ {
    private float EM;
    private float Eq;
    private JSONObject Is;
    private ID vDE;

    /* renamed from: com.bytedance.sdk.openadsdk.core.nO.rJU.Is$Is  reason: collision with other inner class name */
    public static class C0085Is extends vZ.Is {
        /* access modifiers changed from: private */
        public float EM;
        /* access modifiers changed from: private */
        public float Eq;
        /* access modifiers changed from: private */
        public JSONObject Is;
        /* access modifiers changed from: private */
        public ID vDE;

        public C0085Is vDE(float f) {
            this.EM = f;
            return this;
        }

        public C0085Is Is(JSONObject jSONObject) {
            this.Is = jSONObject;
            return this;
        }

        /* renamed from: vDE */
        public Is Is() {
            return new Is(this);
        }

        public C0085Is Is(ID id) {
            this.vDE = id;
            return this;
        }

        public C0085Is Is(float f) {
            this.Eq = f;
            return this;
        }
    }

    public Is(C0085Is is) {
        super(is);
        this.Is = is.Is;
        this.vDE = is.vDE;
        this.Eq = is.Eq;
        this.EM = is.EM;
    }

    public ID Tf() {
        return this.vDE;
    }

    public float aW() {
        return this.Eq;
    }

    public JSONObject by() {
        return this.Is;
    }

    public float vW() {
        return this.EM;
    }
}
