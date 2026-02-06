package com.mbridge.msdk.splash.signal;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbsignalcommon.base.d;
import com.mbridge.msdk.mbsignalcommon.mraid.b;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class a implements b {
    protected String a = "SplashSignalCommunicationImpl";

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<Context> f5885b;
    private List<CampaignEx> c;
    private String d;
    private String e;
    private int f;
    private int g;
    private int h = 5;
    private int i;
    private com.mbridge.msdk.splash.middle.a j;
    private SplashExpandDialog k;

    /* renamed from: com.mbridge.msdk.splash.signal.a$a  reason: collision with other inner class name */
    public class C0231a implements Runnable {
        final /* synthetic */ ArrayList a;

        public C0231a(ArrayList arrayList) {
            this.a = arrayList;
        }

        public void run() {
            try {
                j a2 = j.a((f) g.a(c.m().d()));
                Iterator it2 = this.a.iterator();
                while (it2.hasNext()) {
                    a2.b((String) it2.next());
                }
            } catch (Exception unused) {
                o0.b(a.this.a, "campain can't insert db");
            }
        }
    }

    public a(Context context, String str, String str2) {
        this.e = str;
        this.d = str2;
        this.f5885b = new WeakReference<>(context);
    }

    public void a(Context context) {
        this.f5885b = new WeakReference<>(context);
    }

    public void b(int i2) {
        this.h = i2;
    }

    public void c(int i2) {
        this.i = i2;
    }

    public void close() {
        o0.b(this.a, "close");
        try {
            com.mbridge.msdk.splash.middle.a aVar = this.j;
            if (aVar != null) {
                aVar.close();
            }
        } catch (Throwable th) {
            o0.b(this.a, "close", th);
        }
    }

    public void d(Object obj, String str) {
        C5436HISPj7KHQ7.OooO("sendImpressions:", str, this.a);
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    String string = jSONArray.getString(i2);
                    for (CampaignEx next : this.c) {
                        if (next.getId().equals(string)) {
                            com.mbridge.msdk.foundation.same.buffer.b.a(this.d, next, "splash");
                            arrayList.add(string);
                        }
                    }
                }
                new Thread(new C0231a(arrayList)).start();
            }
        } catch (Throwable th) {
            o0.b(this.a, "sendImpressions", th);
        }
    }

    public void e(Object obj, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", 0);
            jSONObject.put("message", "Call pause count down success.");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("countdown", this.i);
            jSONObject.put("data", jSONObject2);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e2) {
            o0.b(this.a, e2.getMessage());
        }
        com.mbridge.msdk.splash.middle.a aVar = this.j;
        if (aVar != null) {
            aVar.a(1, -1);
        }
    }

    public void expand(String str, boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putBoolean("shouldUseCustomClose", z);
            WeakReference<Context> weakReference = this.f5885b;
            if (weakReference != null && weakReference.get() != null) {
                SplashExpandDialog splashExpandDialog = this.k;
                if (splashExpandDialog == null || !splashExpandDialog.isShowing()) {
                    SplashExpandDialog splashExpandDialog2 = new SplashExpandDialog(this.f5885b.get(), bundle, this.j);
                    this.k = splashExpandDialog2;
                    splashExpandDialog2.setCampaignList(this.d, this.c);
                    this.k.show();
                    com.mbridge.msdk.splash.middle.a aVar = this.j;
                    if (aVar != null) {
                        aVar.a(true);
                    }
                    com.mbridge.msdk.splash.report.a.a(this.d, getMraidCampaign(), str);
                }
            }
        } catch (Throwable th) {
            o0.b(this.a, "expand", th);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0030  */
    /* JADX WARNING: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void f(java.lang.Object r3, java.lang.String r4) {
        /*
            r2 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 != 0) goto L_0x002c
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x0022 }
            r0.<init>(r4)     // Catch:{ Exception -> 0x0022 }
            java.lang.String r4 = "countdown"
            int r4 = r0.optInt(r4)     // Catch:{ Exception -> 0x0022 }
            com.mbridge.msdk.mbsignalcommon.windvane.f r0 = com.mbridge.msdk.mbsignalcommon.windvane.f.a()     // Catch:{ Exception -> 0x001f }
            java.lang.String r1 = com.mbridge.msdk.splash.signal.c.a((int) r1)     // Catch:{ Exception -> 0x001f }
            r0.b(r3, r1)     // Catch:{ Exception -> 0x001f }
            r1 = r4
            goto L_0x002c
        L_0x001f:
            r3 = move-exception
            r1 = r4
            goto L_0x0023
        L_0x0022:
            r3 = move-exception
        L_0x0023:
            java.lang.String r4 = r2.a
            java.lang.String r3 = r3.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r4, r3)
        L_0x002c:
            com.mbridge.msdk.splash.middle.a r3 = r2.j
            if (r3 == 0) goto L_0x0034
            r4 = 2
            r3.a((int) r4, (int) r1)
        L_0x0034:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.splash.signal.a.f(java.lang.Object, java.lang.String):void");
    }

    public CampaignEx getMraidCampaign() {
        List<CampaignEx> list = this.c;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.c.get(0);
    }

    public void init(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            com.mbridge.msdk.splash.common.b bVar = new com.mbridge.msdk.splash.common.b(c.m().d());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.f);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put("device", bVar.b());
            jSONObject.put("campaignList", CampaignEx.parseCamplistToJson(this.c));
            l e2 = h.b().e(c.m().b(), this.d);
            if (e2 == null) {
                e2 = l.i(this.d);
            }
            if (!TextUtils.isEmpty(this.e)) {
                e2.d(this.e);
            }
            e2.e(this.d);
            e2.j(this.h);
            e2.a(this.g);
            jSONObject.put("unitSetting", e2.M());
            String e3 = h.b().e(c.m().b());
            if (!TextUtils.isEmpty(e3)) {
                jSONObject.put("appSetting", new JSONObject(e3));
            }
            jSONObject.put("sdk_info", d.a);
            String str2 = this.a;
            o0.b(str2, d9.a.f + jSONObject.toString());
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            o0.b(this.a, d9.a.f, th);
        }
    }

    public void install(Object obj, String str) {
        o0.b(this.a, "install");
        try {
            List<CampaignEx> list = this.c;
            if (list != null) {
                CampaignEx campaignEx = list.size() > 0 ? this.c.get(0) : null;
                if (!TextUtils.isEmpty(str)) {
                    JSONObject campaignToJsonObject = CampaignEx.campaignToJsonObject(campaignEx);
                    JSONObject jSONObject = new JSONObject(str);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        campaignToJsonObject.put(next, jSONObject.getString(next));
                    }
                    CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(campaignToJsonObject);
                    String optString = campaignToJsonObject.optString("unitId");
                    if (!TextUtils.isEmpty(optString)) {
                        parseCampaignWithBackData.setCampaignUnitId(optString);
                    }
                    campaignEx = parseCampaignWithBackData;
                    com.mbridge.msdk.splash.middle.a aVar = this.j;
                    if (aVar != null) {
                        aVar.a(campaignEx);
                    }
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        } catch (Throwable th) {
            o0.b(this.a, "click", th);
        }
    }

    public void open(String str) {
        com.mbridge.msdk.splash.middle.a aVar = this.j;
        if (aVar != null) {
            aVar.a(true, str);
        }
    }

    public void openURL(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        String str2 = this.a;
        o0.b(str2, "openURL:" + str);
        if (TextUtils.isEmpty(str)) {
            com.mbridge.msdk.mbsignalcommon.communication.d.a(obj, "params is null");
            return;
        }
        Context d2 = c.m().d();
        if (!TextUtils.isEmpty(str)) {
            if (d2 == null) {
                try {
                    if ((obj instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) && (windVaneWebView = ((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b) != null) {
                        d2 = windVaneWebView.getContext();
                    }
                } catch (Exception e2) {
                    o0.b(this.a, e2.getMessage());
                }
            }
            if (d2 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String optString = jSONObject.optString("url");
                    int optInt = jSONObject.optInt("type");
                    if (optInt == 1) {
                        com.mbridge.msdk.click.c.c(d2, optString);
                    } else if (optInt == 2) {
                        com.mbridge.msdk.click.c.e(d2, optString);
                    }
                } catch (JSONException e3) {
                    o0.b(this.a, e3.getMessage());
                } catch (Throwable th) {
                    o0.b(this.a, th.getMessage());
                }
            }
        }
    }

    public void reportUrls(Object obj, String str) {
        Object obj2 = obj;
        String str2 = str;
        o0.a(this.a, "reportUrls:" + str2);
        if (TextUtils.isEmpty(str)) {
            com.mbridge.msdk.mbsignalcommon.communication.d.a(obj2, "params is null");
        } else if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str2);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    int optInt = jSONObject.optInt("type");
                    String a2 = t0.a(jSONObject.optString("url"), "&tun=", k0.y() + "");
                    int optInt2 = jSONObject.optInt("report");
                    CampaignEx campaignEx = null;
                    if (optInt2 == 0) {
                        Context d2 = c.m().d();
                        List<CampaignEx> list = this.c;
                        if (list != null) {
                            campaignEx = list.get(0);
                        }
                        com.mbridge.msdk.click.a.a(d2, campaignEx, "", a2, false, optInt != 0);
                    } else {
                        Context d3 = c.m().d();
                        List<CampaignEx> list2 = this.c;
                        if (list2 != null) {
                            campaignEx = list2.get(0);
                        }
                        com.mbridge.msdk.click.a.a(d3, campaignEx, "", a2, false, optInt != 0, optInt2);
                    }
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, c.a(0));
            } catch (Throwable th) {
                o0.b(this.a, "reportUrls", th);
            }
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                int optInt = new JSONObject(str).optInt("state");
                com.mbridge.msdk.splash.middle.a aVar = this.j;
                if (aVar != null) {
                    aVar.toggleCloseBtn(optInt);
                }
            }
        } catch (Throwable th) {
            o0.b(this.a, "toggleCloseBtn", th);
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        com.mbridge.msdk.splash.middle.a aVar = this.j;
        if (aVar != null) {
            aVar.triggerCloseBtn(obj, str);
        }
    }

    public void unload() {
        close();
    }

    public void useCustomClose(boolean z) {
        int i2 = z ? 2 : 1;
        try {
            com.mbridge.msdk.splash.middle.a aVar = this.j;
            if (aVar != null) {
                aVar.toggleCloseBtn(i2);
            }
        } catch (Throwable th) {
            o0.b(this.a, "useCustomClose", th);
        }
    }

    public void a(int i2) {
        this.g = i2;
    }

    public List<CampaignEx> b() {
        return this.c;
    }

    public void c(Object obj, String str) {
        try {
            if (obj instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) {
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b);
            }
        } catch (Throwable th) {
            o0.b(this.a, "onJSBridgeConnect", th);
        }
    }

    public void a(com.mbridge.msdk.splash.middle.a aVar) {
        if (aVar != null) {
            this.j = aVar;
        }
    }

    public com.mbridge.msdk.splash.middle.a a() {
        return this.j;
    }

    public void a(List<CampaignEx> list) {
        this.c = list;
    }

    public void a(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                int i2 = new JSONObject(str).getInt("countdown");
                com.mbridge.msdk.splash.middle.a aVar = this.j;
                if (aVar != null) {
                    aVar.a(i2);
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
