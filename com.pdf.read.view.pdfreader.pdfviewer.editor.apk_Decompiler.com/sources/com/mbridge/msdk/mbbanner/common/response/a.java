package com.mbridge.msdk.mbbanner.common.response;

import android.text.TextUtils;
import com.facebook.internal.ServerProtocol;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.entity.b;
import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.tracker.network.g;
import java.util.List;
import org.json.JSONObject;

public abstract class a extends c<JSONObject> {

    /* renamed from: b  reason: collision with root package name */
    private static final String f5688b = "a";
    /* access modifiers changed from: private */
    public String a = "";

    /* renamed from: com.mbridge.msdk.mbbanner.common.response.a$a  reason: collision with other inner class name */
    public class C0189a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ JSONObject f5689b;
        final /* synthetic */ int c;

        /* renamed from: com.mbridge.msdk.mbbanner.common.response.a$a$a  reason: collision with other inner class name */
        public class C0190a implements Runnable {
            final /* synthetic */ CampaignUnit a;

            public C0190a(CampaignUnit campaignUnit) {
                this.a = campaignUnit;
            }

            public void run() {
                CampaignUnit campaignUnit = this.a;
                if (campaignUnit == null || campaignUnit.getAds() == null || this.a.getAds().size() <= 0) {
                    CampaignUnit campaignUnit2 = this.a;
                    String msg = campaignUnit2 != null ? campaignUnit2.getMsg() : null;
                    if (TextUtils.isEmpty(msg)) {
                        msg = C0189a.this.f5689b.optString("msg");
                    }
                    C0189a aVar = C0189a.this;
                    a.this.a(aVar.c, msg);
                    return;
                }
                a.this.a(this.a);
                if (!TextUtils.isEmpty(a.this.a)) {
                    a.this.saveHbState(1);
                }
                a.this.saveRequestTime(this.a.getAds().size());
            }
        }

        public C0189a(String str, JSONObject jSONObject, int i) {
            this.a = str;
            this.f5689b = jSONObject;
            this.c = i;
        }

        public void run() {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new C0190a("v5".equals(this.a) ? b.parseV5CampaignUnit(this.f5689b.optJSONObject("data"), a.this.a) : b.parseCampaignUnit(this.f5689b.optJSONObject("data"), a.this.a)));
        }
    }

    public abstract void a(int i, String str);

    public abstract void a(CampaignUnit campaignUnit);

    public void onError(com.mbridge.msdk.foundation.same.net.exception.a aVar) {
        String str = f5688b;
        o0.c(str, "onFailed errorCode = " + aVar.a);
        a(aVar.a, com.mbridge.msdk.foundation.same.net.utils.a.a(aVar));
    }

    public void onSuccess(e<JSONObject> eVar) {
        super.onSuccess(eVar);
        a(eVar.f5577b.f5582b, (JSONObject) eVar.c);
    }

    public void a(String str) {
        this.a = str;
    }

    private void a(List<g> list, JSONObject jSONObject) {
        String str = f5688b;
        o0.c(str, "parseLoad content = " + jSONObject);
        int optInt = jSONObject.optInt("status");
        if (1 == optInt) {
            calcRequestTime(System.currentTimeMillis());
            com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new C0189a(jSONObject.optString(ServerProtocol.FALLBACK_DIALOG_PARAM_VERSION), jSONObject, optInt));
            return;
        }
        a(optInt, jSONObject.optString("msg"));
    }
}
