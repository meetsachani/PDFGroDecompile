package com.mbridge.msdk.mbbanner.common.communication;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.d9;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.db.m;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s;
import com.mbridge.msdk.foundation.tools.s0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.mbsignalcommon.communication.c;
import com.mbridge.msdk.mbsignalcommon.communication.d;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.setting.l;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b extends c {

    /* renamed from: b  reason: collision with root package name */
    private WeakReference<Context> f5673b;
    private List<CampaignEx> c;
    private String d;
    private String e;
    private int f;
    private com.mbridge.msdk.mbbanner.common.listener.a g;
    private BannerExpandDialog h;
    private boolean i = false;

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
            } catch (Exception e) {
                o0.b("BannerSignalCommunicationImpl", e.getMessage());
            }
        }
    }

    public b(Context context, String str, String str2) {
        this.d = str;
        this.e = str2;
        this.f5673b = new WeakReference<>(context);
    }

    public void a(com.mbridge.msdk.mbbanner.common.listener.a aVar) {
        if (aVar != null) {
            this.g = aVar;
        }
    }

    public void click(Object obj, String str) {
        o0.b("BannerSignalCommunicationImpl", "click");
        try {
            List<CampaignEx> list = this.c;
            if (list != null) {
                CampaignEx campaignEx = list.size() > 0 ? this.c.get(0) : null;
                if (!TextUtils.isEmpty(str)) {
                    JSONObject campaignToJsonObject = CampaignEx.campaignToJsonObject(campaignEx);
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
                    com.mbridge.msdk.mbbanner.common.listener.a aVar = this.g;
                    if (aVar != null) {
                        aVar.a(campaignEx);
                    }
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        } catch (Throwable th) {
            o0.b("BannerSignalCommunicationImpl", "click", th);
        }
    }

    public void close() {
        o0.b("BannerSignalCommunicationImpl", "close");
        try {
            com.mbridge.msdk.mbbanner.common.listener.a aVar = this.g;
            if (aVar != null) {
                aVar.close();
            }
        } catch (Throwable th) {
            o0.b("BannerSignalCommunicationImpl", "close", th);
        }
    }

    public void d(Object obj, String str) {
        C5436HISPj7KHQ7.OooO("sendImpressions:", str, "BannerSignalCommunicationImpl");
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONArray(str);
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    String string = jSONArray.getString(i2);
                    for (CampaignEx next : this.c) {
                        if (next.getId().equals(string)) {
                            com.mbridge.msdk.foundation.same.buffer.b.a(this.e, next, "banner");
                            arrayList.add(string);
                        }
                    }
                }
                com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new a(arrayList));
            }
        } catch (Throwable th) {
            o0.b("BannerSignalCommunicationImpl", "sendImpressions", th);
        }
    }

    public void expand(String str, boolean z) {
        Context context;
        String str2;
        String str3 = "";
        try {
            if (getMraidCampaign() != null) {
                if (TextUtils.isEmpty(getMraidCampaign().getBannerHtml())) {
                    str2 = getMraidCampaign().getBannerUrl();
                } else {
                    str2 = "file:////" + getMraidCampaign().getBannerHtml();
                }
                str3 = str2;
            }
            Bundle bundle = new Bundle();
            if (!TextUtils.isEmpty(str)) {
                str3 = str;
            }
            bundle.putString("url", str3);
            bundle.putBoolean("shouldUseCustomClose", z);
            WeakReference<Context> weakReference = this.f5673b;
            if (!(weakReference == null || (context = weakReference.get()) == null)) {
                BannerExpandDialog bannerExpandDialog = this.h;
                if (bannerExpandDialog == null || !bannerExpandDialog.isShowing()) {
                    BannerExpandDialog bannerExpandDialog2 = new BannerExpandDialog(context, bundle, this.g);
                    this.h = bannerExpandDialog2;
                    bannerExpandDialog2.setCampaignList(this.e, this.c);
                    this.h.show();
                } else {
                    return;
                }
            }
            com.mbridge.msdk.mbbanner.common.listener.a aVar = this.g;
            if (aVar != null) {
                aVar.a(true);
            }
            com.mbridge.msdk.mbbanner.common.report.a.a(this.e, getMraidCampaign(), str);
        } catch (Throwable th) {
            o0.b("BannerSignalCommunicationImpl", "expand", th);
        }
    }

    public void getFileInfo(Object obj, String str) {
        if (TextUtils.isEmpty(str)) {
            d.a(obj, "params is empty");
            return;
        }
        try {
            a(obj, new JSONObject(str));
        } catch (Throwable th) {
            o0.a("BannerSignalCommunicationImpl", th.getMessage());
        }
    }

    public CampaignEx getMraidCampaign() {
        List<CampaignEx> list = this.c;
        if (list == null || list.size() <= 0) {
            return null;
        }
        return this.c.get(0);
    }

    public void init(Object obj, String str) {
        o0.b("BannerSignalCommunicationImpl", "BANNER INIT INVOKE");
        try {
            JSONObject jSONObject = new JSONObject();
            s sVar = new s(com.mbridge.msdk.foundation.controller.c.m().d());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("dev_close_state", this.f);
            jSONObject.put("sdkSetting", jSONObject2);
            jSONObject.put("device", sVar.a());
            jSONObject.put("campaignList", CampaignEx.parseCamplistToJson(this.c));
            l e2 = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b(), this.e);
            if (e2 == null) {
                e2 = l.i(this.e);
            }
            if (!TextUtils.isEmpty(this.d)) {
                e2.d(this.d);
            }
            jSONObject.put("unitSetting", e2.M());
            String e3 = h.b().e(com.mbridge.msdk.foundation.controller.c.m().b());
            if (!TextUtils.isEmpty(e3)) {
                jSONObject.put("appSetting", new JSONObject(e3));
            }
            jSONObject.put("sdk_info", com.mbridge.msdk.mbsignalcommon.base.d.a);
            o0.b("BannerSignalCommunicationImpl", d9.a.f + jSONObject.toString());
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            o0.b("BannerSignalCommunicationImpl", d9.a.f, th);
        }
    }

    public void open(String str) {
        o0.b("BannerSignalCommunicationImpl", MRAIDPresenter.OPEN);
        try {
            o0.b("BannerSignalCommunicationImpl", str);
            if (this.c.size() > 1) {
                com.mbridge.msdk.foundation.controller.c.m().d().startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                str = null;
            }
            com.mbridge.msdk.mbbanner.common.listener.a aVar = this.g;
            if (aVar != null) {
                aVar.a(true, str);
            }
        } catch (Throwable th) {
            o0.b("BannerSignalCommunicationImpl", MRAIDPresenter.OPEN, th);
        }
    }

    public void readyStatus(Object obj, String str) {
        if (obj != null) {
            try {
                int optInt = new JSONObject(str).optInt("isReady", 1);
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, d.a(0));
                com.mbridge.msdk.mbbanner.common.listener.a aVar = this.g;
                if (aVar != null) {
                    aVar.readyStatus(optInt);
                }
            } catch (Throwable th) {
                o0.b("BannerSignalCommunicationImpl", "readyStatus", th);
            }
        }
    }

    public void reportUrls(Object obj, String str) {
        Object obj2 = obj;
        String str2 = str;
        o0.a("BannerSignalCommunicationImpl", "reportUrls:" + str2);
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
                        List<CampaignEx> list = this.c;
                        if (list != null) {
                            campaignEx = list.get(0);
                        }
                        com.mbridge.msdk.click.a.a(d2, campaignEx, "", a2, false, optInt != 0);
                    } else {
                        Context d3 = com.mbridge.msdk.foundation.controller.c.m().d();
                        List<CampaignEx> list2 = this.c;
                        if (list2 != null) {
                            campaignEx = list2.get(0);
                        }
                        com.mbridge.msdk.click.a.a(d3, campaignEx, "", a2, false, optInt != 0, optInt2);
                    }
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, d.a(0));
            } catch (Throwable th) {
                o0.b("BannerSignalCommunicationImpl", "reportUrls", th);
            }
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        o0.b("BannerSignalCommunicationImpl", "toggleCloseBtn");
        try {
            if (!TextUtils.isEmpty(str)) {
                int optInt = new JSONObject(str).optInt("state");
                com.mbridge.msdk.mbbanner.common.listener.a aVar = this.g;
                if (aVar != null) {
                    aVar.toggleCloseBtn(optInt);
                }
            }
        } catch (Throwable th) {
            o0.b("BannerSignalCommunicationImpl", "toggleCloseBtn", th);
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        o0.b("BannerSignalCommunicationImpl", "triggerCloseBtn");
        try {
            if (!TextUtils.isEmpty(str)) {
                String optString = new JSONObject(str).optString("state");
                com.mbridge.msdk.mbbanner.common.listener.a aVar = this.g;
                if (aVar != null) {
                    aVar.triggerCloseBtn(optString);
                }
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, d.a(0));
            }
        } catch (Throwable th) {
            o0.b("BannerSignalCommunicationImpl", "triggerCloseBtn", th);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, d.a(-1));
        }
    }

    public void unload() {
        close();
    }

    public void useCustomClose(boolean z) {
        int i2 = z ? 2 : 1;
        try {
            com.mbridge.msdk.mbbanner.common.listener.a aVar = this.g;
            if (aVar != null) {
                aVar.toggleCloseBtn(i2);
            }
        } catch (Throwable th) {
            o0.b("BannerSignalCommunicationImpl", "useCustomClose", th);
        }
    }

    public void a(List<CampaignEx> list) {
        this.c = list;
    }

    public void a(int i2) {
        this.f = i2;
    }

    public void a() {
        if (this.g != null) {
            this.g = null;
        }
        if (this.h != null) {
            this.h = null;
        }
    }

    public static void a(Object obj, JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        int i2;
        boolean z;
        String str5;
        String str6;
        String str7;
        Object obj2 = obj;
        JSONObject jSONObject2 = jSONObject;
        JSONObject jSONObject3 = new JSONObject();
        String str8 = "message";
        String str9 = "code";
        int i3 = 1;
        if (jSONObject2 == null) {
            try {
                jSONObject3.put(str9, 1);
                jSONObject3.put(str8, "params is null");
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            } catch (JSONException e2) {
                o0.a("BannerSignalCommunicationImpl", e2.getMessage());
            }
        } else {
            try {
                jSONObject3.put(str9, 0);
                jSONObject3.put(str8, "");
                JSONArray jSONArray = jSONObject2.getJSONArray("resource");
                if (jSONArray != null) {
                    try {
                        if (jSONArray.length() > 0) {
                            JSONArray jSONArray2 = new JSONArray();
                            int length = jSONArray.length();
                            int i4 = 0;
                            while (i4 < length) {
                                JSONObject jSONObject4 = jSONArray.getJSONObject(i4);
                                String optString = jSONObject4.optString("ref", "");
                                int i5 = jSONObject4.getInt("type");
                                JSONObject jSONObject5 = new JSONObject();
                                JSONArray jSONArray3 = jSONArray;
                                if (i5 == i3) {
                                    if (!TextUtils.isEmpty(optString)) {
                                        JSONObject jSONObject6 = new JSONObject();
                                        com.mbridge.msdk.foundation.entity.l b2 = m.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d())).b(optString);
                                        if (b2 != null) {
                                            i2 = length;
                                            o0.a("BannerSignalCommunicationImpl", "VideoBean not null");
                                            jSONObject6.put("type", 1);
                                            str3 = str8;
                                            try {
                                                jSONObject6.put("videoDataLength", b2.d());
                                                String e3 = b2.e();
                                                str4 = str9;
                                                if (TextUtils.isEmpty(e3)) {
                                                    o0.a("BannerSignalCommunicationImpl", "VideoPath null");
                                                    jSONObject6.put("path", "");
                                                    jSONObject6.put("path4Web", "");
                                                } else {
                                                    o0.a("BannerSignalCommunicationImpl", "VideoPath not null");
                                                    jSONObject6.put("path", e3);
                                                    jSONObject6.put("path4Web", e3);
                                                }
                                                if (b2.b() == 5) {
                                                    jSONObject6.put("downloaded", 1);
                                                    z = false;
                                                } else {
                                                    z = false;
                                                    jSONObject6.put("downloaded", 0);
                                                }
                                                jSONObject5.put(optString, jSONObject6);
                                                jSONArray2.put(jSONObject5);
                                            } catch (Throwable th) {
                                                th = th;
                                                str = str3;
                                                str2 = str4;
                                                jSONObject3.put(str2, 1);
                                                jSONObject3.put(str, th.getLocalizedMessage());
                                                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                                            }
                                        } else {
                                            str3 = str8;
                                            str4 = str9;
                                            i2 = length;
                                            z = false;
                                            o0.a("BannerSignalCommunicationImpl", "VideoBean null");
                                        }
                                        i4++;
                                        jSONArray = jSONArray3;
                                        boolean z2 = z;
                                        length = i2;
                                        str8 = str3;
                                        str9 = str4;
                                        i3 = 1;
                                    }
                                }
                                str3 = str8;
                                str4 = str9;
                                i2 = length;
                                z = false;
                                if (i5 == 2 && !TextUtils.isEmpty(optString)) {
                                    JSONObject jSONObject7 = new JSONObject();
                                    jSONObject7.put("type", 2);
                                    if (H5DownLoadManager.getInstance().getResAddress(optString) == null) {
                                        str7 = "";
                                    } else {
                                        str7 = H5DownLoadManager.getInstance().getH5ResAddress(optString);
                                    }
                                    jSONObject7.put("path", str7);
                                    jSONObject5.put(optString, jSONObject7);
                                    jSONArray2.put(jSONObject5);
                                    i4++;
                                    jSONArray = jSONArray3;
                                    boolean z22 = z;
                                    length = i2;
                                    str8 = str3;
                                    str9 = str4;
                                    i3 = 1;
                                } else if (i5 != 3 || TextUtils.isEmpty(optString)) {
                                    if (i5 == 4 && !TextUtils.isEmpty(optString)) {
                                        JSONObject jSONObject8 = new JSONObject();
                                        jSONObject8.put("type", 4);
                                        if (s0.a(optString) == null) {
                                            str5 = "";
                                        } else {
                                            str5 = s0.a(optString);
                                        }
                                        jSONObject8.put("path", str5);
                                        jSONObject5.put(optString, jSONObject8);
                                        jSONArray2.put(jSONObject5);
                                    }
                                    i4++;
                                    jSONArray = jSONArray3;
                                    boolean z222 = z;
                                    length = i2;
                                    str8 = str3;
                                    str9 = str4;
                                    i3 = 1;
                                } else {
                                    try {
                                        File file = new File(optString);
                                        if (file.exists() && file.isFile() && file.canRead()) {
                                            o0.a("BannerSignalCommunicationImpl", "getFileInfo Mraid file " + optString);
                                            str6 = "file:////" + optString;
                                            JSONObject jSONObject9 = new JSONObject();
                                            jSONObject9.put("type", 3);
                                            jSONObject9.put("path", str6);
                                            jSONObject5.put(optString, jSONObject9);
                                            jSONArray2.put(jSONObject5);
                                            i4++;
                                            jSONArray = jSONArray3;
                                            boolean z2222 = z;
                                            length = i2;
                                            str8 = str3;
                                            str9 = str4;
                                            i3 = 1;
                                        }
                                    } catch (Throwable th2) {
                                        if (MBridgeConstans.DEBUG) {
                                            th2.printStackTrace();
                                        }
                                    }
                                    str6 = "";
                                    JSONObject jSONObject92 = new JSONObject();
                                    jSONObject92.put("type", 3);
                                    jSONObject92.put("path", str6);
                                    jSONObject5.put(optString, jSONObject92);
                                    jSONArray2.put(jSONObject5);
                                    i4++;
                                    jSONArray = jSONArray3;
                                    boolean z22222 = z;
                                    length = i2;
                                    str8 = str3;
                                    str9 = str4;
                                    i3 = 1;
                                }
                            }
                            String str10 = str8;
                            String str11 = str9;
                            jSONObject3.put("resource", jSONArray2);
                            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        str3 = str8;
                        str4 = str9;
                        str = str3;
                        str2 = str4;
                        jSONObject3.put(str2, 1);
                        jSONObject3.put(str, th.getLocalizedMessage());
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                    }
                }
                String str12 = str8;
                str2 = str9;
                try {
                    jSONObject3.put(str2, 1);
                    str = str12;
                    try {
                        jSONObject3.put(str, "resource is null");
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                    } catch (JSONException e4) {
                        e = e4;
                    }
                } catch (JSONException e5) {
                    e = e5;
                    str = str12;
                    try {
                        o0.a("BannerSignalCommunicationImpl", e.getMessage());
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    str = str12;
                    jSONObject3.put(str2, 1);
                    jSONObject3.put(str, th.getLocalizedMessage());
                    com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                }
            } catch (Throwable th6) {
                th = th6;
                str = str8;
                str2 = str9;
                jSONObject3.put(str2, 1);
                jSONObject3.put(str, th.getLocalizedMessage());
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            }
        }
    }
}
