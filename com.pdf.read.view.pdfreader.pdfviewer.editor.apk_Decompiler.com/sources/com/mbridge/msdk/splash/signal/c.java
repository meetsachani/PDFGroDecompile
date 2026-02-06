package com.mbridge.msdk.splash.signal;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.db.j;
import com.mbridge.msdk.foundation.db.m;
import com.mbridge.msdk.foundation.download.download.H5DownLoadManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.l;
import com.mbridge.msdk.foundation.same.buffer.b;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.s0;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class c {
    /* access modifiers changed from: private */
    public static String a = "SplashSignalUtils";

    /* renamed from: b  reason: collision with root package name */
    private static int f5887b = 0;
    private static int c = 1;

    public class a implements Runnable {
        final /* synthetic */ CampaignEx a;

        public a(CampaignEx campaignEx) {
            this.a = campaignEx;
        }

        public void run() {
            try {
                j a2 = j.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d()));
                if (a2 != null) {
                    if (!a2.a(this.a.getId())) {
                        com.mbridge.msdk.foundation.entity.g gVar = new com.mbridge.msdk.foundation.entity.g();
                        gVar.a(this.a.getId());
                        gVar.b(this.a.getFca());
                        gVar.c(this.a.getFcb());
                        gVar.a(0);
                        gVar.d(1);
                        gVar.a(System.currentTimeMillis());
                        a2.b(gVar);
                    } else {
                        a2.b(this.a.getId());
                    }
                }
                c.b(this.a.getCampaignUnitId(), this.a);
            } catch (Throwable th) {
                o0.b(c.a, th.getMessage(), th);
            }
        }
    }

    public static void b(Object obj, JSONObject jSONObject) {
        try {
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            if (optJSONObject == null) {
                a(obj, "data is empty");
                return;
            }
            CampaignEx parseCampaignWithBackData = CampaignEx.parseCampaignWithBackData(optJSONObject);
            if (parseCampaignWithBackData == null) {
                a(obj, "data camapign is empty");
                return;
            }
            a(parseCampaignWithBackData);
            b(obj, "");
        } catch (Throwable th) {
            a(obj, th.getMessage());
        }
    }

    public static void a(Object obj, JSONObject jSONObject) {
        String str;
        String str2;
        JSONArray jSONArray;
        String str3;
        int i;
        boolean z;
        String str4;
        Object obj2 = obj;
        JSONObject jSONObject2 = jSONObject;
        String str5 = "";
        JSONObject jSONObject3 = new JSONObject();
        String str6 = "message";
        int i2 = 1;
        if (jSONObject2 == null) {
            try {
                jSONObject3.put("code", 1);
                jSONObject3.put(str6, "params is null");
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            } catch (JSONException e) {
                o0.a(a, e.getMessage());
            }
        } else {
            try {
                jSONObject3.put("code", 0);
                jSONObject3.put(str6, str5);
                JSONArray jSONArray2 = jSONObject2.getJSONArray("resource");
                if (jSONArray2 != null) {
                    try {
                        if (jSONArray2.length() > 0) {
                            JSONArray jSONArray3 = new JSONArray();
                            int length = jSONArray2.length();
                            int i3 = 0;
                            while (i3 < length) {
                                JSONObject jSONObject4 = jSONArray2.getJSONObject(i3);
                                String optString = jSONObject4.optString("ref", str5);
                                int i4 = jSONObject4.getInt("type");
                                JSONObject jSONObject5 = new JSONObject();
                                if (i4 == i2) {
                                    if (!TextUtils.isEmpty(optString)) {
                                        JSONObject jSONObject6 = new JSONObject();
                                        l b2 = m.a((f) g.a(com.mbridge.msdk.foundation.controller.c.m().d())).b(optString);
                                        if (b2 != null) {
                                            jSONArray = jSONArray2;
                                            i = length;
                                            o0.a(a, "VideoBean not null");
                                            jSONObject6.put("type", 1);
                                            jSONObject6.put("videoDataLength", b2.d());
                                            String e2 = b2.e();
                                            str2 = str6;
                                            if (TextUtils.isEmpty(e2)) {
                                                o0.a(a, "VideoPath null");
                                                jSONObject6.put("path", str5);
                                                jSONObject6.put("path4Web", str5);
                                                str3 = str5;
                                            } else {
                                                str3 = str5;
                                                o0.a(a, "VideoPath not null");
                                                jSONObject6.put("path", e2);
                                                jSONObject6.put("path4Web", e2);
                                            }
                                            if (b2.b() == 5) {
                                                jSONObject6.put("downloaded", 1);
                                                z = false;
                                            } else {
                                                z = false;
                                                jSONObject6.put("downloaded", 0);
                                            }
                                            jSONObject5.put(optString, jSONObject6);
                                            jSONArray3.put(jSONObject5);
                                        } else {
                                            str3 = str5;
                                            str2 = str6;
                                            jSONArray = jSONArray2;
                                            i = length;
                                            z = false;
                                            o0.a(a, "VideoBean null");
                                        }
                                        i3++;
                                        jSONArray2 = jSONArray;
                                        boolean z2 = z;
                                        length = i;
                                        str6 = str2;
                                        str5 = str3;
                                        i2 = 1;
                                    }
                                }
                                str3 = str5;
                                str2 = str6;
                                jSONArray = jSONArray2;
                                i = length;
                                z = false;
                                if (i4 == 2 && !TextUtils.isEmpty(optString)) {
                                    JSONObject jSONObject7 = new JSONObject();
                                    jSONObject7.put("type", 2);
                                    jSONObject7.put("path", H5DownLoadManager.getInstance().getH5ResAddress(optString) == null ? str3 : H5DownLoadManager.getInstance().getH5ResAddress(optString));
                                    jSONObject5.put(optString, jSONObject7);
                                    jSONArray3.put(jSONObject5);
                                    i3++;
                                    jSONArray2 = jSONArray;
                                    boolean z22 = z;
                                    length = i;
                                    str6 = str2;
                                    str5 = str3;
                                    i2 = 1;
                                } else if (i4 != 3 || TextUtils.isEmpty(optString)) {
                                    if (i4 == 4 && !TextUtils.isEmpty(optString)) {
                                        JSONObject jSONObject8 = new JSONObject();
                                        jSONObject8.put("type", 4);
                                        jSONObject8.put("path", s0.a(optString) == null ? str3 : s0.a(optString));
                                        jSONObject5.put(optString, jSONObject8);
                                        jSONArray3.put(jSONObject5);
                                    }
                                    i3++;
                                    jSONArray2 = jSONArray;
                                    boolean z222 = z;
                                    length = i;
                                    str6 = str2;
                                    str5 = str3;
                                    i2 = 1;
                                } else {
                                    try {
                                        File file = new File(optString);
                                        if (file.exists() && file.isFile() && file.canRead()) {
                                            o0.a(a, "getFileInfo Mraid file " + optString);
                                            str4 = "file:////" + optString;
                                            JSONObject jSONObject9 = new JSONObject();
                                            jSONObject9.put("type", 3);
                                            jSONObject9.put("path", str4);
                                            jSONObject5.put(optString, jSONObject9);
                                            jSONArray3.put(jSONObject5);
                                            i3++;
                                            jSONArray2 = jSONArray;
                                            boolean z2222 = z;
                                            length = i;
                                            str6 = str2;
                                            str5 = str3;
                                            i2 = 1;
                                        }
                                    } catch (Throwable th) {
                                        if (MBridgeConstans.DEBUG) {
                                            th.printStackTrace();
                                        }
                                    }
                                    str4 = str3;
                                    JSONObject jSONObject92 = new JSONObject();
                                    jSONObject92.put("type", 3);
                                    jSONObject92.put("path", str4);
                                    jSONObject5.put(optString, jSONObject92);
                                    jSONArray3.put(jSONObject5);
                                    i3++;
                                    jSONArray2 = jSONArray;
                                    boolean z22222 = z;
                                    length = i;
                                    str6 = str2;
                                    str5 = str3;
                                    i2 = 1;
                                }
                            }
                            String str7 = str6;
                            jSONObject3.put("resource", jSONArray3);
                            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        str = str2;
                        jSONObject3.put("code", 1);
                        jSONObject3.put(str, th.getLocalizedMessage());
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                    }
                }
                String str8 = str6;
                try {
                    jSONObject3.put("code", 1);
                    str = str8;
                    try {
                        jSONObject3.put(str, "resource is null");
                        com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
                    } catch (JSONException e3) {
                        e = e3;
                    }
                } catch (JSONException e4) {
                    e = e4;
                    str = str8;
                    try {
                        o0.a(a, e.getMessage());
                    } catch (Throwable th3) {
                        th = th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                str = str6;
                jSONObject3.put("code", 1);
                jSONObject3.put(str, th.getLocalizedMessage());
                com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj2, Base64.encodeToString(jSONObject3.toString().getBytes(), 2));
            }
        }
    }

    public static void b(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", f5887b);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", str);
            jSONObject.put("data", jSONObject2);
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            a(obj, e.getMessage());
            o0.a(a, e.getMessage());
        }
    }

    /* access modifiers changed from: private */
    public static void b(String str, CampaignEx campaignEx) {
        if (b.m != null && !TextUtils.isEmpty(campaignEx.getId())) {
            b.a(str, campaignEx, "splash");
        }
    }

    public static String a(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            String jSONObject2 = jSONObject.toString();
            if (!TextUtils.isEmpty(jSONObject2)) {
                return Base64.encodeToString(jSONObject2.getBytes(), 2);
            }
        } catch (Throwable unused) {
            o0.b(a, "code to string is error");
        }
        return "";
    }

    public static void a(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", c);
            jSONObject.put("message", str);
            jSONObject.put("data", new JSONObject());
            com.mbridge.msdk.mbsignalcommon.windvane.f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Exception e) {
            o0.a(a, e.getMessage());
        }
    }

    public static void a(CampaignEx campaignEx) {
        new Thread(new a(campaignEx)).start();
    }

    public static void a(WebView webView, String str, String str2) {
        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView, str, str2);
    }

    public static void a(WebView webView) {
        o0.b(a, "fireOnSignalCommunication");
        com.mbridge.msdk.mbsignalcommon.windvane.f.a().a(webView);
    }
}
