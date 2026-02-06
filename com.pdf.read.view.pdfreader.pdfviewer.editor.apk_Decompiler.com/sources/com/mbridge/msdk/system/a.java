package com.mbridge.msdk.system;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.MBridgeSDK;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AuthorityInfoBean;
import com.mbridge.msdk.foundation.controller.authoritycontroller.CallBackForDeveloper;
import com.mbridge.msdk.foundation.controller.d;
import com.mbridge.msdk.foundation.same.report.e;
import com.mbridge.msdk.foundation.same.report.f;
import com.mbridge.msdk.foundation.same.report.j;
import com.mbridge.msdk.foundation.tools.MIMManager;
import com.mbridge.msdk.foundation.tools.e0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.foundation.tools.r0;
import com.mbridge.msdk.foundation.tools.t0;
import com.mbridge.msdk.out.DeveloperTransferIdInfo;
import com.mbridge.msdk.out.OnCompletionListener;
import com.mbridge.msdk.out.SDKInitStatusListener;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

public abstract class a implements MBridgeSDK {
    protected static final String LOG_TAG = "com.mbridge.msdk";
    public static Map<String, String> map;
    protected volatile MBridgeSDK.PLUGIN_LOAD_STATUS STATUS = MBridgeSDK.PLUGIN_LOAD_STATUS.INITIAL;
    private final Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = new C0234a();
    protected boolean initCallbacked = false;
    public boolean isCoolStart = true;
    protected volatile boolean isInitStarted = false;
    protected volatile boolean isMIMinited = false;
    protected boolean isRegisteredLifeCycle = false;
    /* access modifiers changed from: private */
    public b mBridgeSDKImplDiff;
    protected volatile Context mContext;
    protected SDKInitStatusListener mStatusListener;
    protected volatile AtomicBoolean sdkInited;

    /* renamed from: com.mbridge.msdk.system.a$a  reason: collision with other inner class name */
    public class C0234a implements Application.ActivityLifecycleCallbacks {
        public C0234a() {
        }

        public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
            if (a.this.isMIMinited) {
                MIMManager.b().f();
            }
        }

        public void onActivityDestroyed(@NonNull Activity activity) {
            if (a.this.isMIMinited) {
                MIMManager.b().g();
            }
        }

        public void onActivityPaused(@NonNull Activity activity) {
            int g = com.mbridge.msdk.foundation.controller.c.m().g();
            o0.b("com.mbridge.msdk", "onActivityPaused currentActivityNum:" + g);
        }

        public void onActivityResumed(@NonNull Activity activity) {
        }

        public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
        }

        public void onActivityStarted(@NonNull Activity activity) {
            int g = com.mbridge.msdk.foundation.controller.c.m().g();
            o0.b("com.mbridge.msdk", "onActivityStarted currentActivityNum:" + g);
            o0.b("com.mbridge.msdk", "onActivityStarted isCoolStart:" + a.this.isCoolStart);
            if (!a.this.isCoolStart && g == 0) {
                j.a("1");
            }
            if (a.this.mBridgeSDKImplDiff != null) {
                b access$000 = a.this.mBridgeSDKImplDiff;
                a aVar = a.this;
                access$000.a(activity, g, aVar.isCoolStart, aVar.mContext);
            }
            a.this.isCoolStart = false;
            com.mbridge.msdk.foundation.controller.c.m().a(g + 1);
        }

        public void onActivityStopped(@NonNull Activity activity) {
            int g = com.mbridge.msdk.foundation.controller.c.m().g();
            o0.b("com.mbridge.msdk", "onActivityStopped currentActivityNum:" + g);
            if (g == 1 || g == 0) {
                j.a("2");
            }
            com.mbridge.msdk.foundation.controller.c.m().a(g - 1);
        }
    }

    public class b implements Runnable {
        final /* synthetic */ boolean a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ long f5899b;

        public b(boolean z, long j) {
            this.a = z;
            this.f5899b = j;
        }

        public void run() {
            try {
                r0.a(a.this.mContext);
                b unused = a.this.mBridgeSDKImplDiff = new b();
                a.this.mBridgeSDKImplDiff.a(a.map);
                d.a().a((Map) a.map, a.this.mContext);
                a.this.STATUS = MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED;
                a.this.mBridgeSDKImplDiff.a(a.this.mContext);
                f.a().c();
                t0.f();
                a.this.initMIMManager();
                e0.a().c();
                a.this.sdkInited.set(true);
                a aVar = a.this;
                if (!aVar.initCallbacked) {
                    aVar.initCallbacked = true;
                    aVar.callbackToDeveloper(this.a, System.currentTimeMillis() - this.f5899b, true, "");
                }
                e.c().b();
            } catch (Throwable th) {
                a.this.sdkInited.set(false);
                a aVar2 = a.this;
                if (!aVar2.initCallbacked) {
                    aVar2.initCallbacked = true;
                    aVar2.callbackToDeveloper(this.a, System.currentTimeMillis() - this.f5899b, false, th.getMessage());
                    return;
                }
                return;
            }
            try {
                if (a.this.mContext instanceof Application) {
                    a aVar3 = a.this;
                    aVar3.registerActivityLifecycleListener((Application) aVar3.mContext);
                }
            } catch (Throwable th2) {
                o0.b("com.mbridge.msdk", th2.getMessage());
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ boolean a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5900b;

        public c(boolean z, String str) {
            this.a = z;
            this.f5900b = str;
        }

        public void run() {
            SDKInitStatusListener sDKInitStatusListener = a.this.mStatusListener;
            if (sDKInitStatusListener == null) {
                return;
            }
            if (this.a) {
                sDKInitStatusListener.onInitSuccess();
            } else {
                sDKInitStatusListener.onInitFail(this.f5900b);
            }
        }
    }

    /* access modifiers changed from: private */
    public void callbackToDeveloper(boolean z, long j, boolean z2, String str) {
        this.isInitStarted = false;
        if (z) {
            com.mbridge.msdk.foundation.same.threadpool.a.c().post(new c(z2, str));
        } else {
            SDKInitStatusListener sDKInitStatusListener = this.mStatusListener;
            if (sDKInitStatusListener != null) {
                if (z2) {
                    sDKInitStatusListener.onInitSuccess();
                } else {
                    sDKInitStatusListener.onInitFail(str);
                }
            }
        }
        j.a(z2, j, str);
    }

    /* access modifiers changed from: private */
    public void initMIMManager() {
        try {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str) && str.equals("Xiaomi")) {
                this.isMIMinited = true;
                MIMManager.b().b(this.mContext.getApplicationContext());
            }
        } catch (Throwable th) {
            o0.b("com.mbridge.msdk", th.getMessage());
        }
    }

    private void unregisterActivityLifecycleListener(Application application) {
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks2;
        if (this.isRegisteredLifeCycle && (activityLifecycleCallbacks2 = this.activityLifecycleCallbacks) != null) {
            application.unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks2);
        }
    }

    public void checkAliveContext(Context context) {
        if (com.mbridge.msdk.foundation.controller.c.m().d() == null && context != null) {
            com.mbridge.msdk.foundation.controller.c.m().b(context);
        }
    }

    public boolean getConsentStatus(Context context) {
        checkAliveContext(context);
        return com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().b();
    }

    public Map<String, String> getMBConfigurationMap(String str, String str2) {
        return getMBConfigurationMap(str, str2, "");
    }

    public MBridgeSDK.PLUGIN_LOAD_STATUS getStatus() {
        return this.STATUS;
    }

    public void init(Map<String, String> map2, Application application) {
        this.mContext = application.getApplicationContext();
        map = map2;
        init();
    }

    public void initAsync(Map<String, String> map2, Application application) {
        this.mContext = application.getApplicationContext();
        map = map2;
        init();
    }

    public void preload(Map<String, Object> map2) {
        if (this.STATUS == MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            d.a().a(map2, 0);
        }
    }

    public void preloadFrame(Map<String, Object> map2) {
        d.a().a(map2, 1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:3:0x000c, code lost:
        if (com.mbridge.msdk.foundation.tools.q0.a().b("c_r_a_l_c", 0) == 0) goto L_0x000e;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void registerActivityLifecycleListener(android.app.Application r5) {
        /*
            r4 = this;
            r0 = 1
            com.mbridge.msdk.foundation.tools.q0 r1 = com.mbridge.msdk.foundation.tools.q0.a()     // Catch:{ Exception -> 0x0010 }
            java.lang.String r2 = "c_r_a_l_c"
            r3 = 0
            int r1 = r1.b((java.lang.String) r2, (int) r3)     // Catch:{ Exception -> 0x0010 }
            if (r1 != 0) goto L_0x001b
        L_0x000e:
            r3 = r0
            goto L_0x001b
        L_0x0010:
            r1 = move-exception
            java.lang.String r1 = r1.getMessage()
            java.lang.String r2 = "com.mbridge.msdk"
            com.mbridge.msdk.foundation.tools.o0.b(r2, r1)
            goto L_0x000e
        L_0x001b:
            if (r5 == 0) goto L_0x0028
            if (r3 == 0) goto L_0x0028
            android.app.Application$ActivityLifecycleCallbacks r1 = r4.activityLifecycleCallbacks
            if (r1 == 0) goto L_0x0026
            r5.registerActivityLifecycleCallbacks(r1)
        L_0x0026:
            r4.isRegisteredLifeCycle = r0
        L_0x0028:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.system.a.registerActivityLifecycleListener(android.app.Application):void");
    }

    public void release() {
        if (this.STATUS == MBridgeSDK.PLUGIN_LOAD_STATUS.COMPLETED) {
            d.a().f();
        }
        if (this.mContext instanceof Application) {
            unregisterActivityLifecycleListener((Application) this.mContext);
        }
        b bVar = this.mBridgeSDKImplDiff;
        if (bVar != null) {
            bVar.a();
        }
        e0.a().e();
    }

    public void setAllowAcquireIds(boolean z) {
        com.mbridge.msdk.foundation.controller.authoritycontroller.b.a(z);
    }

    public void setAllowTransferIdsIfLimit(boolean z) {
        com.mbridge.msdk.foundation.controller.authoritycontroller.b.b(z);
    }

    public void setConsentStatus(Context context, int i) {
        checkAliveContext(context);
        com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().a(i);
    }

    public void setCoppaStatus(Context context, boolean z) {
        checkAliveContext(context);
        com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().b(z ? 1 : 2);
    }

    public void setDeveloperIds(DeveloperTransferIdInfo developerTransferIdInfo) {
        if (!com.mbridge.msdk.foundation.controller.authoritycontroller.b.i() && developerTransferIdInfo != null && !TextUtils.isEmpty(developerTransferIdInfo.getGaid())) {
            com.mbridge.msdk.foundation.tools.f.a(developerTransferIdInfo.getGaid());
        }
    }

    @Deprecated
    public void setDoNotTrackStatus(boolean z) {
        com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(z ? 1 : 0);
    }

    public void setPlayVideoMute(int i, int i2) {
        if (i == 94) {
            com.mbridge.msdk.foundation.same.a.W = i2;
        } else if (i == 287) {
            com.mbridge.msdk.foundation.same.a.X = i2;
        }
    }

    public void setThirdPartyFeatures(Map<String, Object> map2) {
    }

    public void setUserPrivateInfoType(Context context, String str, int i) {
        checkAliveContext(context);
        com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().a(str, i);
    }

    @Deprecated
    public void showUserPrivateInfoTips(Context context, CallBackForDeveloper callBackForDeveloper) {
    }

    public void updateDialogWeakActivity(WeakReference<Activity> weakReference) {
        com.mbridge.msdk.foundation.controller.c.m().a(weakReference);
    }

    public AuthorityInfoBean userPrivateInfo(Context context) {
        checkAliveContext(context);
        return com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().a();
    }

    public Map<String, String> getMBConfigurationMap(String str, String str2, boolean z) {
        return getMBConfigurationMap(str, str2, "");
    }

    public void setDoNotTrackStatus(Context context, boolean z) {
        checkAliveContext(context);
        com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(z ? 1 : 0);
    }

    public Map<String, String> getMBConfigurationMap(String str, String str2, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put(MBridgeConstans.ID_MBRIDGE_APPID, str);
        hashMap.put(MBridgeConstans.ID_MBRIDGE_APPKEY, str2);
        hashMap.put(MBridgeConstans.ID_MBRIDGE_WX_APPID, str3);
        hashMap.put(MBridgeConstans.ID_MBRIDGE_STARTUPCRASH, String.valueOf(1));
        return hashMap;
    }

    public void setConsentStatus(Context context) {
        checkAliveContext(context);
        com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().a(context, (OnCompletionListener) null);
    }

    public void init(Map<String, String> map2, Context context) {
        this.mContext = context.getApplicationContext();
        map = map2;
        init();
    }

    public void initAsync(Map<String, String> map2, Context context) {
        this.mContext = context.getApplicationContext();
        map = map2;
        init();
    }

    public void setConsentStatus(Context context, OnCompletionListener onCompletionListener) {
        checkAliveContext(context);
        com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().a(context, onCompletionListener);
    }

    public void init(Map<String, String> map2, Application application, SDKInitStatusListener sDKInitStatusListener) {
        this.mContext = application;
        this.mStatusListener = sDKInitStatusListener;
        map = map2;
        init();
    }

    public void initAsync(Map<String, String> map2, Application application, SDKInitStatusListener sDKInitStatusListener) {
        this.mContext = application;
        this.mStatusListener = sDKInitStatusListener;
        map = map2;
        init();
    }

    public Map<String, String> getMBConfigurationMap(String str, String str2, String str3, boolean z) {
        return getMBConfigurationMap(str, str2, "");
    }

    public void init(Map<String, String> map2, Context context, SDKInitStatusListener sDKInitStatusListener) {
        this.mContext = context.getApplicationContext();
        this.mStatusListener = sDKInitStatusListener;
        map = map2;
        init();
    }

    public void initAsync(Map<String, String> map2, Context context, SDKInitStatusListener sDKInitStatusListener) {
        this.mContext = context.getApplicationContext();
        this.mStatusListener = sDKInitStatusListener;
        map = map2;
        init();
    }

    private void init() {
        SDKInitStatusListener sDKInitStatusListener;
        SDKInitStatusListener sDKInitStatusListener2;
        if (this.sdkInited == null) {
            this.sdkInited = new AtomicBoolean(false);
        }
        this.initCallbacked = false;
        try {
            if (this.sdkInited.get() && (sDKInitStatusListener2 = this.mStatusListener) != null && !this.initCallbacked) {
                this.initCallbacked = true;
                sDKInitStatusListener2.onInitSuccess();
                return;
            }
        } catch (Exception e) {
            o0.b("com.mbridge.msdk", e.getMessage());
        }
        if (this.mContext == null && (sDKInitStatusListener = this.mStatusListener) != null) {
            this.initCallbacked = true;
            sDKInitStatusListener.onInitFail("Context can not be null.");
        } else if (!this.isInitStarted) {
            long currentTimeMillis = System.currentTimeMillis();
            boolean z = Looper.myLooper() == Looper.getMainLooper();
            this.isInitStarted = true;
            try {
                com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new b(z, currentTimeMillis));
            } catch (Exception e2) {
                o0.b("com.mbridge.msdk", "INIT FAIL", e2);
                if (this.sdkInited != null) {
                    this.sdkInited.set(false);
                }
                if (!this.initCallbacked) {
                    this.initCallbacked = true;
                    callbackToDeveloper(z, System.currentTimeMillis() - currentTimeMillis, false, e2.getMessage());
                }
            }
        }
    }

    public void init(Application application) {
        this.mContext = application.getApplicationContext();
        init();
    }
}
