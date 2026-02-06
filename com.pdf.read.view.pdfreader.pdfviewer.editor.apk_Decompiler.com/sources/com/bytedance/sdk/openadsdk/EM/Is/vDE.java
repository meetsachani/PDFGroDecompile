package com.bytedance.sdk.openadsdk.EM.Is;

import com.ironsource.d9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

public class vDE {
    public int EM;
    public AtomicLong Eq = new AtomicLong(0);
    public AtomicInteger Is = new AtomicInteger(0);
    public AtomicBoolean bTR = new AtomicBoolean(false);
    public AtomicInteger eV = new AtomicInteger(0);
    public Map<Integer, Integer> rJU = new HashMap();
    public AtomicInteger vDE = new AtomicInteger(0);

    public vDE(int i) {
        this.EM = i;
    }

    public JSONObject Is() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.Is.get());
            jSONObject.put(d9.f.e, this.vDE.get());
            jSONObject.put("type", this.EM);
            jSONObject.put(IronSourceConstants.EVENTS_DURATION, this.Eq.get() / ((long) this.Is.get()));
            JSONObject jSONObject2 = new JSONObject();
            if (this.rJU.size() > 0) {
                for (Map.Entry next : this.rJU.entrySet()) {
                    jSONObject2.put(String.valueOf(next.getKey()), next.getValue());
                }
            }
            jSONObject.put("fail_error_code", jSONObject2);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public JSONObject vDE() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", this.Is.get());
            jSONObject.put(d9.f.e, this.vDE.get());
            jSONObject.put("type", this.EM);
            jSONObject.put("time", this.eV.get());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }
}
