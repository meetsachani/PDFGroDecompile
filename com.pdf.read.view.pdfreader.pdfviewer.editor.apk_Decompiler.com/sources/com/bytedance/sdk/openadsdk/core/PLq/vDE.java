package com.bytedance.sdk.openadsdk.core.PLq;

import com.bytedance.sdk.openadsdk.core.PLq.Eq.Is;
import com.bytedance.sdk.openadsdk.core.PLq.vDE.Eq;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

public class vDE extends Eq {
    private long PLq;
    private long nO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public vDE(int i, int i2, long j, long j2, Is.C0075Is is, Is.vDE vde, String str, List<Eq> list, List<Eq> list2, String str2) {
        super(i, i2, is, vde, str, list, list2, str2);
        this.nO = j;
        this.PLq = j2;
        this.VH = "icon_click";
    }

    public JSONObject Is() throws JSONException {
        JSONObject Is = super.Is();
        if (Is != null) {
            Is.put("offset", this.nO);
            Is.put(IronSourceConstants.EVENTS_DURATION, this.PLq);
        }
        return Is;
    }

    public static vDE Is(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        Eq vDE = Eq.vDE(jSONObject);
        if (vDE == null) {
            return null;
        }
        long optLong = jSONObject2.optLong("offset", -1);
        long optLong2 = jSONObject2.optLong(IronSourceConstants.EVENTS_DURATION, -1);
        return new vDE(vDE.Is, vDE.vDE, optLong, optLong2, vDE.Eq, vDE.EM, vDE.eV, vDE.rJU, vDE.bTR, vDE.Da);
    }
}
