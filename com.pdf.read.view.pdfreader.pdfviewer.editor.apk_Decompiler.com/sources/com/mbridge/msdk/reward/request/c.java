package com.mbridge.msdk.reward.request;

import android.text.TextUtils;
import com.facebook.internal.ServerProtocol;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

public abstract class c extends com.mbridge.msdk.foundation.same.net.c<JSONObject> {
    private static final String d = "c";
    private int a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f5828b;
    /* access modifiers changed from: private */
    public com.mbridge.msdk.foundation.same.report.metrics.c c;

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f5829b;
        final /* synthetic */ List c;
        final /* synthetic */ int d;

        /* renamed from: com.mbridge.msdk.reward.request.c$a$a  reason: collision with other inner class name */
        public class C0221a implements Runnable {
            final /* synthetic */ CampaignUnit a;

            public C0221a(CampaignUnit campaignUnit) {
                this.a = campaignUnit;
            }

            public void run() {
                CampaignUnit campaignUnit = this.a;
                if (campaignUnit == null || campaignUnit.getAds() == null || this.a.getAds().size() <= 0) {
                    CampaignUnit campaignUnit2 = this.a;
                    String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                    if (TextUtils.isEmpty(msg)) {
                        msg = a.this.f5829b.optString("msg");
                    }
                    a aVar = a.this;
                    c cVar = c.this;
                    cVar.a(aVar.d, msg, cVar.c);
                    return;
                }
                this.a.setMetricsData(c.this.c);
                a aVar2 = a.this;
                c.this.a((List<g>) aVar2.c, this.a);
                c.this.saveRequestTime(this.a.getAds().size());
            }
        }

        public a(String str, JSONObject jSONObject, List list, int i) {
            this.a = str;
            this.f5829b = jSONObject;
            this.c = list;
            this.d = i;
        }

        public void run() {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new C0221a("v5".equals(this.a) ? b.parseV5CampaignUnit(this.f5829b.optJSONObject("data"), c.this.f5828b) : b.parseCampaignUnit(this.f5829b.optJSONObject("data"), c.this.f5828b)));
        }
    }

    public abstract void a(int i, String str, com.mbridge.msdk.foundation.same.report.metrics.c cVar);

    public abstract void a(List<Frame> list);

    public abstract void a(List<g> list, CampaignUnit campaignUnit);

    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        String str = d;
        o0.b(str, "errorCode = " + aVar.a);
        com.mbridge.msdk.foundation.error.b bVar = new com.mbridge.msdk.foundation.error.b(aVar.a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
        bVar.a("campaign_request_error", aVar);
        bVar.a(aVar.f5578b);
        this.c.a(bVar);
        a(aVar.a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar), this.c);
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
        a(list, jSONObject, optInt, this.c);
    }

    public void a(String str) {
        this.f5828b = str;
    }

    public void a(com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        this.c = cVar;
    }

    private void a(List<g> list, JSONObject jSONObject) {
        CampaignUnit campaignUnit;
        int optInt = jSONObject.optInt("status");
        if (1 == optInt) {
            calcRequestTime(System.currentTimeMillis());
            if ("v5".equals(jSONObject.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION))) {
                campaignUnit = b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), this.f5828b);
            } else {
                campaignUnit = b.parseCampaignUnit(jSONObject.optJSONObject("data"), this.f5828b);
            }
            if (campaignUnit == null || campaignUnit.getListFrames() == null || campaignUnit.getListFrames().size() <= 0) {
                String msg = campaignUnit != null ? campaignUnit.getMsg() : null;
                if (TextUtils.isEmpty(msg)) {
                    msg = jSONObject.optString("msg");
                }
                a(optInt, msg, this.c);
                return;
            }
            List<Frame> listFrames = campaignUnit.getListFrames();
            a(listFrames);
            saveRequestTime(listFrames.size());
            return;
        }
        a(list, jSONObject, optInt, this.c);
    }

    private void a(List<g> list, JSONObject jSONObject, int i, com.mbridge.msdk.foundation.same.report.metrics.c cVar) {
        com.mbridge.msdk.foundation.error.b bVar;
        String str = "";
        if (list != null && list.size() > 0) {
            for (g next : list) {
                if (next != null) {
                    String a2 = next.a();
                    if (!TextUtils.isEmpty(a2) && a2.equals("data_res_type")) {
                        str = next.b();
                    }
                }
            }
        }
        String str2 = "errorCode: 3507 errorMessage: data load failed, errorMsg is " + jSONObject.optString("msg");
        if (TextUtils.isEmpty(str) || !str.equals("1")) {
            if (i == -1) {
                bVar = com.mbridge.msdk.foundation.error.a.a(880017, str2);
            } else {
                bVar = com.mbridge.msdk.foundation.error.a.a(880003, str2);
            }
            if (cVar != null) {
                cVar.a(bVar);
                cVar.c(false);
                if (TextUtils.isEmpty(str2)) {
                    str2 = bVar.g();
                }
            }
            a(i, str2, cVar);
            return;
        }
        com.mbridge.msdk.foundation.error.b a3 = com.mbridge.msdk.foundation.error.a.a(880018, str2);
        if (cVar != null) {
            cVar.a(a3);
            cVar.c(true);
            if (TextUtils.isEmpty(str2)) {
                str2 = a3.g();
            }
        }
        a(i, str2, cVar);
    }
}
