package com.mbridge.msdk.video.signal.communication;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import com.mbridge.msdk.mbsignalcommon.windvane.a;
import com.mbridge.msdk.mbsignalcommon.windvane.f;
import com.mbridge.msdk.video.signal.factory.IJSFactory;
import org.json.JSONException;
import org.json.JSONObject;

public class BaseRewardSignalH5 extends a {
    protected IJSFactory a;

    private String a(int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("code", i);
            String jSONObject2 = jSONObject.toString();
            if (!TextUtils.isEmpty(jSONObject2)) {
                return Base64.encodeToString(jSONObject2.getBytes(), 2);
            }
        } catch (Throwable unused) {
            o0.b("JS-Reward-Communication", "code to string is error");
        }
        return "";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0089, code lost:
        com.mbridge.msdk.mbsignalcommon.communication.d.a(r8, "exception: " + r9.getLocalizedMessage());
        com.mbridge.msdk.foundation.tools.o0.b("JS-Reward-Communication", "cai", r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x00a0, code lost:
        com.mbridge.msdk.mbsignalcommon.communication.d.a(r8, "exception: " + r9.getLocalizedMessage());
        com.mbridge.msdk.foundation.tools.o0.b("JS-Reward-Communication", "cai", r9);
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
            java.lang.String r3 = "JS-Reward-Communication"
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
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.video.signal.communication.BaseRewardSignalH5.cai(java.lang.Object, java.lang.String):void");
    }

    public void getEndScreenInfo(Object obj, String str) {
        String str2;
        try {
            IJSFactory iJSFactory = this.a;
            if (iJSFactory != null) {
                String b2 = iJSFactory.getIJSRewardVideoV1().b();
                if (!TextUtils.isEmpty(b2)) {
                    str2 = Base64.encodeToString(b2.getBytes(), 2);
                    o0.a("JS-Reward-Communication", "getEndScreenInfo success");
                } else {
                    str2 = "";
                    o0.a("JS-Reward-Communication", "getEndScreenInfo failed");
                }
                f.a().b(obj, str2);
            }
        } catch (Throwable th) {
            o0.b("JS-Reward-Communication", "getEndScreenInfo", th);
        }
    }

    public void handlerPlayableException(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                String optString = new JSONObject(str).optString("msg");
                o0.a("JS-Reward-Communication", "handlerPlayableException,msg:" + str);
                this.a.getIJSRewardVideoV1().handlerPlayableException(optString);
            }
        } catch (Throwable th) {
            o0.b("JS-Reward-Communication", "setOrientation", th);
        }
    }

    public void initialize(Context context, WindVaneWebView windVaneWebView) {
        if (context instanceof IJSFactory) {
            this.a = (IJSFactory) context;
        }
    }

    public void install(Object obj, String str) {
        try {
            if (this.a != null) {
                o0.a("JS-Reward-Communication", "install:" + str);
                if (this.a.getJSContainerModule().endCardShowing()) {
                    this.a.getJSCommon().click(3, str);
                } else {
                    this.a.getJSCommon().click(1, str);
                }
            }
        } catch (Throwable th) {
            o0.b("JS-Reward-Communication", "install", th);
        }
    }

    public void notifyCloseBtn(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                int optInt = new JSONObject(str).optInt("state");
                o0.a("JS-Reward-Communication", "notifyCloseBtn,state:" + str);
                this.a.getIJSRewardVideoV1().notifyCloseBtn(optInt);
            }
        } catch (Throwable th) {
            o0.b("JS-Reward-Communication", "notifyCloseBtn", th);
        }
    }

    public void openURL(Object obj, String str) {
        WindVaneWebView windVaneWebView;
        o0.b("JS-Reward-Communication", "openURL:" + str);
        Context d = c.m().d();
        if (!TextUtils.isEmpty(str)) {
            if (d == null) {
                try {
                    if ((obj instanceof a) && (windVaneWebView = ((a) obj).f5750b) != null) {
                        d = windVaneWebView.getContext();
                    }
                } catch (Exception e) {
                    o0.b("JS-Reward-Communication", e.getMessage());
                }
            }
            if (d != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String optString = jSONObject.optString("url");
                    int optInt = jSONObject.optInt("type");
                    if (optInt == 1) {
                        com.mbridge.msdk.click.c.c(d, optString);
                    } else if (optInt == 2) {
                        com.mbridge.msdk.click.c.e(d, optString);
                    }
                } catch (JSONException e2) {
                    o0.b("JS-Reward-Communication", e2.getMessage());
                } catch (Throwable th) {
                    o0.b("JS-Reward-Communication", th.getMessage());
                }
            }
        }
    }

    public void setOrientation(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                String optString = new JSONObject(str).optString("state");
                o0.a("JS-Reward-Communication", "setOrientation,state:" + str);
                this.a.getIJSRewardVideoV1().a(optString);
            }
        } catch (Throwable th) {
            o0.b("JS-Reward-Communication", "setOrientation", th);
        }
    }

    public void toggleCloseBtn(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                int optInt = new JSONObject(str).optInt("state");
                o0.a("JS-Reward-Communication", "toggleCloseBtn,state:" + str);
                this.a.getIJSRewardVideoV1().toggleCloseBtn(optInt);
            }
        } catch (Throwable th) {
            o0.b("JS-Reward-Communication", "toggleCloseBtn", th);
        }
    }

    public void triggerCloseBtn(Object obj, String str) {
        try {
            if (this.a != null && !TextUtils.isEmpty(str)) {
                f.a().b(obj, a(0));
                this.a.getIJSRewardVideoV1().triggerCloseBtn(new JSONObject(str).optString("state"));
                o0.a("JS-Reward-Communication", "triggerCloseBtn,state:" + str);
            }
        } catch (Throwable th) {
            o0.b("JS-Reward-Communication", "triggerCloseBtn", th);
            f.a().b(obj, a(-1));
        }
    }

    public void initialize(Object obj, WindVaneWebView windVaneWebView) {
        if (obj instanceof IJSFactory) {
            this.a = (IJSFactory) obj;
        }
    }
}
