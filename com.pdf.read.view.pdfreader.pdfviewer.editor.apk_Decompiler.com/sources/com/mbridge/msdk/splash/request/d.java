package com.mbridge.msdk.splash.request;

import android.text.TextUtils;
import com.facebook.internal.ServerProtocol;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.out.Frame;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

public abstract class d extends c<JSONObject> {
    private static final String c = "d";
    private int a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f5880b;

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f5881b;
        final /* synthetic */ List c;
        final /* synthetic */ int d;

        /* renamed from: com.mbridge.msdk.splash.request.d$a$a  reason: collision with other inner class name */
        public class C0230a implements Runnable {
            final /* synthetic */ CampaignUnit a;

            public C0230a(CampaignUnit campaignUnit) {
                this.a = campaignUnit;
            }

            public void run() {
                CampaignUnit campaignUnit = this.a;
                if (campaignUnit == null || campaignUnit.getAds() == null || this.a.getAds().size() <= 0) {
                    CampaignUnit campaignUnit2 = this.a;
                    String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                    if (TextUtils.isEmpty(msg)) {
                        msg = a.this.f5881b.optString("msg");
                    }
                    a aVar = a.this;
                    d.this.a(aVar.d, msg);
                    return;
                }
                a aVar2 = a.this;
                d.this.a((List<g>) aVar2.c, this.a);
                d.this.saveRequestTime(this.a.getAds().size());
            }
        }

        public a(String str, JSONObject jSONObject, List list, int i) {
            this.a = str;
            this.f5881b = jSONObject;
            this.c = list;
            this.d = i;
        }

        public void run() {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new C0230a("v5".equals(this.a) ? b.parseV5CampaignUnit(this.f5881b.optJSONObject("data"), d.this.f5880b) : b.parseCampaignUnit(this.f5881b.optJSONObject("data"), d.this.f5880b)));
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

    public abstract void a(int i, String str);

    public abstract void a(List<Frame> list);

    public abstract void a(List<g> list, CampaignUnit campaignUnit);

    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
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

    public void a(String str) {
        this.f5880b = str;
    }

    private void a(List<g> list, JSONObject jSONObject) {
        CampaignUnit campaignUnit;
        int optInt = jSONObject.optInt("status");
        if (1 == optInt) {
            calcRequestTime(System.currentTimeMillis());
            if ("v5".equals(jSONObject.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION))) {
                campaignUnit = b.parseV5CampaignUnit(jSONObject.optJSONObject("data"), this.f5880b);
            } else {
                campaignUnit = b.parseCampaignUnit(jSONObject.optJSONObject("data"), this.f5880b);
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
