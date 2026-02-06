package com.bytedance.sdk.openadsdk.multipro.vDE;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

public class Is {
    public boolean EM;
    public boolean Eq;
    public boolean Is;
    public long bTR;
    public long eV;
    public long rJU;
    public boolean vDE;

    /* renamed from: com.bytedance.sdk.openadsdk.multipro.vDE.Is$Is  reason: collision with other inner class name */
    public interface C0089Is {
        Is rJU();
    }

    public Is EM(boolean z) {
        this.Eq = z;
        return this;
    }

    public Is Eq(boolean z) {
        this.vDE = z;
        return this;
    }

    public Is Is(boolean z) {
        this.EM = z;
        return this;
    }

    public Is vDE(boolean z) {
        this.Is = z;
        return this;
    }

    public Is Eq(long j) {
        this.bTR = j;
        return this;
    }

    public Is Is(long j) {
        this.eV = j;
        return this;
    }

    public Is vDE(long j) {
        this.rJU = j;
        return this;
    }

    public JSONObject Is() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.Is);
            jSONObject.put("isFromVideoDetailPage", this.vDE);
            jSONObject.put("isFromDetailPage", this.Eq);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.eV);
            jSONObject.put("totalPlayDuration", this.rJU);
            jSONObject.put("currentPlayPosition", this.bTR);
            jSONObject.put("isAutoPlay", this.EM);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static Is Is(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        Is is = new Is();
        is.vDE(jSONObject.optBoolean("isCompleted"));
        is.Eq(jSONObject.optBoolean("isFromVideoDetailPage"));
        is.EM(jSONObject.optBoolean("isFromDetailPage"));
        is.Is(jSONObject.optLong(IronSourceConstants.EVENTS_DURATION));
        is.vDE(jSONObject.optLong("totalPlayDuration"));
        is.Eq(jSONObject.optLong("currentPlayPosition"));
        is.Is(jSONObject.optBoolean("isAutoPlay"));
        return is;
    }
}
