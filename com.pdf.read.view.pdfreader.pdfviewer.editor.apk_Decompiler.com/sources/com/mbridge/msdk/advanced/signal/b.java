package com.mbridge.msdk.advanced.signal;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.d9;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbsignalcommon.communication.c;
import com.mbridge.msdk.mbsignalcommon.communication.d;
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

public class b extends c {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public String f5426b = "NativeAdvancedJSBridgeImpl";
    private WeakReference<Context> c;
    private List<CampaignEx> d;
    private String e;
    private String f;
    private int g;
    private int h;
    private int i = 5;
    private com.mbridge.msdk.advanced.middle.a j;
    private NativeAdvancedExpandDialog k;

    public class a implements Runnable {
        final /* synthetic */ ArrayList a;

        public a(ArrayList arrayList) {
            this.a = arrayList;
        }

        public void run() {
            try {
                j a2 = j.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                Iterator it2 = this.a.iterator();
                while (it2.hasNext()) {
                    a2.b((String) it2.next());
                }
            } catch (Exception unused) {
                o0.b(b.this.f5426b, "campain can't insert db");
            }
        }
    }

    public b(Context context, String str, String str2) {
        this.f = str;
        this.e = str2;
        this.c = new WeakReference<>(context);
    }

    public void b(int i2) {
        this.i = i2;
    }

    public void c(Object obj, String str) {
        try {
            if (obj instanceof com.mbridge.msdk.mbsignalcommon.windvane.a) {
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(((com.mbridge.msdk.mbsignalcommon.windvane.a) obj).f5750b);
            }
        } catch (Throwable th) {
            o0.b(this.f5426b, "onSignalCommunicationConnect", th);
        }
    }

    public void click(Object obj, String str) {
        try {
            List<CampaignEx> list = this.d;
            CampaignEx campaignEx = (list == null || list.size() <= 0) ? null : this.d.get(0);
            if (!TextUtils.isEmpty(str)) {
                JSONObject campaignToJsonObject = campaignEx != null ? CampaignEx.campaignToJsonObject(campaignEx) : new JSONObject();
                JSONObject jSONObject = new JSONObject(str).getJSONObject("pt");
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
                com.mbridge.msdk.advanced.middle.a aVar = this.j;
                if (aVar != null) {
                    aVar.a(campaignEx);
                }
            }
        } catch (JSONException e2) {
            o0.b(this.f5426b, e2.getMessage());
        } catch (Throwable th) {
            o0.b(this.f5426b, "click", th);
        }
    }

    public void close() {
        o0.b(this.f5426b, "close");
        try {
            com.mbridge.msdk.advanced.middle.a aVar = this.j;
            if (aVar != null) {
                aVar.close();
            }
        } catch (Throwable th) {
            o0.b(this.f5426b, "close", th);
        }
    }

    public void d(Object obj, String str) {
        C5436HISPj7KHQ7.OooO("sendImpressions:", str, this.f5426b);
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    String string = jSONArray.getString(i2);
                    for (CampaignEx next : this.d) {
                        if (next.getId().equals(string)) {
                            com.mbridge.msdk.foundation.same.buffer.b.a(this.e, next, "h5_native");
                            arrayList.add(string);
                        }
                    }
                }
                new Thread(new a(arrayList)).start();
            }
        } catch (Throwable th) {
            o0.b(this.f5426b, "sendImpressions", th);
        }
    }

    public void expand(String str, boolean z) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putBoolean("shouldUseCustomClose", z);
            WeakReference<Context> weakReference = this.c;
            if (weakReference != null && weakReference.get() != null) {
                NativeAdvancedExpandDialog nativeAdvancedExpandDialog = this.k;
                if (nativeAdvancedExpandDialog == null || !nativeAdvancedExpandDialog.isShowing()) {
                    NativeAdvancedExpandDialog nativeAdvancedExpandDialog2 = new NativeAdvancedExpandDialog(this.c.get(), bundle, this.j);
                    this.k = nativeAdvancedExpandDialog2;
                    nativeAdvancedExpandDialog2.setCampaignList(this.e, this.d);
                    this.k.show();
                    com.mbridge.msdk.advanced.middle.a aVar = this.j;
                    if (aVar != null) {
                        aVar.a(true);
                    }
                    com.mbridge.msdk.advanced.report.a.a(this.e, getMraidCampaign(), str);
                }
            }
        } catch (Throwable th) {
            o0.b(this.f5426b, "expand", th);
        }
    }

    public void getFileInfo(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            d.a(obj, "params is empty");
            return;
        }
        try {
            a.a(obj, new JSONObject(str));
        } catch (Throwable th) {
            o0.a(this.f5426b, th.getMessage());
        }
    }

    public CampaignEx getMraidCampaign() {
        List<CampaignEx> list = this.d;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return this.d.get(0);
    }

    public void init(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            com.mbridge.msdk.advanced.common.b bVar = new com.mbridge.msdk.advanced.common.b(com.mbridge.msdk.foundation.controller.c.m().d());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.g);
            jSONObject2.put("customURLScheme", 1);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put("device", bVar.b());
            jSONObject.put("campaignList", CampaignEx.parseCamplistToJson(this.d));
            l a2 = h.b().a(com.mbridge.msdk.foundation.controller.c.m().b(), this.e);
            if (a2 == null) {
                a2 = l.k(this.e);
            }
            if (!TextUtils.isEmpty(this.f)) {
                a2.d(this.f);
            }
            a2.e(this.e);
            a2.j(this.i);
            a2.a(this.h);
            jSONObject.put("unitSetting", a2.M());
            String e2 = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b());
            if (!TextUtils.isEmpty(e2)) {
                jSONObject.put("appSetting", new JSONObject(e2));
            }
            jSONObject.put("sdk_info", com.mbridge.msdk.mbsignalcommon.base.d.a);
            String str2 = this.f5426b;
            o0.b(str2, d9.a.f + jSONObject.toString());
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            o0.b(this.f5426b, d9.a.f, th);
        }
    }

    public void install(Object obj, String str) {
        o0.b(this.f5426b, "install");
        try {
            List<CampaignEx> list = this.d;
            CampaignEx campaignEx = (list == null || list.size() <= 0) ? null : this.d.get(0);
            if (!TextUtils.isEmpty(str)) {
                JSONObject campaignToJsonObject = campaignEx != null ? CampaignEx.campaignToJsonObject(campaignEx) : new JSONObject();
                JSONObject jSONObject = new JSONObject(str).getJSONObject("pt");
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
                com.mbridge.msdk.advanced.middle.a aVar = this.j;
                if (aVar != null) {
                    aVar.a(campaignEx);
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        } catch (Throwable th) {
            o0.b(this.f5426b, "install", th);
        }
    }

    public void open(String str) {
        com.mbridge.msdk.advanced.middle.a aVar = this.j;
        if (aVar != null) {
            aVar.a(true, str);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:?, code lost:
        return;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:8:0x001f */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void readyStatus(java.lang.Object r3, java.lang.String r4) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.mbridge.msdk.mbsignalcommon.windvane.a     // Catch:{ all -> 0x001d }
            if (r0 == 0) goto L_0x0031
            com.mbridge.msdk.mbsignalcommon.windvane.a r3 = (com.mbridge.msdk.mbsignalcommon.windvane.a) r3     // Catch:{ all -> 0x001d }
            com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView r3 = r3.f5750b     // Catch:{ all -> 0x001d }
            if (r3 == 0) goto L_0x0031
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ Exception -> 0x001f }
            r0.<init>(r4)     // Catch:{ Exception -> 0x001f }
            com.mbridge.msdk.mbsignalcommon.windvane.c r4 = r3.getWebViewListener()     // Catch:{ Exception -> 0x001f }
            java.lang.String r1 = "isReady"
            int r0 = r0.getInt(r1)     // Catch:{ Exception -> 0x001f }
            r4.a((android.webkit.WebView) r3, (int) r0)     // Catch:{ Exception -> 0x001f }
            goto L_0x0031
        L_0x001d:
            r3 = move-exception
            goto L_0x0028
        L_0x001f:
            com.mbridge.msdk.mbsignalcommon.windvane.c r4 = r3.getWebViewListener()     // Catch:{ all -> 0x001d }
            r0 = 2
            r4.a((android.webkit.WebView) r3, (int) r0)     // Catch:{ all -> 0x001d }
            goto L_0x0031
        L_0x0028:
            java.lang.String r4 = r2.f5426b
            java.lang.String r3 = r3.getMessage()
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r4, (java.lang.String) r3)
        L_0x0031:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.advanced.signal.b.readyStatus(java.lang.Object, java.lang.String):void");
    }

    public void reportUrls(Object obj, String str) {
        Object obj2 = obj;
        String str2 = str;
        o0.a(this.f5426b, "reportUrls:" + str2);
        if (TextUtils.isEmpty(str)) {
            d.a(obj2, "params is null");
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
                        Context d2 = com.mbridge.msdk.foundation.controller.c.m().d();
                        List<CampaignEx> list = this.d;
                        if (list != null) {
                            campaignEx = list.get(0);
                        }
                        com.mbridge.msdk.click.a.a(d2, campaignEx, "", a2, false, optInt != 0);
                    } else {
                        Context d3 = com.mbridge.msdk.foundation.controller.c.m().d();
                        List<CampaignEx> list2 = this.d;
                        if (list2 != null) {
                            campaignEx = list2.get(0);
                        }
                        com.mbridge.msdk.click.a.a(d3, campaignEx, "", a2, false, optInt != 0, optInt2);
                    }
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, d.a(0));
            } catch (Throwable th) {
                o0.b(this.f5426b, "reportUrls", th);
            }
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                int optInt = new JSONObject(str).optInt("state");
                com.mbridge.msdk.advanced.middle.a aVar = this.j;
                if (aVar != null) {
                    aVar.toggleCloseBtn(optInt);
                }
            }
        } catch (Throwable th) {
            o0.b(this.f5426b, "toggleCloseBtn", th);
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        if (this.j != null) {
            a.a(obj);
            this.j.triggerCloseBtn(obj, str);
        }
    }

    public void unload() {
        close();
    }

    public void useCustomClose(boolean z) {
        try {
            if (this.h == -1) {
                int i2 = z ? 2 : 1;
                com.mbridge.msdk.advanced.middle.a aVar = this.j;
                if (aVar != null) {
                    aVar.toggleCloseBtn(i2);
                }
            }
        } catch (Throwable th) {
            o0.b(this.f5426b, "useCustomClose", th);
        }
    }

    public void a(int i2) {
        this.h = i2;
    }

    public void a(com.mbridge.msdk.advanced.middle.a aVar) {
        if (aVar != null) {
            this.j = aVar;
        }
    }

    public void a(List<CampaignEx> list) {
        this.d = list;
    }

    public List<CampaignEx> a() {
        return this.d;
    }

    public void a(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                int i2 = new JSONObject(str).getInt("countdown");
                com.mbridge.msdk.advanced.middle.a aVar = this.j;
                if (aVar != null) {
                    aVar.a(i2);
                }
            }
        } catch (JSONException e2) {
            o0.b(this.f5426b, "resetCountdown", e2);
        }
    }
}
