package com.mbridge.msdk.advanced.request;

import android.text.TextUtils;
import com.facebook.internal.ServerProtocol;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.same.net.exception.a;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

public abstract class d extends c<JSONObject> {
    private static final String c = "d";
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private String f5423b;

    private void b(List<g> list, JSONObject jSONObject) {
        int optInt = jSONObject.optInt("status");
        if (1 == optInt) {
            calcRequestTime(System.currentTimeMillis());
            CampaignUnit parseV5CampaignUnit = "v5".equals(jSONObject.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION)) ? b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), this.f5423b) : b.parseCampaignUnit(jSONObject.optJSONObject("data"), this.f5423b);
            if (parseV5CampaignUnit == null || parseV5CampaignUnit.getAds() == null || parseV5CampaignUnit.getAds().size() <= 0) {
                String msg = parseV5CampaignUnit != null ? parseV5CampaignUnit.getMsg() : null;
                if (TextUtils.isEmpty(msg)) {
                    msg = jSONObject.optString("msg");
                }
                a(optInt, msg);
                return;
            }
            a(list, parseV5CampaignUnit);
            saveRequestTime(parseV5CampaignUnit.getAds().size());
            return;
        }
        a(optInt, jSONObject.optString("msg"));
    }

    public abstract void a(int i, String str);

    public void a(String str) {
        this.f5423b = str;
    }

    public abstract void a(List<Frame> list);

    public abstract void a(List<g> list, CampaignUnit campaignUnit);

    public void onError(a aVar) {
        String str = c;
        o0.b(str, "errorCode = " + aVar.a);
        a(aVar.a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    public void onPreExecute() {
        super.onPreExecute();
    }

    public void onSuccess(e<JSONObject> eVar) {
        com.mbridge.msdk.foundation.same.net.toolbox.a aVar;
        super.onSuccess(eVar);
        if (eVar != null && (aVar = eVar.f5577b) != null) {
            int i = this.a;
            if (i == 0) {
                b(aVar.f5582b, (JSONObject) eVar.c);
            } else if (i == 1) {
                a(aVar.f5582b, (JSONObject) eVar.c);
            }
        }
    }

    private void a(List<g> list, JSONObject jSONObject) {
        CampaignUnit campaignUnit;
        int optInt = jSONObject.optInt("status");
        if (1 == optInt) {
            calcRequestTime(System.currentTimeMillis());
            if ("v5".equals(jSONObject.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION))) {
                campaignUnit = b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), this.f5423b);
            } else {
                campaignUnit = b.parseCampaignUnit(jSONObject.optJSONObject("data"), this.f5423b);
            }
            if (campaignUnit == null || campaignUnit.getListFrames() == null || campaignUnit.getListFrames().size() <= 0) {
                String msg = campaignUnit != null ? campaignUnit.getMsg() : null;
                if (TextUtils.isEmpty(msg)) {
                    msg = jSONObject.optString("msg");
                }
                a(optInt, msg);
                return;
            }
            List<Frame> listFrames = campaignUnit.getListFrames();
            a(listFrames);
            saveRequestTime(listFrames.size());
            return;
        }
        a(optInt, jSONObject.optString("msg"));
    }
}
