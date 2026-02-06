package com.ironsource.sdk;

import android.app.Activity;
import android.content.Context;
import com.ironsource.fc;
import com.ironsource.ik;
import com.ironsource.lk;
import com.ironsource.nh;
import com.ironsource.pp;
import com.ironsource.sdk.controller.e;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.th;
import com.ironsource.uh;
import com.ironsource.zj;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

public class IronSourceNetwork {
    static final String a = "IronSourceNetwork";

    /* renamed from: b  reason: collision with root package name */
    private static ik f5126b;
    private static List<pp> c = new ArrayList();
    private static lk d;

    private static synchronized void a() throws Exception {
        synchronized (IronSourceNetwork.class) {
            if (f5126b == null) {
                throw new NullPointerException("Call initSDK first");
            }
        }
    }

    public static synchronized void addInitListener(pp ppVar) {
        synchronized (IronSourceNetwork.class) {
            lk lkVar = d;
            if (lkVar == null) {
                c.add(ppVar);
            } else if (lkVar.b()) {
                ppVar.onSuccess();
            } else {
                ppVar.onFail(d.a());
            }
        }
    }

    public static synchronized void destroyAd(zj zjVar) throws Exception {
        synchronized (IronSourceNetwork.class) {
            a();
            f5126b.b(zjVar);
        }
    }

    public static synchronized e getControllerManager() {
        e a2;
        synchronized (IronSourceNetwork.class) {
            a2 = f5126b.a();
        }
        return a2;
    }

    public static String getVersion() {
        return SDKUtils.getSDKVersion();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x004f, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void initSDK(android.content.Context r4, java.lang.String r5, java.lang.String r6, java.util.Map<java.lang.String, java.lang.String> r7) {
        /*
            java.lang.String r0 = "Failed to init event tracker: "
            java.lang.Class<com.ironsource.sdk.IronSourceNetwork> r1 = com.ironsource.sdk.IronSourceNetwork.class
            monitor-enter(r1)
            boolean r2 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x0014 }
            if (r2 == 0) goto L_0x0016
            java.lang.String r4 = "IronSourceNetwork"
            java.lang.String r5 = "applicationKey is NULL"
            com.ironsource.sdk.utils.Logger.e(r4, r5)     // Catch:{ all -> 0x0014 }
            monitor-exit(r1)
            return
        L_0x0014:
            r4 = move-exception
            goto L_0x0050
        L_0x0016:
            com.ironsource.ik r2 = f5126b     // Catch:{ all -> 0x0014 }
            if (r2 != 0) goto L_0x004e
            com.ironsource.sdk.utils.SDKUtils.setInitSDKParams(r7)     // Catch:{ all -> 0x0014 }
            org.json.JSONObject r2 = com.ironsource.sdk.utils.SDKUtils.getNetworkConfiguration()     // Catch:{ all -> 0x0014 }
            java.lang.String r3 = "events"
            org.json.JSONObject r2 = r2.optJSONObject(r3)     // Catch:{ Exception -> 0x002b }
            a(r4, r2, r6, r5, r7)     // Catch:{ Exception -> 0x002b }
            goto L_0x0048
        L_0x002b:
            r7 = move-exception
            com.ironsource.q9 r2 = com.ironsource.q9.d()     // Catch:{ all -> 0x0014 }
            r2.a((java.lang.Throwable) r7)     // Catch:{ all -> 0x0014 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0014 }
            r2.<init>(r0)     // Catch:{ all -> 0x0014 }
            java.lang.String r7 = r7.getMessage()     // Catch:{ all -> 0x0014 }
            r2.append(r7)     // Catch:{ all -> 0x0014 }
            java.lang.String r7 = r2.toString()     // Catch:{ all -> 0x0014 }
            java.lang.String r0 = "IronSourceNetwork"
            com.ironsource.sdk.utils.Logger.e(r0, r7)     // Catch:{ all -> 0x0014 }
        L_0x0048:
            com.ironsource.ik r4 = com.ironsource.dk.a((android.content.Context) r4, (java.lang.String) r5, (java.lang.String) r6)     // Catch:{ all -> 0x0014 }
            f5126b = r4     // Catch:{ all -> 0x0014 }
        L_0x004e:
            monitor-exit(r1)
            return
        L_0x0050:
            monitor-exit(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.sdk.IronSourceNetwork.initSDK(android.content.Context, java.lang.String, java.lang.String, java.util.Map):void");
    }

    public static synchronized boolean isAdAvailableForInstance(zj zjVar) {
        synchronized (IronSourceNetwork.class) {
            ik ikVar = f5126b;
            if (ikVar == null) {
                return false;
            }
            boolean a2 = ikVar.a(zjVar);
            return a2;
        }
    }

    public static synchronized void loadAd(zj zjVar, Map<String, String> map) throws Exception {
        synchronized (IronSourceNetwork.class) {
            a();
            f5126b.a(zjVar, map);
        }
    }

    public static synchronized void loadAdView(Activity activity, zj zjVar, Map<String, String> map) throws Exception {
        synchronized (IronSourceNetwork.class) {
            a();
            f5126b.b(activity, zjVar, map);
        }
    }

    public static void onPause(Activity activity) {
        ik ikVar = f5126b;
        if (ikVar != null) {
            ikVar.onPause(activity);
        }
    }

    public static void onResume(Activity activity) {
        ik ikVar = f5126b;
        if (ikVar != null) {
            ikVar.onResume(activity);
        }
    }

    public static synchronized void release(Activity activity) {
        synchronized (IronSourceNetwork.class) {
            ik ikVar = f5126b;
            if (ikVar != null) {
                ikVar.a(activity);
            }
        }
    }

    public static synchronized void showAd(Activity activity, zj zjVar, Map<String, String> map) throws Exception {
        synchronized (IronSourceNetwork.class) {
            a();
            f5126b.a(activity, zjVar, map);
        }
    }

    public static synchronized void updateInitFailed(nh nhVar) {
        synchronized (IronSourceNetwork.class) {
            try {
                d = new lk(nhVar);
                for (pp onFail : c) {
                    onFail.onFail(nhVar);
                }
                c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized void updateInitSucceeded() {
        synchronized (IronSourceNetwork.class) {
            try {
                d = new lk();
                for (pp onSuccess : c) {
                    onSuccess.onSuccess();
                }
                c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void a(Context context, JSONObject jSONObject, String str, String str2, Map<String, String> map) throws Exception {
        if (jSONObject != null) {
            fc a2 = uh.a(jSONObject);
            if (a2.a()) {
                th.a(a2, uh.a(context, str, str2, map));
            }
        }
    }
}
