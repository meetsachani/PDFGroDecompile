package com.mbridge.msdk.video.dynview.request.abs;

import android.text.TextUtils;
import com.facebook.internal.ServerProtocol;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

public abstract class a extends c<JSONObject> {
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private String f6075b;

    private void a(List<g> list, JSONObject jSONObject) {
        CampaignUnit campaignUnit;
        int optInt = jSONObject.optInt("status");
        if (1 == optInt) {
            calcRequestTime(System.currentTimeMillis());
            if ("v5".equals(jSONObject.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION))) {
                campaignUnit = b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), this.f6075b);
            } else {
                campaignUnit = b.parseCampaignUnit(jSONObject.optJSONObject("data"), this.f6075b);
            }
            if (campaignUnit == null || campaignUnit.getAds() == null || campaignUnit.getAds().size() <= 0) {
                String msg = campaignUnit != null ? campaignUnit.getMsg() : null;
                if (TextUtils.isEmpty(msg)) {
                    msg = jSONObject.optString("msg");
                }
                a(optInt, msg);
                return;
            }
            a(list, campaignUnit);
            saveRequestTime(campaignUnit.getAds().size());
            return;
        }
        a(optInt, jSONObject.optString("msg"));
    }

    public abstract void a(int i, String str);

    public abstract void a(List<g> list, CampaignUnit campaignUnit);

    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        a(aVar.a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    public void onPreExecute() {
        super.onPreExecute();
    }

    public void onSuccess(e<JSONObject> eVar) {
        com.mbridge.msdk.foundation.same.net.toolbox.a aVar;
        super.onSuccess(eVar);
        if (eVar != null && (aVar = eVar.f5577b) != null && this.a == 0) {
            a(aVar.f5582b, (JSONObject) eVar.c);
        }
    }
}
