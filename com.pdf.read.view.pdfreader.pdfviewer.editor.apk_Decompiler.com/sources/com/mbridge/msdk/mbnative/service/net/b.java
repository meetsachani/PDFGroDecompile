package com.mbridge.msdk.mbnative.service.net;

import com.facebook.internal.ServerProtocol;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

public abstract class b extends c<JSONObject> {
    private int a;

    /* renamed from: b  reason: collision with root package name */
    private String f5733b;

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f5734b;
        final /* synthetic */ List c;
        final /* synthetic */ int d;

        /* renamed from: com.mbridge.msdk.mbnative.service.net.b$a$a  reason: collision with other inner class name */
        public class C0199a implements Runnable {
            final /* synthetic */ CampaignUnit a;

            public C0199a(CampaignUnit campaignUnit) {
                this.a = campaignUnit;
            }

            public void run() {
                CampaignUnit campaignUnit = this.a;
                if (campaignUnit == null || campaignUnit.getAds() == null || this.a.getAds().size() <= 0) {
                    a aVar = a.this;
                    b.this.a(aVar.d, aVar.f5734b.optString("msg"));
                    return;
                }
                a aVar2 = a.this;
                b.this.a((List<g>) aVar2.c, this.a);
                b.this.saveRequestTime(this.a.getAds().size());
            }
        }

        public a(String str, JSONObject jSONObject, List list, int i) {
            this.a = str;
            this.f5734b = jSONObject;
            this.c = list;
            this.d = i;
        }

        public void run() {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new C0199a("v5".equals(this.a) ? com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(this.f5734b.optJSONObject("data")) : com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(this.f5734b.optJSONObject("data"))));
        }
    }

    public abstract void a(int i, String str);

    public void a(String str) {
        this.f5733b = str;
    }

    public abstract void a(List<Frame> list);

    public abstract void a(List<g> list, CampaignUnit campaignUnit);

    public String b() {
        return this.f5733b;
    }

    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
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

    private void b(List<g> list, JSONObject jSONObject) {
        int optInt = jSONObject.optInt("status");
        if (1 == optInt) {
            calcRequestTime(System.currentTimeMillis());
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(jSONObject.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION), jSONObject, list, optInt));
            return;
        }
        a(optInt, jSONObject.optString("msg"));
    }

    public void a(int i) {
        this.a = i;
    }

    public int a() {
        return this.a;
    }

    private void a(List<g> list, JSONObject jSONObject) {
        CampaignUnit campaignUnit;
        int optInt = jSONObject.optInt("status");
        if (1 == optInt) {
            calcRequestTime(System.currentTimeMillis());
            if ("v5".equals(jSONObject.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION))) {
                campaignUnit = com.mbridge.msdk.foundation.entity.b.parseV5CampaignUnit(jSONObject.optJSONObject("data"));
            } else {
                campaignUnit = com.mbridge.msdk.foundation.entity.b.parseCampaignUnit(jSONObject.optJSONObject("data"));
            }
            if (campaignUnit == null || campaignUnit.getListFrames() == null || campaignUnit.getListFrames().size() <= 0) {
                a(optInt, jSONObject.optString("msg"));
                return;
            }
            a(campaignUnit.getListFrames());
            saveRequestTime(campaignUnit.getListFrames().size());
            return;
        }
        a(optInt, jSONObject.optString("msg"));
    }
}
