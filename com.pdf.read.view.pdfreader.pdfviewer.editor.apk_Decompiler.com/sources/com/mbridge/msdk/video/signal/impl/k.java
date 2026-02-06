package com.mbridge.msdk.video.signal.impl;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.ironsource.x4;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.controller.d;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.m;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.foundation.tools.w0;
import com.mbridge.msdk.scheme.applet.AppletModelManager;
import com.mbridge.msdk.scheme.applet.AppletsModel;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.video.signal.a;
import com.mbridge.msdk.video.signal.impl.a;
import com.mbridge.msdk.videocommon.setting.b;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class k extends l {
    private String A = "";
    private String B = "";
    private boolean C = false;
    private boolean D = false;
    /* access modifiers changed from: private */
    public Activity t;
    private String u;
    private String v;
    private int w = 0;
    /* access modifiers changed from: private */
    public CampaignEx x;
    private List<CampaignEx> y;
    private int z;

    public class a implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6235b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ int e;

        public a(String str, String str2, String str3, String str4, int i) {
            this.a = str;
            this.f6235b = str2;
            this.c = str3;
            this.d = str4;
            this.e = i;
        }

        public void run() {
            n.a((f) g.a((Context) k.this.t.getApplication())).a(new m("2000039", this.a, this.f6235b, this.c, this.d, k.this.x.getId(), this.e, k0.a((Context) k.this.t.getApplication(), this.e)));
        }
    }

    public k(Activity activity, CampaignEx campaignEx) {
        this.t = activity;
        this.x = campaignEx;
    }

    private String A() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.j);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("instanceId", this.A);
            jSONObject2.put("rootViewInstanceId", this.B);
            jSONObject2.put("isRootTemplateWebView", this.C);
            jSONObject.put("sdk_info", "MAL_16.9.81,3.0.1");
            jSONObject2.put("playVideoMute", this.n);
            jSONObject.put("sdkSetting", jSONObject2);
            a(jSONObject);
            JSONArray jSONArray = new JSONArray();
            List<CampaignEx> list = this.y;
            if (list == null || list.size() <= 0) {
                jSONArray.put(CampaignEx.campaignToJsonObject(this.x));
            } else {
                for (CampaignEx next : this.y) {
                    jSONArray.put(CampaignEx.campaignToJsonObject(next, next.isReady(), b(next)));
                }
            }
            jSONObject.put("campaignList", jSONArray);
            jSONObject.put("unitSetting", x());
            String e = h.b().e(c.m().b());
            if (!TextUtils.isEmpty(e)) {
                JSONObject jSONObject3 = new JSONObject(e);
                c(jSONObject3);
                String c = h.b().c(this.j);
                if (!TextUtils.isEmpty(c)) {
                    jSONObject3.put("ivreward", new JSONObject(c));
                }
                jSONObject.put("appSetting", jSONObject3);
            }
            jSONObject.put("rewardSetting", w());
            if (!TextUtils.isEmpty(this.j)) {
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.j);
            }
            jSONObject.put("rw_plus", this.D ? "1" : "0");
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject.toString();
    }

    private JSONObject B() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(this.j)) {
                jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, this.j);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject C() {
        JSONObject jSONObject = new JSONObject();
        try {
            com.mbridge.msdk.videocommon.setting.c cVar = this.k;
            if (cVar != null) {
                jSONObject.put("unitSetting", cVar.H());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject s() {
        JSONObject jSONObject = new JSONObject();
        try {
            String e = h.b().e(c.m().b());
            if (!TextUtils.isEmpty(e)) {
                jSONObject.put("appSetting", new JSONObject(e));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private JSONObject t() {
        JSONObject jSONObject = new JSONObject();
        a(jSONObject);
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("playVideoMute", this.n);
            jSONObject.put("sdkSetting", jSONObject2);
            a(jSONObject);
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(CampaignEx.campaignToJsonObject(this.x));
            jSONObject.put("campaignList", jSONArray);
            jSONObject.put("unitSetting", x());
            String e = h.b().e(c.m().b());
            if (!TextUtils.isEmpty(e)) {
                JSONObject jSONObject3 = new JSONObject(e);
                c(jSONObject3);
                String c = h.b().c(this.j);
                if (!TextUtils.isEmpty(c)) {
                    jSONObject3.put("ivreward", c);
                }
                jSONObject.put("appSetting", jSONObject3.toString());
            }
            jSONObject.put("rewardSetting", w());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject u() {
        JSONObject jSONObject = new JSONObject();
        try {
            a(jSONObject);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject w() {
        JSONObject jSONObject = new JSONObject();
        com.mbridge.msdk.videocommon.setting.a c = b.b().c();
        return c != null ? c.k() : jSONObject;
    }

    private JSONObject x() {
        JSONObject jSONObject = new JSONObject();
        com.mbridge.msdk.videocommon.setting.c cVar = this.k;
        return cVar != null ? cVar.H() : jSONObject;
    }

    private JSONObject y() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_info", "MAL_16.9.81,3.0.1");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    private JSONObject z() {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("playVideoMute", this.n);
            jSONObject2.put("instanceId", this.A);
            jSONObject.put("sdkSetting", jSONObject2);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public void c(CampaignEx campaignEx) {
        this.x = campaignEx;
    }

    public void click(int i, String str) {
        AppletsModel appletsModel;
        List<CampaignEx> list;
        int i2;
        super.click(i, str);
        CampaignEx campaignEx = this.x;
        if (campaignEx != null && campaignEx.getDynamicTempCode() == 5) {
            b(str);
        }
        if (i == 1) {
            if (this.x == null && (list = this.y) != null && list.size() > 0) {
                this.x = this.y.get(0);
            }
            CampaignEx campaignEx2 = this.x;
            if (campaignEx2 != null) {
                CampaignEx a2 = a(str, campaignEx2);
                if (this.w != 3) {
                    this.w = i;
                }
                a(a2);
                if (!(a2 == null || (appletsModel = AppletModelManager.getInstance().get(a2)) == null)) {
                    appletsModel.setUserClick(true);
                    AppletModelManager.getInstance().replace(appletsModel, a2);
                }
                a(a2, this.t);
            }
        } else if (i == 3) {
            CampaignEx campaignEx3 = this.x;
            if (campaignEx3 == null || campaignEx3.getCbd() <= -2) {
                com.mbridge.msdk.videocommon.setting.c cVar = this.k;
                i2 = cVar != null ? cVar.i() : 1;
            } else {
                i2 = this.x.getCbd();
            }
            if (i2 == -1) {
                a((a.C0256a) new a.b(this, this.m));
            }
            this.w = i;
            click(1, str);
        } else if (i == 4) {
            try {
                this.m.a(true);
            } catch (Throwable th) {
                o0.b("DefaultJSCommon", th.getMessage(), th);
            }
        }
    }

    public void d(String str) {
        this.B = str;
    }

    public String e() {
        o0.a("DefaultJSCommon", "getNotchArea");
        return this.v;
    }

    public void f() {
        super.f();
        try {
            Activity activity = this.t;
            if (activity != null) {
                activity.finish();
            }
        } catch (Throwable th) {
            o0.b("DefaultJSCommon", th.getMessage(), th);
        }
    }

    public String g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playVideoMute", this.n);
            jSONObject.put("userVideoMute", this.o);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public void h(int i) {
        this.z = i;
    }

    public void handlerH5Exception(int i, String str) {
        super.handlerH5Exception(i, str);
        try {
            this.m.a(i, str);
        } catch (Throwable th) {
            o0.b("DefaultJSCommon", th.getMessage(), th);
        }
    }

    public void r() {
        this.u = "";
    }

    public void setActivity(Activity activity) {
        this.t = activity;
    }

    public int v() {
        return this.z;
    }

    private void b(String str) {
        List<CampaignEx> list;
        if (this.x != null && (list = this.y) != null && list.size() != 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("camp_position")) {
                    this.x = this.y.get(jSONObject.getInt("camp_position"));
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public void a(List<CampaignEx> list) {
        this.y = list;
    }

    public void c(boolean z2) {
        this.C = z2;
    }

    public void d(boolean z2) {
        this.D = z2;
    }

    public void h() {
        super.h();
        a.C0256a aVar = this.m;
        if (aVar != null) {
            aVar.a();
        }
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(12:37|38|39|40|(1:42)|43|44|(2:47|45)|56|50|51|61) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x010b */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0115 A[Catch:{ JSONException -> 0x0123 }, LOOP:1: B:45:0x010f->B:47:0x0115, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.mbridge.msdk.foundation.entity.CampaignEx a(java.lang.String r8, com.mbridge.msdk.foundation.entity.CampaignEx r9) {
        /*
            r7 = this;
            java.lang.String r0 = "deep_link"
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            if (r1 == 0) goto L_0x0009
            return r9
        L_0x0009:
            boolean r1 = android.text.TextUtils.isEmpty(r8)
            if (r1 == 0) goto L_0x0015
            if (r9 == 0) goto L_0x0012
            goto L_0x0015
        L_0x0012:
            r9 = 0
            goto L_0x0131
        L_0x0015:
            java.lang.String r1 = "notice"
            boolean r1 = r8.contains(r1)
            if (r1 != 0) goto L_0x00f4
            org.json.JSONObject r0 = com.mbridge.msdk.foundation.entity.CampaignEx.campaignToJsonObject(r9)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            com.mbridge.msdk.foundation.entity.CampaignEx r1 = com.mbridge.msdk.foundation.entity.CampaignEx.parseCampaignWithBackData(r0)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            if (r1 != 0) goto L_0x0028
            r1 = r9
        L_0x0028:
            boolean r2 = android.text.TextUtils.isEmpty(r8)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            if (r2 != 0) goto L_0x00ea
            r7.a((org.json.JSONObject) r0, (com.mbridge.msdk.foundation.entity.CampaignEx) r1)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            r0.<init>(r8)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r8 = com.mbridge.msdk.foundation.same.a.j     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            org.json.JSONObject r8 = r0.optJSONObject(r8)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            if (r8 == 0) goto L_0x0077
            android.app.Activity r0 = r7.t     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r2 = com.mbridge.msdk.foundation.same.a.h     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r2 = r8.getString(r2)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            int r2 = r2.intValue()     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            float r2 = (float) r2     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            int r0 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r0, (float) r2)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            android.app.Activity r2 = r7.t     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r3 = com.mbridge.msdk.foundation.same.a.i     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r3 = r8.getString(r3)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            int r3 = r3.intValue()     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            float r3 = (float) r3     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            int r2 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r2, (float) r3)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            goto L_0x007a
        L_0x0071:
            r8 = move-exception
            goto L_0x00ec
        L_0x0074:
            r8 = move-exception
            goto L_0x00f0
        L_0x0077:
            java.lang.String r0 = "-999"
            r2 = r0
        L_0x007a:
            java.lang.String r3 = r1.getClickURL()     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r0 = com.mbridge.msdk.click.c.a((java.lang.String) r3, (java.lang.String) r0, (java.lang.String) r2)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            r1.setClickURL(r0)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r0 = r1.getNoticeUrl()     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            if (r8 == 0) goto L_0x00ea
            java.util.Iterator r2 = r8.keys()     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            r3.<init>()     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
        L_0x0094:
            boolean r4 = r2.hasNext()     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            if (r4 == 0) goto L_0x00d8
            java.lang.String r4 = "&"
            r3.append(r4)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.Object r4 = r2.next()     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r5 = r8.optString(r4)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r6 = com.mbridge.msdk.foundation.same.a.h     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            boolean r6 = r6.equals(r4)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            if (r6 != 0) goto L_0x00b9
            java.lang.String r6 = com.mbridge.msdk.foundation.same.a.i     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            boolean r6 = r6.equals(r4)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            if (r6 == 0) goto L_0x00cc
        L_0x00b9:
            android.app.Activity r6 = r7.t     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            int r5 = r5.intValue()     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            float r5 = (float) r5     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            int r5 = com.mbridge.msdk.foundation.tools.t0.a((android.content.Context) r6, (float) r5)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
        L_0x00cc:
            r3.append(r4)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r4 = "="
            r3.append(r4)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            r3.append(r5)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            goto L_0x0094
        L_0x00d8:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            r8.<init>()     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            r8.append(r0)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            r8.append(r3)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            java.lang.String r8 = r8.toString()     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
            r1.setNoticeUrl(r8)     // Catch:{ JSONException -> 0x0074, all -> 0x0071 }
        L_0x00ea:
            r9 = r1
            goto L_0x0131
        L_0x00ec:
            r8.printStackTrace()
            goto L_0x0131
        L_0x00f0:
            r8.printStackTrace()
            goto L_0x0131
        L_0x00f4:
            org.json.JSONObject r1 = com.mbridge.msdk.foundation.entity.CampaignEx.campaignToJsonObject(r9)     // Catch:{ JSONException -> 0x0123 }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0123 }
            r2.<init>(r8)     // Catch:{ JSONException -> 0x0123 }
            r7.b(r2)     // Catch:{ JSONException -> 0x0123 }
            boolean r8 = r2.has(r0)     // Catch:{ Exception -> 0x010b }
            if (r8 != 0) goto L_0x010b
            java.lang.String r8 = ""
            r1.put(r0, r8)     // Catch:{ Exception -> 0x010b }
        L_0x010b:
            java.util.Iterator r8 = r2.keys()     // Catch:{ JSONException -> 0x0123 }
        L_0x010f:
            boolean r0 = r8.hasNext()     // Catch:{ JSONException -> 0x0123 }
            if (r0 == 0) goto L_0x0125
            java.lang.Object r0 = r8.next()     // Catch:{ JSONException -> 0x0123 }
            java.lang.String r0 = (java.lang.String) r0     // Catch:{ JSONException -> 0x0123 }
            java.lang.String r3 = r2.getString(r0)     // Catch:{ JSONException -> 0x0123 }
            r1.put(r0, r3)     // Catch:{ JSONException -> 0x0123 }
            goto L_0x010f
        L_0x0123:
            r8 = move-exception
            goto L_0x012e
        L_0x0125:
            com.mbridge.msdk.foundation.entity.CampaignEx r8 = com.mbridge.msdk.foundation.entity.CampaignEx.parseCampaignWithBackData(r1)     // Catch:{ JSONException -> 0x0123 }
            r7.a((org.json.JSONObject) r1, (com.mbridge.msdk.foundation.entity.CampaignEx) r8)     // Catch:{ JSONException -> 0x0123 }
            r9 = r8
            goto L_0x0131
        L_0x012e:
            r8.printStackTrace()
        L_0x0131:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.impl.k.a(java.lang.String, com.mbridge.msdk.foundation.entity.CampaignEx):com.mbridge.msdk.foundation.entity.CampaignEx");
    }

    public void c(String str) {
        this.A = str;
    }

    public String c() {
        this.m.onInitSuccess();
        this.a = true;
        if (TextUtils.isEmpty(this.u)) {
            this.u = A();
        } else {
            String str = this.u;
            this.u = t0.b(str, "tun", k0.y() + "");
        }
        return this.u;
    }

    public String f(int i) {
        switch (i) {
            case 1:
                return y().toString();
            case 2:
                return B().toString();
            case 3:
                return s().toString();
            case 4:
                return C().toString();
            case 5:
                return u().toString();
            case 6:
                return z().toString();
            default:
                return t().toString();
        }
    }

    public k(Activity activity, CampaignEx campaignEx, List<CampaignEx> list) {
        this.t = activity;
        this.x = campaignEx;
        this.y = list;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x0010, code lost:
        r0 = com.mbridge.msdk.setting.h.b().d(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private boolean b(com.mbridge.msdk.foundation.entity.CampaignEx r7) {
        /*
            r6 = this;
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x0038 }
            java.lang.String r0 = r0.b()     // Catch:{ Exception -> 0x0038 }
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x0038 }
            r2 = 0
            if (r1 != 0) goto L_0x0022
            com.mbridge.msdk.setting.h r1 = com.mbridge.msdk.setting.h.b()     // Catch:{ Exception -> 0x0038 }
            com.mbridge.msdk.setting.g r0 = r1.d(r0)     // Catch:{ Exception -> 0x0038 }
            if (r0 == 0) goto L_0x0022
            long r0 = r0.a0()     // Catch:{ Exception -> 0x0038 }
            r4 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r4
            goto L_0x0023
        L_0x0022:
            r0 = r2
        L_0x0023:
            com.mbridge.msdk.videocommon.setting.b r4 = com.mbridge.msdk.videocommon.setting.b.b()     // Catch:{ Exception -> 0x0038 }
            com.mbridge.msdk.videocommon.setting.a r4 = r4.c()     // Catch:{ Exception -> 0x0038 }
            if (r4 == 0) goto L_0x0031
            long r2 = r4.e()     // Catch:{ Exception -> 0x0038 }
        L_0x0031:
            if (r7 == 0) goto L_0x0038
            boolean r7 = r7.isSpareOffer(r2, r0)     // Catch:{ Exception -> 0x0038 }
            return r7
        L_0x0038:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.impl.k.b(com.mbridge.msdk.foundation.entity.CampaignEx):boolean");
    }

    private void c(JSONObject jSONObject) {
        try {
            Context d = c.m().d();
            String obj = w0.a(d, "MBridge_ConfirmTitle" + this.j, "").toString();
            String obj2 = w0.a(d, "MBridge_ConfirmContent" + this.j, "").toString();
            String obj3 = w0.a(d, "MBridge_CancelText" + this.j, "").toString();
            String obj4 = w0.a(d, "MBridge_ConfirmText" + this.j, "").toString();
            if (!TextUtils.isEmpty(obj)) {
                jSONObject.put("confirm_title", obj);
            }
            if (!TextUtils.isEmpty(obj2)) {
                jSONObject.put("confirm_description", obj2);
            }
            if (!TextUtils.isEmpty(obj3)) {
                jSONObject.put("confirm_t", obj3);
            }
            if (!TextUtils.isEmpty(obj4)) {
                jSONObject.put("confirm_c_play", obj4);
            }
            if (!TextUtils.isEmpty(obj4)) {
                jSONObject.put("confirm_c_rv", obj4);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(JSONObject jSONObject, CampaignEx campaignEx) {
        try {
            String optString = jSONObject.optString("unitId");
            if (!TextUtils.isEmpty(optString)) {
                campaignEx.setCampaignUnitId(optString);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void a(int i, String str) {
        super.a(i, str);
        if (i == 2) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                a aVar = new a(jSONObject.optString(NotificationCompat.CATEGORY_EVENT, NotificationCompat.CATEGORY_EVENT), jSONObject.optString("template", x4.f), jSONObject.optString(TtmlNode.TAG_LAYOUT, x4.f), jSONObject.optString(MBridgeConstans.PROPERTIES_UNIT_ID, this.j), k0.s(this.t.getApplication()));
                if (d.a().e()) {
                    com.mbridge.msdk.foundation.same.threadpool.a.b().execute(aVar);
                } else {
                    aVar.run();
                }
            } catch (Throwable th) {
                o0.b("DefaultJSCommon", th.getMessage(), th);
            }
        }
    }

    private void a(CampaignEx campaignEx) {
        try {
            int i = this.w;
            if (i == 3) {
                campaignEx.setClickTempSource(2);
                if (campaignEx.getTriggerClickSource() == 0) {
                    campaignEx.setTriggerClickSource(2);
                }
            } else if (i == 1 && campaignEx.getClickTempSource() != 2) {
                campaignEx.setClickTempSource(1);
            }
        } catch (Exception e) {
            o0.b("DefaultJSCommon", e.getMessage());
        }
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.v = str;
        }
    }
}
