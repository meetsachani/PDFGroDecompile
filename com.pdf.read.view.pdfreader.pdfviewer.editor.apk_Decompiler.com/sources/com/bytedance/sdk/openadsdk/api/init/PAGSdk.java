package com.bytedance.sdk.openadsdk.api.init;

import android.app.Application;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.pm.PackageManager;
import android.content.pm.ShortcutManager;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.WebView;
import com.bytedance.adsdk.ugeno.bTR.EM;
import com.bytedance.sdk.component.Da.nO;
import com.bytedance.sdk.component.Is;
import com.bytedance.sdk.component.VH.eV;
import com.bytedance.sdk.component.VH.rJU;
import com.bytedance.sdk.component.eV.sWS;
import com.bytedance.sdk.component.utils.Da;
import com.bytedance.sdk.component.utils.iEF;
import com.bytedance.sdk.component.utils.vDE;
import com.bytedance.sdk.component.utils.ySz;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.CacheDirFactory;
import com.bytedance.sdk.openadsdk.InitConfig;
import com.bytedance.sdk.openadsdk.Xfp.vDE.bTR;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.api.factory.IADTypeLoaderFactory;
import com.bytedance.sdk.openadsdk.api.factory.ISDKTypeFactory;
import com.bytedance.sdk.openadsdk.api.factory.SDKTypeConfig;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.Da.eAq;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.settings.vZ;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.core.zN;
import com.bytedance.sdk.openadsdk.iEF.Is;
import com.bytedance.sdk.openadsdk.multipro.Eq;
import com.bytedance.sdk.openadsdk.multipro.vDE;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.ID;
import com.bytedance.sdk.openadsdk.utils.YWK;
import com.bytedance.sdk.openadsdk.utils.jT;
import com.bytedance.sdk.openadsdk.utils.sp;
import com.ironsource.d9;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.s;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O0OOO0.HISPj7KHQ7;
import oOOO0O0O.o0O0Oo0O.C3817HISPj7KHQ7;
import org.json.JSONObject;

public class PAGSdk {
    public static final int INIT_LOCAL_FAIL_CODE = 4000;
    private static long Is = 0;

    public interface PAGInitCallback {
        void fail(int i, String str);

        void success();
    }

    static {
        try {
            Is.Is((Is.C0046Is) new Is.C0046Is() {
                public ExecutorService getExecutorService() {
                    return jT.eV();
                }

                public HandlerThread getSafeHandlerThread(String str, int i) {
                    return Da.Is(str, i);
                }
            });
            jT.Is((com.bytedance.sdk.component.Da.Da) new com.bytedance.sdk.component.Da.Da("tt_init_memory_data") {
                public void run() {
                    com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(false);
                    PAGInitHelper.initAPM();
                    PAGInitHelper.initMemoryData();
                }
            });
            Bm.Is(System.currentTimeMillis());
            Bm.vDE();
            rJU.setWebViewProvider(new rJU.Eq() {
                public WebView createWebView(Context context, AttributeSet attributeSet, int i) {
                    if (!(context instanceof MutableContextWrapper)) {
                        context = context.getApplicationContext();
                    }
                    if (i != 0) {
                        return new eV(context, attributeSet, i);
                    }
                    try {
                        return new eV(context, attributeSet);
                    } catch (Exception unused) {
                        return i == 0 ? new eV(context, attributeSet) : new eV(context, attributeSet, i);
                    }
                }
            });
        } catch (Throwable th) {
            Log.i("TTAD.PAGSdk", th.getMessage());
        }
    }

    private static void EM(Context context, InitConfig initConfig) {
        if (!TextUtils.isEmpty(initConfig.getPackageName())) {
            iEF.Is(initConfig.getPackageName());
            EM.Is(initConfig.getPackageName());
        } else {
            iEF.Is((String) null);
            EM.Is((String) null);
        }
        uQ.vDE(context);
        if (initConfig.isSupportMultiProcess()) {
            vDE.Is();
        } else {
            vDE.vDE();
        }
        eAq.Is();
        com.bytedance.sdk.openadsdk.core.nO.vDE.Is(context);
    }

    private static void Eq(Context context, InitConfig initConfig) {
        Bm.Is = true;
        zN.Is().Is(initConfig.getAppId()).vDE(initConfig.getGdpr()).eV(initConfig.getPA()).EM(initConfig.getAppIconId()).Is(initConfig.getTitleBarTheme()).Eq(initConfig.getAdxId());
        VH.DaZ();
        if (initConfig instanceof PAGConfig) {
            zN.Is().Eq(((PAGConfig) initConfig).getDebugLog() ? 1 : 0);
        }
        try {
            if (vDE(initConfig)) {
                zN.Is().Is();
                ID.Is();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.component.utils.VH.Is();
    }

    public static void addPAGInitCallback(PAGInitCallback pAGInitCallback) {
        if (pAGInitCallback != null && Bm.EM() == 0) {
            PAGInitHelper.CALLBACK_LIST.add(pAGInitCallback);
        }
    }

    public static void closeMultiWebViewFileLock() {
        Eq.Is();
    }

    private static void eV(Context context, InitConfig initConfig) {
        if (com.bytedance.sdk.openadsdk.core.settings.VH.Is()) {
            com.bytedance.sdk.component.Da.rJU.Eq(-1);
            com.bytedance.sdk.component.Da.eV.Is(new nO() {
                public com.bytedance.sdk.component.Da.VH createThreadFactory(int i, String str) {
                    return new com.bytedance.sdk.component.Da.VH(i, str) {
                        public Thread newThread(Runnable runnable) {
                            if (com.bytedance.sdk.component.Da.VH.sCrashHappened) {
                                return null;
                            }
                            int Hnc = vZ.eC().Hnc();
                            if (Hnc < -524288 || Hnc >= 0) {
                                return super.newThread(runnable);
                            }
                            Thread thread = new Thread(this.Is, runnable, this.vDE, (long) Hnc);
                            if (thread.isDaemon()) {
                                thread.setDaemon(false);
                            }
                            int i = this.Eq;
                            if (i > 10 || i <= 0) {
                                this.Eq = 5;
                            }
                            thread.setPriority(this.Eq);
                            return thread;
                        }
                    };
                }
            });
            Eq.Is(context);
            com.bytedance.sdk.openadsdk.bTR.vDE.Eq();
            Bm.vDE.set(true);
            try {
                com.bytedance.sdk.component.adexpress.Is.Is.Is.Is().Is((sWS) new com.bytedance.sdk.openadsdk.VH.Is());
            } catch (Exception e) {
                ySz.Eq("TTAD.PAGSdk", e.getMessage());
            }
            Eq(initConfig);
            Eq(context, initConfig);
            HISPj7KHQ7.BsUTWEAMAI(context);
            HISPj7KHQ7.DxDJysLV5r();
            HISPj7KHQ7.cWbN6pumKk(initConfig.isSupportMultiProcess());
            HISPj7KHQ7.R7N8DF4OVS(com.bytedance.sdk.openadsdk.ID.vDE.Is().vDE().rJU());
        }
    }

    public static String getApplicationName(Context context) {
        try {
            PackageManager packageManager = context.getApplicationContext().getPackageManager();
            return (String) packageManager.getApplicationLabel(packageManager.getApplicationInfo(context.getPackageName(), 128));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static void getBiddingToken(final Context context, final PAGBiddingRequest pAGBiddingRequest, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback != null) {
            if (com.bytedance.sdk.openadsdk.common.eV.Is()) {
                biddingTokenCallback.onBiddingTokenCollected((String) null);
            } else {
                jT.eV(new com.bytedance.sdk.component.Da.Da("getBiddingToken") {
                    public void run() {
                        uQ.vDE(context);
                        biddingTokenCallback.onBiddingTokenCollected(PAGSdk.vDE(pAGBiddingRequest));
                        com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(false);
                    }
                });
            }
        }
    }

    public static String getSDKVersion() {
        return zN.Is() != null ? zN.Is().Eq() : "";
    }

    public static void init(final Context context, final PAGConfig pAGConfig, final PAGInitCallback pAGInitCallback) {
        Bm.vDE().post(new Runnable() {
            public void run() {
                PAGSdk.vDE(context, pAGConfig, pAGInitCallback);
            }
        });
        Bm.Da();
    }

    public static boolean isInitSuccess() {
        return Bm.EM() == 1;
    }

    public static boolean onlyVerityPlayable(String str, int i, String str2, String str3, String str4) {
        if (zN.Is() != null) {
            return zN.Is().Is(str, i, str2, str3, str4);
        }
        return false;
    }

    private static void rJU(final Context context, final InitConfig initConfig) {
        SystemClock.elapsedRealtime();
        jT.Is((com.bytedance.sdk.component.Da.Da) new com.bytedance.sdk.component.Da.Da("init_sync") {
            public void run() {
                Bm.Is(initConfig.getData());
                com.bytedance.sdk.openadsdk.feP.Is.Is(context, initConfig.getAppId());
                com.bytedance.sdk.openadsdk.feP.Is.Is();
                com.bytedance.sdk.openadsdk.uQ.Eq.Is();
                com.bytedance.sdk.openadsdk.uQ.Eq.vDE();
                new YWK();
                com.bytedance.sdk.component.adexpress.Is.vDE.rJU.Is(com.bytedance.sdk.openadsdk.utils.ySz.Is() * 10);
                com.bytedance.sdk.openadsdk.EM.Is.EM.Is(context, initConfig.isSupportMultiProcess());
                com.bytedance.sdk.openadsdk.core.sWS.Is().vDE();
                com.bytedance.sdk.openadsdk.core.VH.Eq.Is();
                com.bytedance.sdk.openadsdk.iEF.Is.Is(new Is.C0088Is() {
                    public void onGdprChanged(int i) {
                        PAGConfig.setGDPRConsent(i);
                    }
                });
                vZ.EM = vZ.Eq(context);
                bTR.vDE();
                JSONObject UJ = uQ.EM().UJ();
                if (UJ != null) {
                    try {
                        C3817HISPj7KHQ7.HISPj7KHQ7 = UJ.optInt("splash", 10);
                        C3817HISPj7KHQ7.Wja3o2vx62 = UJ.optInt(s.j, 10);
                        C3817HISPj7KHQ7.eyd3OXAZgV = UJ.optInt("brand", 10);
                        int optInt = UJ.optInt("other", 10);
                        C3817HISPj7KHQ7.DxDJysLV5r = optInt;
                        if (C3817HISPj7KHQ7.HISPj7KHQ7 < 0) {
                            C3817HISPj7KHQ7.HISPj7KHQ7 = 10;
                        }
                        if (C3817HISPj7KHQ7.Wja3o2vx62 < 0) {
                            C3817HISPj7KHQ7.Wja3o2vx62 = 10;
                        }
                        if (C3817HISPj7KHQ7.eyd3OXAZgV < 0) {
                            C3817HISPj7KHQ7.eyd3OXAZgV = 10;
                        }
                        if (optInt < 0) {
                            C3817HISPj7KHQ7.DxDJysLV5r = 10;
                        }
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
                C3817HISPj7KHQ7.Wja3o2vx62(CacheDirFactory.getICacheDir(0));
                com.bytedance.sdk.openadsdk.core.settings.rJU EM = uQ.EM();
                if (!EM.sO()) {
                    synchronized (EM) {
                        try {
                            if (!EM.sO()) {
                                EM.vDE();
                                EM.hi();
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
                DeviceUtils.nO();
                PAGInitHelper.maybeAsyncInitTask(context);
                PAGSdk.getBiddingToken();
                com.bytedance.sdk.component.Da.rJU.Is(true);
                com.bytedance.sdk.component.Da.rJU.Is((com.bytedance.sdk.component.Da.Eq) new com.bytedance.sdk.openadsdk.sWS.vDE.Is());
                DeviceUtils.Is(context);
                DeviceUtils.eAq(context);
                DeviceUtils.vZ(context);
                com.bytedance.sdk.openadsdk.sWS.Is.Is();
                com.bytedance.sdk.openadsdk.core.settings.EM.Is();
                com.bytedance.sdk.openadsdk.sWS.Eq.EM();
                sp.vZ(context);
                com.bytedance.sdk.openadsdk.EM.Eq.Is();
                PAGSdk.Eq();
                com.bytedance.sdk.openadsdk.core.VH.Eq.vDE();
                com.bytedance.sdk.openadsdk.core.EM.Is.Is().vDE();
                com.bytedance.sdk.component.Da.Eq.Eq.Is(Bm.vDE());
                com.bytedance.sdk.component.utils.vDE.Is((vDE.Is) new vDE.Is() {
                    public ExecutorService getAsyncStartActivityThreadPool() {
                        return jT.VH();
                    }

                    public boolean isEnableAsyncStartActivity() {
                        return com.bytedance.sdk.openadsdk.feP.Is.Is("start_activity_async", 0) == 1;
                    }

                    public boolean isStartActivityBySubThread() {
                        return com.bytedance.sdk.openadsdk.feP.Is.Is("start_act_asy", 0) == 1;
                    }
                });
                sp.Eq();
            }
        });
    }

    public static void setAabPackageName(String str) {
        if (!TextUtils.isEmpty(str)) {
            iEF.Is(str);
            EM.Is(str);
        }
    }

    public static void setAdRevenue(JSONObject jSONObject) {
        if (jSONObject != null && uQ.EM().uQ() && isInitSuccess()) {
            com.bytedance.sdk.openadsdk.sWS.Eq.Is().Is(jSONObject);
        }
    }

    private static void setSdkDisable(boolean z) {
        com.bytedance.sdk.openadsdk.common.eV.Is(z);
    }

    /* access modifiers changed from: private */
    public static void vDE(final Context context, final InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        Context applicationContext;
        Is = SystemClock.elapsedRealtime();
        uQ.vDE(context);
        if (pAGInitCallback != null) {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                if (!list.contains(pAGInitCallback)) {
                    list.add(pAGInitCallback);
                    if (Bm.EM() == 3) {
                        return;
                    }
                }
            }
        }
        if (com.bytedance.sdk.openadsdk.common.eV.Is()) {
            vDE(-1, "DisableSDK is called, interrupt initialization");
        } else if (isInitSuccess()) {
            EM();
            Eq(initConfig);
        } else if (initConfig == null) {
            vDE(4000, "PAGConfig is null, please check.");
        } else {
            Bm.Is(3);
            int pa = initConfig.getPA();
            if (pa < -1 || pa > 1) {
                vDE(10004, com.bytedance.sdk.openadsdk.core.Da.Is(10004));
            } else if (context == null) {
                vDE(4000, "Context is null, please check. ");
            } else {
                if (!(context instanceof Application) && (applicationContext = context.getApplicationContext()) != null) {
                    context = applicationContext;
                }
                EM(context, initConfig);
                ApmHelper.initApm(context, initConfig);
                try {
                    VH.Is((com.bytedance.sdk.openadsdk.core.vZ) new com.bytedance.sdk.openadsdk.core.vZ() {
                        public void fail(int i, String str) {
                            PAGSdk.vDE(i, str);
                        }

                        public void success() {
                            PAGSdk.EM();
                        }
                    });
                    try {
                        iEF.Is(uQ.Is(), "tt_ad_logo_txt");
                        if (iEF.EM(context, "tt_ad_logo") == 0) {
                            Is(initConfig, pAGInitCallback);
                        } else if (!isInitSuccess()) {
                            final com.bytedance.sdk.openadsdk.eV.Is is = new com.bytedance.sdk.openadsdk.eV.Is();
                            SDKTypeConfig.setSdkTypeFactory(new ISDKTypeFactory() {
                                public IADTypeLoaderFactory createADTypeLoaderFactory(String str) {
                                    return is;
                                }
                            });
                            if (!initConfig.isSupportMultiProcess()) {
                                vDE(context, initConfig);
                                return;
                            }
                            com.bytedance.sdk.openadsdk.multipro.aidl.Is.Is().Is((com.bytedance.sdk.openadsdk.multipro.aidl.vDE) new com.bytedance.sdk.openadsdk.multipro.aidl.vDE() {
                                public void onServiceConnected() {
                                    Bm.vDE().post(new Runnable() {
                                        public void run() {
                                            AnonymousClass6 r0 = AnonymousClass6.this;
                                            PAGSdk.vDE(context, initConfig);
                                        }
                                    });
                                }
                            });
                            com.bytedance.sdk.openadsdk.multipro.aidl.Is.Is().Eq();
                        } else if (pAGInitCallback != null) {
                            EM();
                        }
                    } catch (Throwable unused) {
                        Is(initConfig, pAGInitCallback);
                    }
                } catch (Throwable unused2) {
                    vDE(4000, "Internal Error, setting exception. ");
                }
            }
        }
    }

    public static void getBiddingToken(final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback != null) {
            if (com.bytedance.sdk.openadsdk.common.eV.Is()) {
                biddingTokenCallback.onBiddingTokenCollected((String) null);
            } else {
                jT.eV(new com.bytedance.sdk.component.Da.Da("getBiddingToken") {
                    public void run() {
                        biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken());
                        com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(false);
                    }
                });
            }
        }
    }

    private static void Is(InitConfig initConfig, PAGInitCallback pAGInitCallback) {
        Bm.Is(2);
        if (pAGInitCallback == null) {
            return;
        }
        if (initConfig instanceof PAGConfig) {
            vDE(4000, "resources not found, if you use aab please call PAGConfig.setPackageName");
        } else {
            vDE(4000, "resources not found, if you use aab please call TTAdConfig.setPackageName");
        }
    }

    public static void getBiddingToken(final String str, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback != null) {
            if (com.bytedance.sdk.openadsdk.common.eV.Is()) {
                biddingTokenCallback.onBiddingTokenCollected((String) null);
            } else {
                jT.eV(new com.bytedance.sdk.component.Da.Da("getBiddingToken") {
                    public void run() {
                        biddingTokenCallback.onBiddingTokenCollected(PAGSdk.getBiddingToken(str));
                        com.bytedance.sdk.openadsdk.Dv.Is.vDE.Is.Is().Is(false);
                    }
                });
            }
        }
    }

    public static String getBiddingToken(Context context) {
        if (com.bytedance.sdk.openadsdk.common.eV.Is()) {
            return null;
        }
        uQ.vDE(context);
        return getBiddingToken();
    }

    private static void Is(Context context, boolean z, InitConfig initConfig, long j, long j2) {
        com.bytedance.sdk.openadsdk.sWS.Eq.Is();
        final long j3 = j;
        final long j4 = j2;
        final InitConfig initConfig2 = initConfig;
        final Context context2 = context;
        final boolean z2 = z;
        com.bytedance.sdk.openadsdk.sWS.Eq.Is("pangle_sdk_init", false, (com.bytedance.sdk.openadsdk.sWS.vDE) new com.bytedance.sdk.openadsdk.sWS.vDE() {
            public com.bytedance.sdk.openadsdk.sWS.Is.Eq getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                try {
                    boolean Eq2 = VH.vDE().Eq();
                    jSONObject.put(IronSourceConstants.EVENTS_DURATION, j3);
                    jSONObject.put("sdk_init_time", j4);
                    jSONObject.put("is_async", true);
                    jSONObject.put("is_multi_process", initConfig2.isSupportMultiProcess());
                    jSONObject.put("is_debug", PAGSdk.vDE(initConfig2));
                    jSONObject.put("is_use_texture_view", initConfig2.isUseTextureView());
                    jSONObject.put("is_activate_init", Eq2);
                    jSONObject.put("minSdkVersion", sp.PLq(context2));
                    jSONObject.put("targetSdkVersion", sp.nO(context2));
                    jSONObject.put("apm_is_init", ApmHelper.isIsInit());
                    jSONObject.put("is_success", z2);
                    VH.vDE().vDE(false);
                } catch (Exception e) {
                    ySz.Is("TTAD.PAGSdk", "run: ", e);
                }
                return com.bytedance.sdk.openadsdk.sWS.Is.EM.vDE().Is("pangle_sdk_init").vDE(jSONObject.toString());
            }
        });
    }

    /* access modifiers changed from: private */
    public static void EM() {
        Bm.Is(1);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                Iterator<PAGInitCallback> it2 = list.iterator();
                while (it2.hasNext()) {
                    PAGInitCallback next = it2.next();
                    if (next != null) {
                        it2.remove();
                        next.success();
                    }
                }
            }
            com.bytedance.sdk.openadsdk.uQ.Eq.vDE(new com.bytedance.sdk.openadsdk.uQ.EM() {
                public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                    return C3038OoooO.cWbN6pumKk(d9.a.f);
                }
            });
        } catch (Throwable th) {
            ySz.Eq(th.getMessage(), new Object[0]);
        }
    }

    public static String getBiddingToken(Context context, String str) {
        if (com.bytedance.sdk.openadsdk.common.eV.Is()) {
            return null;
        }
        uQ.vDE(context);
        return getBiddingToken(str);
    }

    /* access modifiers changed from: private */
    public static void Eq() {
        ShortcutManager shortcutManager;
        try {
            Context Is2 = uQ.Is();
            if (Is2 != null && (shortcutManager = (ShortcutManager) Is2.getSystemService(ShortcutManager.class)) != null) {
                VH.vDE().Is(shortcutManager.isRequestPinShortcutSupported());
            }
        } catch (Throwable unused) {
        }
    }

    public static String getBiddingToken(String str) {
        if (com.bytedance.sdk.openadsdk.common.eV.Is()) {
            return null;
        }
        if (uQ.Is() == null || zN.Is() == null) {
            return "";
        }
        PAGBiddingRequest pAGBiddingRequest = new PAGBiddingRequest();
        pAGBiddingRequest.setSlotId(str);
        return zN.Is().Is(pAGBiddingRequest);
    }

    private static void Eq(InitConfig initConfig) {
        if (initConfig != null) {
            if (!TextUtils.isEmpty(initConfig.getData())) {
                VH.vDE().Eq(initConfig.getData());
            }
            VH.vDE().Eq(vDE(initConfig));
        }
    }

    public static String getBiddingToken() {
        if (com.bytedance.sdk.openadsdk.common.eV.Is()) {
            return null;
        }
        if (uQ.Is() == null || zN.Is() == null) {
            return "";
        }
        return zN.Is().Is((PAGBiddingRequest) null);
    }

    /* access modifiers changed from: private */
    public static void vDE(Context context, InitConfig initConfig) {
        long j;
        try {
            if (isInitSuccess()) {
                EM();
                return;
            }
            eV(context, initConfig);
            long elapsedRealtime = SystemClock.elapsedRealtime() - Is;
            EM();
            rJU(context, initConfig);
            j = elapsedRealtime;
            Context context2 = context;
            Is(context2, isInitSuccess(), initConfig, SystemClock.elapsedRealtime() - Is, j);
        } catch (Throwable th) {
            th.getMessage();
            ySz.Eq("TTAD.PAGSdk", th.getMessage());
            vDE(4000, th.getMessage());
            j = SystemClock.elapsedRealtime() - Is;
        }
    }

    /* access modifiers changed from: private */
    public static boolean vDE(InitConfig initConfig) {
        return ((PAGConfig) initConfig).getDebugLog();
    }

    /* access modifiers changed from: private */
    public static void vDE(int i, String str) {
        Bm.Is(2);
        try {
            List<PAGInitCallback> list = PAGInitHelper.CALLBACK_LIST;
            synchronized (list) {
                Iterator<PAGInitCallback> it2 = list.iterator();
                while (it2.hasNext()) {
                    PAGInitCallback next = it2.next();
                    if (next != null) {
                        it2.remove();
                        next.fail(i, str);
                    }
                }
                com.bytedance.sdk.openadsdk.uQ.Eq.Eq(new com.bytedance.sdk.openadsdk.uQ.EM() {
                    public com.bytedance.sdk.openadsdk.uQ.vDE.Is generatorModel() {
                        return C3038OoooO.cWbN6pumKk(d9.a.f);
                    }
                });
            }
        } catch (Throwable th) {
            ySz.Eq(th.getMessage(), new Object[0]);
        }
    }

    /* access modifiers changed from: private */
    public static String vDE(PAGBiddingRequest pAGBiddingRequest) {
        if (com.bytedance.sdk.openadsdk.common.eV.Is()) {
            return null;
        }
        if (uQ.Is() == null || zN.Is() == null) {
            return "";
        }
        return zN.Is().Is(pAGBiddingRequest);
    }
}
