package com.mbridge.msdk.video.signal.communication;

import android.text.TextUtils;
import android.util.Base64;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.inmobi.media.C6067x0;
import com.inmobi.unification.sdk.InitializationStatus;
import com.ironsource.d9;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.buffer.b;
import com.mbridge.msdk.foundation.same.directory.c;
import com.mbridge.msdk.foundation.same.directory.e;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbsignalcommon.windvane.AbsFeedBackForH5;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.a;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.video.bt.component.d;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import com.mbridge.msdk.video.signal.impl.j;
import com.mbridge.msdk.video.signal.impl.k;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class BaseVideoCommunication extends AbsFeedBackForH5 implements IVideoCommunication {
    protected IJSFactory g;
    private FastKV h = null;

    private String a(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            String jSONObject2 = jSONObject.toString();
            if (!TextUtils.isEmpty(jSONObject2)) {
                return Base64.encodeToString(jSONObject2.getBytes(), 2);
            }
        } catch (Throwable unused) {
            o0.b("JS-Video-Brigde", "code to string is error");
        }
        return "";
    }

    private String b(int i) {
        switch (i) {
            case 1:
                return "sdk_info";
            case 2:
                return MBridgeConstans.PROPERTIES_UNIT_ID;
            case 3:
                return "appSetting";
            case 4:
                return "unitSetting";
            case 5:
                return "device";
            case 6:
                return "sdkSetting";
            default:
                return "";
        }
    }

    public void appendSubView(Object obj, String str) {
        a(obj, str);
        try {
            d.c().a(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("appendSubView error ", "JS-Video-Brigde", th);
        }
    }

    public void appendViewTo(Object obj, String str) {
        a(obj, str);
        try {
            d.c().b(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("appendViewTo error ", "JS-Video-Brigde", th);
        }
    }

    public void bringViewToFront(Object obj, String str) {
        a(obj, str);
        try {
            d.c().c(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("bringViewToFront error ", "JS-Video-Brigde", th);
        }
    }

    public void broadcast(Object obj, String str) {
        a(obj, str);
        try {
            d.c().d(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("broadcast error ", "JS-Video-Brigde", th);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0089, code lost:
        com.mbridge.msdk.mbsignalcommon.communication.d.a(r8, "exception: " + r9.getLocalizedMessage());
        com.mbridge.msdk.foundation.tools.o0.b("JS-Video-Brigde", "cai", r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00a0, code lost:
        com.mbridge.msdk.mbsignalcommon.communication.d.a(r8, "exception: " + r9.getLocalizedMessage());
        com.mbridge.msdk.foundation.tools.o0.b("JS-Video-Brigde", "cai", r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0034, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0036, code lost:
        r9 = move-exception;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:6:0x0034 A[Catch:{ JSONException -> 0x0036, all -> 0x0034 }, ExcHandler: all (r9v2 'th' java.lang.Throwable A[CUSTOM_DECLARE, Catch:{ JSONException -> 0x0036, all -> 0x0034 }]), Splitter:B:2:0x001d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void cai(java.lang.Object r8, java.lang.String r9) {
        /*
            r7 = this;
            java.lang.String r0 = "cai"
            java.lang.String r1 = "exception: "
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "cai:"
            r2.<init>(r3)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "JS-Video-Brigde"
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r3, (java.lang.String) r2)
            boolean r2 = android.text.TextUtils.isEmpty(r9)
            if (r2 != 0) goto L_0x00b6
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0036, all -> 0x0034 }
            r2.<init>(r9)     // Catch:{ JSONException -> 0x0036, all -> 0x0034 }
            java.lang.String r9 = "packageName"
            java.lang.String r9 = r2.optString(r9)     // Catch:{ JSONException -> 0x0036, all -> 0x0034 }
            boolean r2 = android.text.TextUtils.isEmpty(r9)     // Catch:{ JSONException -> 0x0036, all -> 0x0034 }
            if (r2 == 0) goto L_0x0038
            java.lang.String r2 = "packageName is empty"
            com.mbridge.msdk.mbsignalcommon.communication.d.a((java.lang.Object) r8, (java.lang.String) r2)     // Catch:{ JSONException -> 0x0036, all -> 0x0034 }
            goto L_0x0038
        L_0x0034:
            r9 = move-exception
            goto L_0x0089
        L_0x0036:
            r9 = move-exception
            goto L_0x00a0
        L_0x0038:
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ JSONException -> 0x0036, all -> 0x0034 }
            android.content.Context r2 = r2.d()     // Catch:{ JSONException -> 0x0036, all -> 0x0034 }
            boolean r9 = com.mbridge.msdk.foundation.tools.t0.c((android.content.Context) r2, (java.lang.String) r9)     // Catch:{ JSONException -> 0x0036, all -> 0x0034 }
            r2 = 2
            if (r9 == 0) goto L_0x0049
            r9 = 1
            goto L_0x004a
        L_0x0049:
            r9 = r2
        L_0x004a:
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            r4.<init>()     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            java.lang.String r5 = "code"
            int r6 = com.mbridge.msdk.mbsignalcommon.communication.d.f5744b     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            r4.put(r5, r6)     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            r5.<init>()     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            java.lang.String r6 = "result"
            r5.put(r6, r9)     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            java.lang.String r9 = "data"
            r4.put(r9, r5)     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            com.mbridge.msdk.mbsignalcommon.windvane.f r9 = com.mbridge.msdk.mbsignalcommon.windvane.f.a()     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            java.lang.String r4 = r4.toString()     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            byte[] r4 = r4.getBytes()     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            java.lang.String r2 = android.util.Base64.encodeToString(r4, r2)     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            r9.b(r8, r2)     // Catch:{ Exception -> 0x0079, all -> 0x0034 }
            goto L_0x00b6
        L_0x0079:
            r9 = move-exception
            java.lang.String r2 = r9.getMessage()     // Catch:{ JSONException -> 0x0036, all -> 0x0034 }
            com.mbridge.msdk.mbsignalcommon.communication.d.a((java.lang.Object) r8, (java.lang.String) r2)     // Catch:{ JSONException -> 0x0036, all -> 0x0034 }
            java.lang.String r9 = r9.getMessage()     // Catch:{ JSONException -> 0x0036, all -> 0x0034 }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r3, (java.lang.String) r9)     // Catch:{ JSONException -> 0x0036, all -> 0x0034 }
            goto L_0x00b6
        L_0x0089:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.String r1 = r9.getLocalizedMessage()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.mbridge.msdk.mbsignalcommon.communication.d.a((java.lang.Object) r8, (java.lang.String) r1)
            com.mbridge.msdk.foundation.tools.o0.b(r3, r0, r9)
            goto L_0x00b6
        L_0x00a0:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>(r1)
            java.lang.String r1 = r9.getLocalizedMessage()
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.mbridge.msdk.mbsignalcommon.communication.d.a((java.lang.Object) r8, (java.lang.String) r1)
            com.mbridge.msdk.foundation.tools.o0.b(r3, r0, r9)
        L_0x00b6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.communication.BaseVideoCommunication.cai(java.lang.Object, java.lang.String):void");
    }

    public void clearAllCache(Object obj, String str) {
        if (com.mbridge.msdk.foundation.controller.d.a().e() && this.h == null) {
            try {
                this.h = new FastKV.Builder(e.b(c.MBRIDGE_700_CONFIG), "MBridgeH5CacheSP").build();
            } catch (Exception unused) {
                this.h = null;
            }
        }
        FastKV fastKV = this.h;
        if (fastKV != null) {
            try {
                fastKV.clear();
            } catch (Exception unused2) {
            }
            if (obj != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", 0);
                    jSONObject.put("message", InitializationStatus.SUCCESS);
                    f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                } catch (Throwable th) {
                    C5436HISPj7KHQ7.OooOO0O("getAllCache error ", "JS-Video-Brigde", th);
                }
            }
        } else {
            try {
                com.mbridge.msdk.foundation.controller.c.m().d().getSharedPreferences("MBridgeH5CacheSP", 0).edit().clear().apply();
                if (obj != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", 0);
                    jSONObject2.put("message", InitializationStatus.SUCCESS);
                    f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                }
            } catch (Throwable th2) {
                C5436HISPj7KHQ7.OooOO0O("getAllCache error ", "JS-Video-Brigde", th2);
            }
        }
    }

    public void click(Object obj, String str) {
        int i;
        String str2;
        k kVar;
        o0.c("JS-Video-Brigde", "click");
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                i = jSONObject.optInt("type");
                str2 = jSONObject.optString("pt");
                IJSFactory iJSFactory = this.g;
                if (iJSFactory != null) {
                    iJSFactory.getJSCommon().click(i, str2);
                } else if (obj != null) {
                    a aVar = (a) obj;
                    if ((aVar.f5750b.getObject() instanceof k) && (kVar = (k) aVar.f5750b.getObject()) != null) {
                        kVar.click(i, str2);
                    }
                }
            }
        } catch (JSONException e) {
            str2 = "";
            e.printStackTrace();
            i = 1;
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "click error", th);
        }
    }

    public void closeAd(Object obj, String str) {
        a(obj, str);
        try {
            d.c().e(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("closeAd error ", "JS-Video-Brigde", th);
        }
    }

    public void closeVideoOperte(Object obj, String str) {
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("close");
                int optInt2 = jSONObject.optInt("view_visible");
                o0.c("JS-Video-Brigde", "closeVideoOperte,close:" + optInt + ",viewVisible:" + optInt2);
                this.g.getJSVideoModule().closeVideoOperate(optInt, optInt2);
                f.a().b(obj, a(0));
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "closeOperte error", th);
        }
    }

    public void closeWeb(Object obj, String str) {
        C5436HISPj7KHQ7.OooOOo("type", str, "JS-Video-Brigde");
        try {
            if (!TextUtils.isEmpty(str) && this.g != null && !TextUtils.isEmpty(str)) {
                int optInt = new JSONObject(str).optInt("status");
                this.g.getJSContainerModule().hideAlertWebview();
                this.g.getJSVideoModule().hideAlertView(optInt);
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "closeWeb", th);
        }
    }

    public void createNativeEC(Object obj, String str) {
        a(obj, str);
        try {
            d.c().f(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("createNativeEC error ", "JS-Video-Brigde", th);
        }
    }

    public void createPlayerView(Object obj, String str) {
        a(obj, str);
        try {
            d.c().g(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("createPlayerView error ", "JS-Video-Brigde", th);
        }
    }

    public void createSubPlayTemplateView(Object obj, String str) {
        a(obj, str);
        try {
            d.c().h(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("createSubPlayTemplateView error ", "JS-Video-Brigde", th);
        }
    }

    public void createView(Object obj, String str) {
        a(obj, str);
        try {
            d.c().i(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("createView error ", "JS-Video-Brigde", th);
        }
    }

    public void createWebview(Object obj, String str) {
        a(obj, str);
        try {
            d.c().j(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("createWebview error ", "JS-Video-Brigde", th);
        }
    }

    public void destroyComponent(Object obj, String str) {
        a(obj, str);
        try {
            d.c().k(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("destroyComponent error ", "JS-Video-Brigde", th);
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v0, resolved type: java.util.Map<java.lang.String, java.lang.Object>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: java.util.Map<java.lang.String, java.lang.Object>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: java.util.Map<java.lang.String, java.lang.Object>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: java.util.Map<java.lang.String, java.lang.Object>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v9, resolved type: org.json.JSONObject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: java.util.Map<java.lang.String, java.lang.Object>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v19, resolved type: org.json.JSONObject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v11, resolved type: java.util.Map<java.lang.String, java.lang.Object>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r9v25, resolved type: org.json.JSONObject} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v12, resolved type: java.util.Map<java.lang.String, java.lang.Object>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v17, resolved type: java.util.Map<java.lang.String, java.lang.Object>} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v18, resolved type: java.util.Map<java.lang.String, java.lang.Object>} */
    /* JADX WARNING: type inference failed for: r9v7 */
    /* JADX WARNING: Failed to insert additional move for type inference */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00ec A[SYNTHETIC, Splitter:B:43:0x00ec] */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00f2 A[Catch:{ all -> 0x00f0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:49:0x00f9 A[Catch:{ all -> 0x00f0 }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void getAllCache(java.lang.Object r8, java.lang.String r9) {
        /*
            r7 = this;
            com.mbridge.msdk.foundation.controller.d r9 = com.mbridge.msdk.foundation.controller.d.a()
            boolean r9 = r9.e()
            java.lang.String r0 = "MBridgeH5CacheSP"
            r1 = 0
            if (r9 == 0) goto L_0x0025
            com.mbridge.msdk.foundation.tools.FastKV r9 = r7.h
            if (r9 != 0) goto L_0x0025
            com.mbridge.msdk.foundation.tools.FastKV$Builder r9 = new com.mbridge.msdk.foundation.tools.FastKV$Builder     // Catch:{ Exception -> 0x0023 }
            com.mbridge.msdk.foundation.same.directory.c r2 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG     // Catch:{ Exception -> 0x0023 }
            java.lang.String r2 = com.mbridge.msdk.foundation.same.directory.e.b(r2)     // Catch:{ Exception -> 0x0023 }
            r9.<init>(r2, r0)     // Catch:{ Exception -> 0x0023 }
            com.mbridge.msdk.foundation.tools.FastKV r9 = r9.build()     // Catch:{ Exception -> 0x0023 }
            r7.h = r9     // Catch:{ Exception -> 0x0023 }
            goto L_0x0025
        L_0x0023:
            r7.h = r1
        L_0x0025:
            com.mbridge.msdk.foundation.tools.FastKV r9 = r7.h
            r2 = 0
            java.lang.String r3 = "getAllCache Error, reason is : "
            java.lang.String r4 = "JS-Video-Brigde"
            java.lang.String r5 = "getAllCache error "
            if (r9 == 0) goto L_0x007f
            org.json.JSONObject r9 = new org.json.JSONObject     // Catch:{ all -> 0x0064 }
            r9.<init>()     // Catch:{ all -> 0x0064 }
            com.mbridge.msdk.foundation.tools.FastKV r0 = r7.h     // Catch:{ Exception -> 0x003e }
            java.util.Map r1 = r0.getAll()     // Catch:{ Exception -> 0x003e }
            goto L_0x003e
        L_0x003c:
            r0 = move-exception
            goto L_0x0062
        L_0x003e:
            if (r1 == 0) goto L_0x00b9
            java.util.Set r0 = r1.entrySet()     // Catch:{ all -> 0x003c }
            java.util.Iterator r0 = r0.iterator()     // Catch:{ all -> 0x003c }
        L_0x0048:
            boolean r1 = r0.hasNext()     // Catch:{ all -> 0x003c }
            if (r1 == 0) goto L_0x00b9
            java.lang.Object r1 = r0.next()     // Catch:{ all -> 0x003c }
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch:{ all -> 0x003c }
            java.lang.Object r6 = r1.getKey()     // Catch:{ all -> 0x003c }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x003c }
            java.lang.Object r1 = r1.getValue()     // Catch:{ all -> 0x003c }
            r9.put(r6, r1)     // Catch:{ all -> 0x003c }
            goto L_0x0048
        L_0x0062:
            r1 = r9
            goto L_0x0066
        L_0x0064:
            r9 = move-exception
            r0 = r9
        L_0x0066:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r5)
            r9.append(r0)
            java.lang.String r9 = r9.toString()
            com.mbridge.msdk.foundation.tools.o0.b(r4, r9)
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>(r3)
            java.lang.String r9 = oOOO0O0O.o000ooo0.OooOOO0.OooO0o0(r0, r9)
            goto L_0x00d9
        L_0x007f:
            com.mbridge.msdk.foundation.controller.c r9 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x00c0 }
            android.content.Context r9 = r9.d()     // Catch:{ all -> 0x00c0 }
            android.content.SharedPreferences r9 = r9.getSharedPreferences(r0, r2)     // Catch:{ all -> 0x00c0 }
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ all -> 0x00c0 }
            r0.<init>()     // Catch:{ all -> 0x00c0 }
            java.util.Map r9 = r9.getAll()     // Catch:{ all -> 0x00b6 }
            java.util.Set r9 = r9.entrySet()     // Catch:{ all -> 0x00b6 }
            java.util.Iterator r9 = r9.iterator()     // Catch:{ all -> 0x00b6 }
        L_0x009c:
            boolean r1 = r9.hasNext()     // Catch:{ all -> 0x00b6 }
            if (r1 == 0) goto L_0x00b8
            java.lang.Object r1 = r9.next()     // Catch:{ all -> 0x00b6 }
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch:{ all -> 0x00b6 }
            java.lang.Object r6 = r1.getKey()     // Catch:{ all -> 0x00b6 }
            java.lang.String r6 = (java.lang.String) r6     // Catch:{ all -> 0x00b6 }
            java.lang.Object r1 = r1.getValue()     // Catch:{ all -> 0x00b6 }
            r0.put(r6, r1)     // Catch:{ all -> 0x00b6 }
            goto L_0x009c
        L_0x00b6:
            r9 = move-exception
            goto L_0x00be
        L_0x00b8:
            r9 = r0
        L_0x00b9:
            java.lang.String r0 = "getAllCache Success"
            r1 = r9
            r9 = r0
            goto L_0x00d9
        L_0x00be:
            r1 = r0
            goto L_0x00c1
        L_0x00c0:
            r9 = move-exception
        L_0x00c1:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            com.mbridge.msdk.foundation.tools.o0.b(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            java.lang.String r9 = oOOO0O0O.o000ooo0.OooOOO0.OooO0o0(r9, r0)
        L_0x00d9:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ all -> 0x00f0 }
            r0.<init>()     // Catch:{ all -> 0x00f0 }
            java.lang.String r3 = "code"
            r0.put(r3, r2)     // Catch:{ all -> 0x00f0 }
            java.lang.String r2 = "message"
            r0.put(r2, r9)     // Catch:{ all -> 0x00f0 }
            java.lang.String r9 = "data"
            if (r1 == 0) goto L_0x00f2
            r0.put(r9, r1)     // Catch:{ all -> 0x00f0 }
            goto L_0x00f7
        L_0x00f0:
            r8 = move-exception
            goto L_0x010e
        L_0x00f2:
            java.lang.String r1 = "{}"
            r0.put(r9, r1)     // Catch:{ all -> 0x00f0 }
        L_0x00f7:
            if (r8 == 0) goto L_0x0111
            com.mbridge.msdk.mbsignalcommon.windvane.f r9 = com.mbridge.msdk.mbsignalcommon.windvane.f.a()     // Catch:{ all -> 0x00f0 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00f0 }
            byte[] r0 = r0.getBytes()     // Catch:{ all -> 0x00f0 }
            r1 = 2
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r1)     // Catch:{ all -> 0x00f0 }
            r9.b(r8, r0)     // Catch:{ all -> 0x00f0 }
            goto L_0x0111
        L_0x010e:
            oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7.OooOO0O(r5, r4, r8)
        L_0x0111:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.communication.BaseVideoCommunication.getAllCache(java.lang.Object, java.lang.String):void");
    }

    public void getAppSetting(Object obj, String str) {
        JSONObject jSONObject;
        try {
            String optString = new JSONObject(str).optString("appid", "");
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(optString)) {
                String e = h.b().e(optString);
                if (TextUtils.isEmpty(e)) {
                    jSONObject = new JSONObject(h.b().a().L0());
                } else {
                    jSONObject = new JSONObject(e);
                    jSONObject.put("isDefault", 0);
                }
                if (obj != null) {
                    jSONObject2.put("code", 0);
                    jSONObject2.put("message", InitializationStatus.SUCCESS);
                    jSONObject2.put("data", jSONObject);
                } else {
                    jSONObject2.put("code", 1);
                    jSONObject2.put("message", "Get App Setting error, plz try again later.");
                }
            } else {
                jSONObject2.put("code", 1);
                jSONObject2.put("message", "Get App Setting error, because must give a appId.");
            }
            f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "getAppSetting error : " + th.getMessage());
        }
    }

    public void getComponentOptions(Object obj, String str) {
        a(obj, str);
        try {
            d.c().l(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("getComponentOptions error ", "JS-Video-Brigde", th);
        }
    }

    public void getCurrentProgress(Object obj, String str) {
        try {
            IJSFactory iJSFactory = this.g;
            if (iJSFactory != null) {
                String currentProgress = iJSFactory.getJSVideoModule().getCurrentProgress();
                o0.c("JS-Video-Brigde", "getCurrentProgress:" + currentProgress);
                if (!TextUtils.isEmpty(currentProgress)) {
                    currentProgress = Base64.encodeToString(currentProgress.getBytes(), 2);
                }
                f.a().b(obj, currentProgress);
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "getCurrentProgress error", th);
        }
    }

    public void getCutout(Object obj, String str) {
        try {
            String e = this.g.getJSCommon().e();
            o0.b("JS-Video-Brigde", e);
            if (obj == null || TextUtils.isEmpty(e)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                jSONObject.put("message", "No notch data, plz try again later.");
                f.a().a(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                return;
            }
            f.a().b(obj, Base64.encodeToString(e.getBytes(), 2));
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "getCutout error : " + th.getMessage());
        }
    }

    public void getEncryptPrice(Object obj, String str) {
        String str2;
        String str3 = "not replaced";
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            int i = 1;
            if (TextUtils.isEmpty(str)) {
                str2 = "params is null";
            } else {
                JSONObject jSONObject3 = new JSONObject(str);
                String optString = jSONObject3.optString("unitid", "");
                String optString2 = jSONObject3.optString(C6067x0.KEY_REQUEST_ID, "");
                if (TextUtils.isEmpty(optString) || TextUtils.isEmpty(optString2)) {
                    str2 = "params parsing exception";
                } else {
                    com.mbridge.msdk.foundation.entity.d b2 = b.b(optString, optString2);
                    if (b2 != null && b2.c() == 1) {
                        str3 = "success";
                        jSONObject2.put("encrypt_p", b2.b());
                        jSONObject2.put(com.mbridge.msdk.foundation.entity.b.KEY_IRLFA, 1);
                        i = 0;
                    }
                    jSONObject.put("code", i);
                    jSONObject.put("message", str3);
                    jSONObject.put("data", jSONObject2);
                    f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                }
            }
            str3 = str2;
            jSONObject.put("code", i);
            jSONObject.put("message", str3);
            jSONObject.put("data", jSONObject2);
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "getEncryptPrice error : " + th.getMessage());
        }
    }

    public void getFileInfo(Object obj, String str) {
        a(obj, str);
        try {
            d.c().m(obj, new JSONObject(str));
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "getFileInfo error", th);
        }
    }

    public void getMuteStatus(Object obj, String str) {
        o0.c("JS-Video-Brigde", "getMuteStatus");
        IJSFactory iJSFactory = this.g;
        if (iJSFactory != null) {
            String g2 = iJSFactory.getJSCommon().g();
            if (!TextUtils.isEmpty(g2)) {
                g2 = Base64.encodeToString(g2.getBytes(), 2);
            }
            f.a().b(obj, g2);
        }
    }

    public void getRewardSetting(Object obj, String str) {
        try {
            JSONObject k = com.mbridge.msdk.videocommon.setting.b.b().c().k();
            JSONObject jSONObject = new JSONObject();
            if (obj == null || k == null) {
                jSONObject.put("code", 1);
                jSONObject.put("message", "Get Reward Setting error, plz try again later.");
            } else {
                jSONObject.put("code", 0);
                jSONObject.put("message", InitializationStatus.SUCCESS);
                jSONObject.put("data", k);
            }
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "getRewardSetting error : " + th.getMessage());
        }
    }

    public void getRewardUnitSetting(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("appid", "");
            String optString2 = jSONObject.optString("unitid", "");
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(optString)) {
                if (!TextUtils.isEmpty(optString2)) {
                    JSONObject H = com.mbridge.msdk.videocommon.setting.b.b().c(optString, optString2).H();
                    if (obj == null || H == null) {
                        jSONObject2.put("code", 1);
                        jSONObject2.put("message", "Get Reward Unit Setting error, plz try again later.");
                    } else {
                        jSONObject2.put("code", 0);
                        jSONObject2.put("message", InitializationStatus.SUCCESS);
                        jSONObject2.put("data", H);
                    }
                    f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
                }
            }
            jSONObject2.put("code", 1);
            jSONObject2.put("message", "Get reward unit Setting error, because must give appId and unitId.");
            f.a().b(obj, Base64.encodeToString(jSONObject2.toString().getBytes(), 2));
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "getRewardUnitSetting error : " + th.getMessage());
        }
    }

    public void getSDKInfo(Object obj, String str) {
        o0.c("JS-Video-Brigde", "getSDKInfo");
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONArray jSONArray = new JSONObject(str).getJSONArray("type");
                JSONObject jSONObject = new JSONObject();
                int i = 0;
                if (this.g != null) {
                    while (i < jSONArray.length()) {
                        int i2 = jSONArray.getInt(i);
                        jSONObject.put(b(i2), this.g.getJSCommon().f(i2));
                        i++;
                    }
                } else if (obj != null) {
                    while (i < jSONArray.length()) {
                        int i3 = jSONArray.getInt(i);
                        a aVar = (a) obj;
                        if (aVar.f5750b.getObject() instanceof k) {
                            jSONObject.put(b(i3), ((k) aVar.f5750b.getObject()).f(i3));
                        }
                        i++;
                    }
                }
                f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
                return;
            }
            f.a().a(obj, "params is null");
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "getSDKInfo error", th);
            f.a().a(obj, "exception");
        }
    }

    public void getUnitSetting(Object obj, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", 1);
            jSONObject.put("message", "Get Unit Setting error, RV/IV can not support this method.");
            f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "getUnitSetting error : " + th.getMessage());
        }
    }

    public void handleNativeObject(Object obj, String str) {
        a(obj, str);
        try {
            com.mbridge.msdk.video.bt.component.c.a().a(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("handleNativeObject error ", "JS-Video-Brigde", th);
        }
    }

    public void handlerH5Exception(Object obj, String str) {
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                o0.c("JS-Video-Brigde", "handlerH5Exception,params:" + str);
                this.g.getJSCommon().handlerH5Exception(jSONObject.optInt("code", -999), jSONObject.optString("message", "h5 error"));
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "handlerH5Exception", th);
        }
    }

    public void hideView(Object obj, String str) {
        a(obj, str);
        try {
            d.c().n(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("hideView error ", "JS-Video-Brigde", th);
        }
    }

    public void increaseOfferFrequence(Object obj, String str) {
        a(obj, str);
        try {
            d.c().o(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("increaseOfferFrequence error ", "JS-Video-Brigde", th);
        }
    }

    public void init(Object obj, String str) {
        Object obj2 = obj;
        String str2 = str;
        o0.c("JS-Video-Brigde", d9.a.f);
        try {
            IJSFactory iJSFactory = this.g;
            int i = 1;
            if (iJSFactory != null) {
                String c = iJSFactory.getJSCommon().c();
                if (!TextUtils.isEmpty(c)) {
                    c = Base64.encodeToString(c.getBytes(), 2);
                }
                f.a().b(obj2, c);
                this.g.getJSCommon().b(true);
                if (!TextUtils.isEmpty(str)) {
                    JSONObject jSONObject = new JSONObject(str2);
                    int optInt = jSONObject.optInt("showTransparent");
                    int optInt2 = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
                    int optInt3 = jSONObject.optInt("closeType");
                    int optInt4 = jSONObject.optInt("orientationType");
                    int optInt5 = jSONObject.optInt("webfront");
                    int optInt6 = jSONObject.optInt("showAlertRole");
                    this.g.getJSCommon().a(optInt == 1);
                    this.g.getJSCommon().e(optInt2);
                    this.g.getJSCommon().b(optInt3);
                    this.g.getJSCommon().c(optInt4);
                    this.g.getJSCommon().setWebViewFront(optInt5);
                    com.mbridge.msdk.video.signal.d jSCommon = this.g.getJSCommon();
                    if (optInt6 != 0) {
                        i = optInt6;
                    }
                    jSCommon.d(i);
                }
            } else if (obj2 != null) {
                a aVar = (a) obj2;
                if (aVar.f5750b.getObject() instanceof k) {
                    k kVar = (k) aVar.f5750b.getObject();
                    String c2 = kVar.c();
                    if (!TextUtils.isEmpty(str)) {
                        JSONObject jSONObject2 = new JSONObject(str2);
                        int optInt7 = jSONObject2.optInt("showTransparent");
                        int optInt8 = jSONObject2.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
                        int optInt9 = jSONObject2.optInt("closeType");
                        int optInt10 = jSONObject2.optInt("orientationType");
                        int optInt11 = jSONObject2.optInt("webfront");
                        int optInt12 = jSONObject2.optInt("showAlertRole");
                        kVar.a(optInt7 == 1);
                        kVar.e(optInt8);
                        kVar.b(optInt9);
                        kVar.c(optInt10);
                        kVar.setWebViewFront(optInt11);
                        if (optInt12 != 0) {
                            i = optInt12;
                        }
                        kVar.d(i);
                        o0.c("JS-Video-Brigde", "init jsCommon.setIsShowingTransparent = " + optInt7);
                    }
                    f.a().b(obj2, Base64.encodeToString(c2.getBytes(), 2));
                }
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "init error", th);
        }
    }

    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        super.initialize(obj, windVaneWebView);
        if (obj instanceof IJSFactory) {
            this.g = (IJSFactory) obj;
        }
    }

    public void insertViewAbove(Object obj, String str) {
        a(obj, str);
        try {
            d.c().a(obj, new JSONObject(str), true);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("insertViewAbove error ", "JS-Video-Brigde", th);
        }
    }

    public void insertViewBelow(Object obj, String str) {
        a(obj, str);
        try {
            d.c().b(obj, new JSONObject(str), true);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("insertViewBelow error ", "JS-Video-Brigde", th);
        }
    }

    public void isSystemResume(Object obj, String str) {
        try {
            if (this.g != null) {
                o0.c("JS-Video-Brigde", "isSystemResume,params:" + str);
                f.a().b(obj, a(this.g.getActivityProxy().a()));
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "isSystemResume", th);
        }
    }

    public void ivRewardAdsWithoutVideo(Object obj, String str) {
        C5436HISPj7KHQ7.OooOOo("ivRewardAdsWithoutVideo ： params", str, "JS-Video-Brigde");
        try {
            if (!TextUtils.isEmpty(str) && this.g != null && !TextUtils.isEmpty(str)) {
                this.g.getJSContainerModule().ivRewardAdsWithoutVideo(str);
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "ivRewardAdsWithoutVideo", th);
        }
    }

    public void loadads(Object obj, String str) {
        int i;
        int i2;
        String str2;
        String str3;
        o0.c("JS-Video-Brigde", "loadads");
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString(MBridgeConstans.PLACEMENT_ID);
                String optString2 = jSONObject.optString("unitId");
                int optInt = jSONObject.optInt("type", 1);
                if (optInt > 2) {
                    optInt = 1;
                }
                i = jSONObject.optInt("adtype", 1);
                str2 = optString2;
                i2 = optInt;
                str3 = optString;
            } else {
                str3 = "";
                str2 = str3;
                i2 = 1;
                i = 1;
            }
            if (TextUtils.isEmpty(str2)) {
                f.a().b(obj, a(1));
                return;
            }
            if (obj != null) {
                WindVaneWebView windVaneWebView = ((a) obj).f5750b;
                if ((windVaneWebView instanceof WindVaneWebView) && windVaneWebView.getWebViewListener() != null) {
                    ((com.mbridge.msdk.mbsignalcommon.listener.a) windVaneWebView.getWebViewListener()).a(windVaneWebView, str3, str2, i2, i);
                }
            }
            f.a().b(obj, a(0));
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "loadads error", th);
            f.a().b(obj, a(1));
        }
    }

    public void loadingResourceStatus(Object obj, String str) {
        a(obj, str);
        if (obj != null) {
            try {
                int optInt = new JSONObject(str).optInt("isReady", 1);
                WindVaneWebView windVaneWebView = ((a) obj).f5750b;
                if (windVaneWebView != null && windVaneWebView.getWebViewListener() != null) {
                    windVaneWebView.getWebViewListener().b((WebView) windVaneWebView, optInt);
                }
            } catch (Throwable th) {
                C5436HISPj7KHQ7.OooOO0O("loadingResourceStatus error ", "JS-Video-Brigde", th);
            }
        }
    }

    public void notifyCloseBtn(Object obj, String str) {
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                int optInt = new JSONObject(str).optInt("state");
                o0.c("JS-Video-Brigde", "notifyCloseBtn,result:" + optInt);
                this.g.getJSVideoModule().notifyCloseBtn(optInt);
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "notifyCloseBtn", th);
        }
    }

    public void onlyAppendSubView(Object obj, String str) {
        a(obj, str);
        try {
            d.c().p(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("appendSubView error ", "JS-Video-Brigde", th);
        }
    }

    public void onlyAppendViewTo(Object obj, String str) {
        a(obj, str);
        try {
            d.c().q(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("appendViewTo error ", "JS-Video-Brigde", th);
        }
    }

    public void onlyInsertViewAbove(Object obj, String str) {
        a(obj, str);
        try {
            d.c().r(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("insertViewAbove error ", "JS-Video-Brigde", th);
        }
    }

    public void onlyInsertViewBelow(Object obj, String str) {
        a(obj, str);
        try {
            d.c().b(obj, new JSONObject(str), false);
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("insertViewBelow error ", "JS-Video-Brigde", th);
        }
    }

    public void openURL(Object obj, String str) {
        o0.b("JS-Video-Brigde", "openURL:" + str);
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString("url");
                int optInt = jSONObject.optInt("type");
                if (optInt == 1) {
                    com.mbridge.msdk.click.c.c(this.a, optString);
                } else if (optInt == 2) {
                    com.mbridge.msdk.click.c.e(this.a, optString);
                }
            } catch (JSONException e) {
                o0.b("JS-Video-Brigde", e.getMessage());
            } catch (Throwable th) {
                o0.b("JS-Video-Brigde", th.getMessage());
            }
        }
    }

    public void playVideoFinishOperate(Object obj, String str) {
        try {
            if (!TextUtils.isEmpty(str) && this.g != null && !TextUtils.isEmpty(str)) {
                int optInt = new JSONObject(str).optInt("type");
                o0.c("JS-Video-Brigde", "playVideoFinishOperate,type: " + optInt);
                this.g.getJSCommon().a(optInt);
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "playVideoFinishOperate error", th);
        }
    }

    public void playerGetMuteState(Object obj, String str) {
        a(obj, str);
        try {
            d.c().s(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("playerGetMuteState error ", "JS-Video-Brigde", th);
        }
    }

    public void playerMute(Object obj, String str) {
        a(obj, str);
        try {
            d.c().t(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("playerMute error ", "JS-Video-Brigde", th);
        }
    }

    public void playerPause(Object obj, String str) {
        a(obj, str);
        try {
            d.c().u(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("playerPause error ", "JS-Video-Brigde", th);
        }
    }

    public void playerPlay(Object obj, String str) {
        a(obj, str);
        try {
            d.c().v(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("playerPlay error ", "JS-Video-Brigde", th);
        }
    }

    public void playerResume(Object obj, String str) {
        a(obj, str);
        try {
            d.c().w(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("playerResume error ", "JS-Video-Brigde", th);
        }
    }

    public void playerSetRenderType(Object obj, String str) {
        a(obj, str);
        try {
            d.c().x(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("playerSetRenderType error ", "JS-Video-Brigde", th);
        }
    }

    public void playerSetSource(Object obj, String str) {
        a(obj, str);
        try {
            d.c().y(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("playerSetSource error ", "JS-Video-Brigde", th);
        }
    }

    public void playerStop(Object obj, String str) {
        a(obj, str);
        try {
            d.c().z(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("playerStop error ", "JS-Video-Brigde", th);
        }
    }

    public void playerUnmute(Object obj, String str) {
        a(obj, str);
        try {
            d.c().A(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("playerUnmute error ", "JS-Video-Brigde", th);
        }
    }

    public void playerUpdateFrame(Object obj, String str) {
        a(obj, str);
        try {
            d.c().B(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("playerUpdateFrame error ", "JS-Video-Brigde", th);
        }
    }

    public void preloadSubPlayTemplateView(Object obj, String str) {
        a(obj, str);
        try {
            if (this.g != null) {
                d.c().C(obj, new JSONObject(str));
                return;
            }
            WindVaneWebView windVaneWebView = ((a) obj).f5750b;
            if (!(windVaneWebView instanceof WindVaneWebView)) {
                return;
            }
            if (windVaneWebView.getWebViewListener() != null) {
                ((com.mbridge.msdk.mbsignalcommon.listener.a) windVaneWebView.getWebViewListener()).a(obj, str);
                o0.a("JS-Video-Brigde", "preloadSubPlayTemplateView: RVWebViewListener");
                return;
            }
            o0.a("JS-Video-Brigde", "preloadSubPlayTemplateView: failed");
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("preloadSubPlayTemplateView error ", "JS-Video-Brigde", th);
        }
    }

    public void progressBarOperate(Object obj, String str) {
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                this.g.getJSVideoModule().progressBarOperate(new JSONObject(str).optInt("view_visible"));
                f.a().b(obj, a(0));
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "progressOperate error", th);
        }
    }

    public void progressOperate(Object obj, String str) {
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt(NotificationCompat.CATEGORY_PROGRESS);
                int optInt2 = jSONObject.optInt("view_visible");
                o0.c("JS-Video-Brigde", "progressOperate,progress:" + optInt + ",viewVisible:" + optInt2);
                this.g.getJSVideoModule().progressOperate(optInt, optInt2);
                f.a().b(obj, a(0));
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "progressOperate error", th);
        }
    }

    public void reactDeveloper(Object obj, String str) {
        o0.a("JS-Video-Brigde", "reactDeveloper");
        try {
            if (this.g == null || TextUtils.isEmpty(str)) {
                f.a().a(obj, a(1));
            } else {
                this.g.getJSBTModule().reactDeveloper(obj, str);
            }
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("reactDeveloper error ", "JS-Video-Brigde", th);
        }
    }

    public void readyStatus(Object obj, String str) {
        if (obj != null) {
            try {
                a aVar = (a) obj;
                int optInt = new JSONObject(str).optInt("isReady", 1);
                if (aVar.f5750b.getObject() instanceof k) {
                    ((k) aVar.f5750b.getObject()).h(optInt);
                }
                WindVaneWebView windVaneWebView = aVar.f5750b;
                if (windVaneWebView != null && windVaneWebView.getWebViewListener() != null) {
                    windVaneWebView.getWebViewListener().a((WebView) windVaneWebView, optInt);
                }
            } catch (Throwable th) {
                o0.b("JS-Video-Brigde", "readyStatus", th);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c9 A[ADDED_TO_REGION, Catch:{ all -> 0x00f3 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void removeCacheItem(java.lang.Object r8, java.lang.String r9) {
        /*
            r7 = this;
            com.mbridge.msdk.foundation.controller.d r0 = com.mbridge.msdk.foundation.controller.d.a()
            boolean r0 = r0.e()
            java.lang.String r1 = "MBridgeH5CacheSP"
            if (r0 == 0) goto L_0x0025
            com.mbridge.msdk.foundation.tools.FastKV r0 = r7.h
            if (r0 != 0) goto L_0x0025
            com.mbridge.msdk.foundation.tools.FastKV$Builder r0 = new com.mbridge.msdk.foundation.tools.FastKV$Builder     // Catch:{ Exception -> 0x0022 }
            com.mbridge.msdk.foundation.same.directory.c r2 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG     // Catch:{ Exception -> 0x0022 }
            java.lang.String r2 = com.mbridge.msdk.foundation.same.directory.e.b(r2)     // Catch:{ Exception -> 0x0022 }
            r0.<init>(r2, r1)     // Catch:{ Exception -> 0x0022 }
            com.mbridge.msdk.foundation.tools.FastKV r0 = r0.build()     // Catch:{ Exception -> 0x0022 }
            r7.h = r0     // Catch:{ Exception -> 0x0022 }
            goto L_0x0025
        L_0x0022:
            r0 = 0
            r7.h = r0
        L_0x0025:
            com.mbridge.msdk.foundation.tools.FastKV r0 = r7.h
            java.lang.String r2 = "Delete Error, reason is : "
            java.lang.String r3 = "key"
            java.lang.String r4 = "JS-Video-Brigde"
            java.lang.String r5 = "removeCacheItem error "
            r6 = 0
            if (r0 == 0) goto L_0x0067
            boolean r0 = android.text.TextUtils.isEmpty(r9)     // Catch:{ all -> 0x004d }
            if (r0 != 0) goto L_0x009a
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ all -> 0x004d }
            r0.<init>(r9)     // Catch:{ all -> 0x004d }
            java.lang.String r9 = r0.getString(r3)     // Catch:{ all -> 0x004d }
            boolean r0 = android.text.TextUtils.isEmpty(r9)     // Catch:{ all -> 0x004d }
            if (r0 != 0) goto L_0x0096
            com.mbridge.msdk.foundation.tools.FastKV r0 = r7.h     // Catch:{ Exception -> 0x0096 }
            r0.remove(r9)     // Catch:{ Exception -> 0x0096 }
            goto L_0x0096
        L_0x004d:
            r9 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            com.mbridge.msdk.foundation.tools.o0.b(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r9 = oOOO0O0O.o000ooo0.OooOOO0.OooO0o0(r9, r0)
            goto L_0x00b5
        L_0x0067:
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x0094 }
            android.content.Context r0 = r0.d()     // Catch:{ all -> 0x0094 }
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r6)     // Catch:{ all -> 0x0094 }
            boolean r1 = android.text.TextUtils.isEmpty(r9)     // Catch:{ all -> 0x0094 }
            if (r1 != 0) goto L_0x009a
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ all -> 0x0094 }
            r1.<init>(r9)     // Catch:{ all -> 0x0094 }
            java.lang.String r9 = r1.getString(r3)     // Catch:{ all -> 0x0094 }
            boolean r1 = android.text.TextUtils.isEmpty(r9)     // Catch:{ all -> 0x0094 }
            if (r1 != 0) goto L_0x0096
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ all -> 0x0094 }
            android.content.SharedPreferences$Editor r9 = r0.remove(r9)     // Catch:{ all -> 0x0094 }
            r9.apply()     // Catch:{ all -> 0x0094 }
            goto L_0x0096
        L_0x0094:
            r9 = move-exception
            goto L_0x009d
        L_0x0096:
            r6 = 1
            java.lang.String r9 = "Delete Success"
            goto L_0x00b5
        L_0x009a:
            java.lang.String r9 = ""
            goto L_0x00b5
        L_0x009d:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            r0.append(r9)
            java.lang.String r0 = r0.toString()
            com.mbridge.msdk.foundation.tools.o0.b(r4, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r9 = oOOO0O0O.o000ooo0.OooOOO0.OooO0o0(r9, r0)
        L_0x00b5:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ all -> 0x00f3 }
            r0.<init>()     // Catch:{ all -> 0x00f3 }
            java.lang.String r1 = "code"
            r2 = r6 ^ 1
            r0.put(r1, r2)     // Catch:{ all -> 0x00f3 }
            java.lang.String r1 = "message"
            r0.put(r1, r9)     // Catch:{ all -> 0x00f3 }
            r9 = 2
            if (r8 == 0) goto L_0x00df
            if (r6 == 0) goto L_0x00df
            com.mbridge.msdk.mbsignalcommon.windvane.f r1 = com.mbridge.msdk.mbsignalcommon.windvane.f.a()     // Catch:{ all -> 0x00f3 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00f3 }
            byte[] r0 = r0.getBytes()     // Catch:{ all -> 0x00f3 }
            java.lang.String r9 = android.util.Base64.encodeToString(r0, r9)     // Catch:{ all -> 0x00f3 }
            r1.b(r8, r9)     // Catch:{ all -> 0x00f3 }
            goto L_0x00f6
        L_0x00df:
            com.mbridge.msdk.mbsignalcommon.windvane.f r1 = com.mbridge.msdk.mbsignalcommon.windvane.f.a()     // Catch:{ all -> 0x00f3 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x00f3 }
            byte[] r0 = r0.getBytes()     // Catch:{ all -> 0x00f3 }
            java.lang.String r9 = android.util.Base64.encodeToString(r0, r9)     // Catch:{ all -> 0x00f3 }
            r1.a(r8, r9)     // Catch:{ all -> 0x00f3 }
            goto L_0x00f6
        L_0x00f3:
            com.mbridge.msdk.foundation.tools.o0.b(r4, r5)
        L_0x00f6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.communication.BaseVideoCommunication.removeCacheItem(java.lang.Object, java.lang.String):void");
    }

    public void removeFromSuperView(Object obj, String str) {
        a(obj, str);
        try {
            d.c().D(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("removeFromSuperView error ", "JS-Video-Brigde", th);
        }
    }

    public void reportData(Object obj, String str) {
    }

    public void reportUrls(Object obj, String str) {
        o0.a("JS-Video-Brigde", "reportUrls");
        try {
            if (!TextUtils.isEmpty(str)) {
                IJSFactory iJSFactory = this.g;
                if (iJSFactory == null || iJSFactory.getJSBTModule() == null) {
                    d.c().c(obj, str);
                } else if (this.g.getJSBTModule() instanceof j) {
                    this.g.getJSBTModule().reportUrls(obj, str);
                } else {
                    d.c().c(obj, str);
                }
            } else {
                f.a().a(obj, a(1));
            }
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("reportUrls error ", "JS-Video-Brigde", th);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:37:0x00df A[ADDED_TO_REGION, Catch:{ all -> 0x0109 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setCacheItem(java.lang.Object r9, java.lang.String r10) {
        /*
            r8 = this;
            com.mbridge.msdk.foundation.controller.d r0 = com.mbridge.msdk.foundation.controller.d.a()
            boolean r0 = r0.e()
            java.lang.String r1 = "MBridgeH5CacheSP"
            if (r0 == 0) goto L_0x0025
            com.mbridge.msdk.foundation.tools.FastKV r0 = r8.h
            if (r0 != 0) goto L_0x0025
            com.mbridge.msdk.foundation.tools.FastKV$Builder r0 = new com.mbridge.msdk.foundation.tools.FastKV$Builder     // Catch:{ Exception -> 0x0022 }
            com.mbridge.msdk.foundation.same.directory.c r2 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG     // Catch:{ Exception -> 0x0022 }
            java.lang.String r2 = com.mbridge.msdk.foundation.same.directory.e.b(r2)     // Catch:{ Exception -> 0x0022 }
            r0.<init>(r2, r1)     // Catch:{ Exception -> 0x0022 }
            com.mbridge.msdk.foundation.tools.FastKV r0 = r0.build()     // Catch:{ Exception -> 0x0022 }
            r8.h = r0     // Catch:{ Exception -> 0x0022 }
            goto L_0x0025
        L_0x0022:
            r0 = 0
            r8.h = r0
        L_0x0025:
            com.mbridge.msdk.foundation.tools.FastKV r0 = r8.h
            java.lang.String r2 = "Save Error, reason is : "
            java.lang.String r3 = "value"
            java.lang.String r4 = "key"
            java.lang.String r5 = "JS-Video-Brigde"
            java.lang.String r6 = "setCacheItem error "
            r7 = 0
            if (r0 == 0) goto L_0x0073
            boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x0059 }
            if (r0 != 0) goto L_0x00b0
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ all -> 0x0059 }
            r0.<init>(r10)     // Catch:{ all -> 0x0059 }
            java.lang.String r10 = r0.getString(r4)     // Catch:{ all -> 0x0059 }
            java.lang.String r0 = r0.getString(r3)     // Catch:{ all -> 0x0059 }
            boolean r1 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x0059 }
            if (r1 != 0) goto L_0x00ac
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x0059 }
            if (r1 != 0) goto L_0x00ac
            com.mbridge.msdk.foundation.tools.FastKV r1 = r8.h     // Catch:{ Exception -> 0x00ac }
            r1.putString(r10, r0)     // Catch:{ Exception -> 0x00ac }
            goto L_0x00ac
        L_0x0059:
            r10 = move-exception
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            com.mbridge.msdk.foundation.tools.o0.b(r5, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r10 = oOOO0O0O.o000ooo0.OooOOO0.OooO0o0(r10, r0)
            goto L_0x00cb
        L_0x0073:
            com.mbridge.msdk.foundation.controller.c r0 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ all -> 0x00aa }
            android.content.Context r0 = r0.d()     // Catch:{ all -> 0x00aa }
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r7)     // Catch:{ all -> 0x00aa }
            boolean r1 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x00aa }
            if (r1 != 0) goto L_0x00b0
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch:{ all -> 0x00aa }
            r1.<init>(r10)     // Catch:{ all -> 0x00aa }
            java.lang.String r10 = r1.getString(r4)     // Catch:{ all -> 0x00aa }
            java.lang.String r1 = r1.getString(r3)     // Catch:{ all -> 0x00aa }
            boolean r3 = android.text.TextUtils.isEmpty(r10)     // Catch:{ all -> 0x00aa }
            if (r3 != 0) goto L_0x00ac
            boolean r3 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x00aa }
            if (r3 != 0) goto L_0x00ac
            android.content.SharedPreferences$Editor r0 = r0.edit()     // Catch:{ all -> 0x00aa }
            android.content.SharedPreferences$Editor r10 = r0.putString(r10, r1)     // Catch:{ all -> 0x00aa }
            r10.apply()     // Catch:{ all -> 0x00aa }
            goto L_0x00ac
        L_0x00aa:
            r10 = move-exception
            goto L_0x00b3
        L_0x00ac:
            r7 = 1
            java.lang.String r10 = "Save Success"
            goto L_0x00cb
        L_0x00b0:
            java.lang.String r10 = ""
            goto L_0x00cb
        L_0x00b3:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            com.mbridge.msdk.foundation.tools.o0.b(r5, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r2)
            java.lang.String r10 = oOOO0O0O.o000ooo0.OooOOO0.OooO0o0(r10, r0)
        L_0x00cb:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ all -> 0x0109 }
            r0.<init>()     // Catch:{ all -> 0x0109 }
            java.lang.String r1 = "code"
            r2 = r7 ^ 1
            r0.put(r1, r2)     // Catch:{ all -> 0x0109 }
            java.lang.String r1 = "message"
            r0.put(r1, r10)     // Catch:{ all -> 0x0109 }
            r10 = 2
            if (r9 == 0) goto L_0x00f5
            if (r7 == 0) goto L_0x00f5
            com.mbridge.msdk.mbsignalcommon.windvane.f r1 = com.mbridge.msdk.mbsignalcommon.windvane.f.a()     // Catch:{ all -> 0x0109 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0109 }
            byte[] r0 = r0.getBytes()     // Catch:{ all -> 0x0109 }
            java.lang.String r10 = android.util.Base64.encodeToString(r0, r10)     // Catch:{ all -> 0x0109 }
            r1.b(r9, r10)     // Catch:{ all -> 0x0109 }
            goto L_0x010c
        L_0x00f5:
            com.mbridge.msdk.mbsignalcommon.windvane.f r1 = com.mbridge.msdk.mbsignalcommon.windvane.f.a()     // Catch:{ all -> 0x0109 }
            java.lang.String r0 = r0.toString()     // Catch:{ all -> 0x0109 }
            byte[] r0 = r0.getBytes()     // Catch:{ all -> 0x0109 }
            java.lang.String r10 = android.util.Base64.encodeToString(r0, r10)     // Catch:{ all -> 0x0109 }
            r1.a(r9, r10)     // Catch:{ all -> 0x0109 }
            goto L_0x010c
        L_0x0109:
            com.mbridge.msdk.foundation.tools.o0.b(r5, r6)
        L_0x010c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.communication.BaseVideoCommunication.setCacheItem(java.lang.Object, java.lang.String):void");
    }

    public void setScaleFitXY(Object obj, String str) {
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                int optInt = new JSONObject(str).optInt("fitxy");
                o0.c("JS-Video-Brigde", "setScaleFitXY,type:" + optInt);
                this.g.getJSVideoModule().setScaleFitXY(optInt);
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "showVideoClickView error", th);
        }
    }

    public void setSubPlayTemplateInfo(Object obj, String str) {
        C5436HISPj7KHQ7.OooOOo("setSubPlayTemplateInfo : ", str, "JS-Video-Brigde");
        a(obj, str);
        try {
            d.c().E(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("setSubPlayTemplateInfo error ", "JS-Video-Brigde", th);
        }
    }

    public void setViewAlpha(Object obj, String str) {
        a(obj, str);
        try {
            d.c().F(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("setViewAlpha error ", "JS-Video-Brigde", th);
        }
    }

    public void setViewBgColor(Object obj, String str) {
        a(obj, str);
        try {
            d.c().G(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("setViewBgColor error ", "JS-Video-Brigde", th);
        }
    }

    public void setViewRect(Object obj, String str) {
        a(obj, str);
        try {
            d.c().H(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("setViewRect error ", "JS-Video-Brigde", th);
        }
    }

    public void setViewScale(Object obj, String str) {
        a(obj, str);
        try {
            d.c().I(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("setViewScale error ", "JS-Video-Brigde", th);
        }
    }

    public void showAlertView(Object obj, String str) {
        o0.c("JS-Video-Brigde", "showAlertView");
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                this.g.getJSVideoModule().showIVRewardAlertView(str);
                f.a().a(obj, "showAlertView", "");
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "showAlertView", th);
        }
    }

    public void showVideoClickView(Object obj, String str) {
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                int optInt = new JSONObject(str).optInt("type");
                o0.c("JS-Video-Brigde", "showVideoClickView,type:" + optInt);
                this.g.getJSContainerModule().showVideoClickView(optInt);
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "showVideoClickView error", th);
        }
    }

    public void showVideoLocation(Object obj, String str) {
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt("margin_top", 0);
                int optInt2 = jSONObject.optInt("margin_left", 0);
                int optInt3 = jSONObject.optInt("view_width", 0);
                int optInt4 = jSONObject.optInt("view_height", 0);
                int optInt5 = jSONObject.optInt("radius", 0);
                int optInt6 = jSONObject.optInt("border_top", 0);
                int optInt7 = jSONObject.optInt("border_left", 0);
                int optInt8 = jSONObject.optInt("border_width", 0);
                int optInt9 = jSONObject.optInt("border_height", 0);
                o0.c("JS-Video-Brigde", "showVideoLocation,margin_top:" + optInt + ",marginLeft:" + optInt2 + ",viewWidth:" + optInt3 + ",viewHeight:" + optInt4 + ",radius:" + optInt5 + ",borderTop: " + optInt6 + ",borderLeft: " + optInt7 + ",borderWidth: " + optInt8 + ",borderHeight: " + optInt9);
                this.g.getJSVideoModule().showVideoLocation(optInt, optInt2, optInt3, optInt4, optInt5, optInt6, optInt7, optInt8, optInt9);
                this.g.getJSCommon().h();
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "showVideoLocation error", th);
        }
    }

    public void showView(Object obj, String str) {
        a(obj, str);
        try {
            d.c().J(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("showView error ", "JS-Video-Brigde", th);
        }
    }

    public void soundOperate(Object obj, String str) {
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                int optInt = jSONObject.optInt(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
                int optInt2 = jSONObject.optInt("view_visible");
                String optString = jSONObject.optString("pt", "");
                o0.c("JS-Video-Brigde", "soundOperate,mute:" + optInt + ",viewVisible:" + optInt2 + ",pt:" + optString);
                if (TextUtils.isEmpty(optString)) {
                    this.g.getJSVideoModule().soundOperate(optInt, optInt2);
                } else {
                    this.g.getJSVideoModule().soundOperate(optInt, optInt2, optString);
                }
                f.a().b(obj, a(0));
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "soundOperate error", th);
        }
    }

    public void statistics(Object obj, String str) {
        o0.c("JS-Video-Brigde", "statistics,params:" + str);
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                this.g.getJSCommon().a(jSONObject.optInt("type"), jSONObject.optString("data"));
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "statistics error", th);
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                int optInt = new JSONObject(str).optInt("state");
                o0.c("JS-Video-Brigde", "toggleCloseBtn,result:" + optInt);
                int i = 2;
                if (optInt != 1) {
                    i = optInt == 2 ? 1 : 0;
                }
                this.g.getJSVideoModule().closeVideoOperate(0, i);
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "toggleCloseBtn", th);
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        o0.c("JS-Video-Brigde", "triggerCloseBtn");
        try {
            if (this.g != null && !TextUtils.isEmpty(str) && new JSONObject(str).optString("state").equals("click")) {
                this.g.getJSVideoModule().closeVideoOperate(1, -1);
                f.a().b(obj, a(0));
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "triggerCloseBtn error", th);
        }
    }

    public void videoOperate(Object obj, String str) {
        try {
            if (this.g != null && !TextUtils.isEmpty(str)) {
                int optInt = new JSONObject(str).optInt("pause_or_resume");
                o0.c("JS-Video-Brigde", "videoOperate,pauseOrResume:" + optInt);
                this.g.getJSVideoModule().videoOperate(optInt);
                f.a().b(obj, a(0));
            }
        } catch (Throwable th) {
            o0.b("JS-Video-Brigde", "videoOperate error", th);
        }
    }

    public void webviewFireEvent(Object obj, String str) {
        a(obj, str);
        try {
            d.c().K(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("setSubPlayTemplateInfo error ", "JS-Video-Brigde", th);
        }
    }

    public void webviewGoBack(Object obj, String str) {
        a(obj, str);
        try {
            d.c().L(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("webviewGoBack error ", "JS-Video-Brigde", th);
        }
    }

    public void webviewGoForward(Object obj, String str) {
        a(obj, str);
        try {
            d.c().M(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("webviewGoForward error ", "JS-Video-Brigde", th);
        }
    }

    public void webviewLoad(Object obj, String str) {
        a(obj, str);
        try {
            d.c().N(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("webviewLoad error ", "JS-Video-Brigde", th);
        }
    }

    public void webviewReload(Object obj, String str) {
        a(obj, str);
        try {
            d.c().O(obj, new JSONObject(str));
        } catch (Throwable th) {
            C5436HISPj7KHQ7.OooOO0O("webviewReload error ", "JS-Video-Brigde", th);
        }
    }

    private void a(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 1);
                jSONObject.put("message", "params is null");
                f.a().b(obj, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            }
        } catch (Exception e) {
            o0.a("JS-Video-Brigde", e.getMessage());
        }
    }
}
