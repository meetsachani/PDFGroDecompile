package com.vungle.ads.internal;

import android.content.Context;
import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.google.firebase.sessions.settings.RemoteSettings;
import com.vungle.ads.InvalidAppId;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.SdkNotInitialized;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.VungleError;
import com.vungle.ads.VungleWrapperFramework;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.task.CleanupJob;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.HISPj7KHQ7;
import kotlin.LazyThreadSafetyMode;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO00o.C7406OooO0o0;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.o000000;
import oOOO0O0O.oO00oOO0.C7519Wja3o2vx62;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.C7754OooO0oo;
import oOOO0O0O.oO0OO00O.C7756OooOOOo;
import oOOO0O0O.oO0OO00O.C7759OooOOoo;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO00O.OooOO0O;
import oOOO0O0O.oO0OO0oO.C7768HISPj7KHQ7;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import oOOO0O0O.oO0OOO0O.OooOOO;
import oOOO0O0O.oO0OOO0O.OooOOOO;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OOOo0.C7847OoooOO0;
import oOOO0O0O.oO0OooOo.C8033Wja3o2vx62;
import oOOO0O0O.oO0OoooO.OooOo;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOo00o0o.OooO00o;
import oOOO0O0O.oOo00o0o.SJowARcXwM;
import oOOO0O0O.oOo00oO0.C9892HISPj7KHQ7;
import oOOO0O0O.oOo00oO0.C9900OooO0oo;
import oOOO0O0O.oOo00oO0.C9903SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public final class VungleInitializer {
    @NotNull
    public static final OooOOOO Companion = new OooOOOO((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "VungleInitializer";
    @NotNull
    private final C7847OoooOO0 initDurationMetric = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS);
    /* access modifiers changed from: private */
    @NotNull
    public final CopyOnWriteArrayList<oOOO0O0O.oO0OOOo0.OooOOOO> initializationCallbackArray = new CopyOnWriteArrayList<>();
    @NotNull
    private AtomicBoolean isInitialized = new AtomicBoolean(false);
    @NotNull
    private AtomicBoolean isInitializing = new AtomicBoolean(false);

    private final void configure(Context context, String str) {
        boolean z;
        try {
            ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            C8218SJowARcXwM HISPj7KHQ7 = HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleInitializer$configure$$inlined$inject$1(context));
            ConfigManager configManager = ConfigManager.INSTANCE;
            o000000 cachedConfig = configManager.getCachedConfig(m4342configure$lambda4(HISPj7KHQ7), str);
            if (cachedConfig != null) {
                ConfigManager.initWithConfig$vungle_ads_release$default(configManager, context, cachedConfig, true, (C7843OoooO) null, 8, (Object) null);
                z = true;
            } else {
                z = false;
            }
            this.isInitialized.set(true);
            onInitSuccess();
            OooO.Companion.d(TAG, "Running cleanup and resend tpat jobs. " + Thread.currentThread().getId());
            ((C9900OooO0oo) m4343configure$lambda5(HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleInitializer$configure$$inlined$inject$2(context)))).execute(C9892HISPj7KHQ7.makeJobInfo$default(CleanupJob.Companion, (String) null, 1, (Object) null));
            if (!z) {
                configManager.fetchConfigAsync$vungle_ads_release(context, new VungleInitializer$configure$1(this, context));
            } else {
                downloadMraidJs(context);
            }
        } catch (Throwable th) {
            OooO.Companion.e(TAG, "Cannot get config", th);
        }
    }

    /* renamed from: configure$lambda-4  reason: not valid java name */
    private static final C8033Wja3o2vx62 m4342configure$lambda4(C8218SJowARcXwM sJowARcXwM) {
        return (C8033Wja3o2vx62) sJowARcXwM.getValue();
    }

    /* renamed from: configure$lambda-5  reason: not valid java name */
    private static final C9903SJowARcXwM m4343configure$lambda5(C8218SJowARcXwM sJowARcXwM) {
        return (C9903SJowARcXwM) sJowARcXwM.getValue();
    }

    /* access modifiers changed from: private */
    public final void downloadMraidJs(Context context) {
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        OooO00o.downloadJs$default(OooO00o.INSTANCE, m4344downloadMraidJs$lambda6(HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleInitializer$downloadMraidJs$$inlined$inject$1(context))), m4345downloadMraidJs$lambda7(HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleInitializer$downloadMraidJs$$inlined$inject$2(context))), ((R7N8DF4OVS) m4346downloadMraidJs$lambda8(HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleInitializer$downloadMraidJs$$inlined$inject$3(context)))).getBackgroundExecutor(), (SJowARcXwM) null, (C7449OooOo0) null, 24, (Object) null);
    }

    /* renamed from: downloadMraidJs$lambda-6  reason: not valid java name */
    private static final OooOO0O m4344downloadMraidJs$lambda6(C8218SJowARcXwM sJowARcXwM) {
        return (OooOO0O) sJowARcXwM.getValue();
    }

    /* renamed from: downloadMraidJs$lambda-7  reason: not valid java name */
    private static final C7406OooO0o0 m4345downloadMraidJs$lambda7(C8218SJowARcXwM sJowARcXwM) {
        return (C7406OooO0o0) sJowARcXwM.getValue();
    }

    /* renamed from: downloadMraidJs$lambda-8  reason: not valid java name */
    private static final C7768HISPj7KHQ7 m4346downloadMraidJs$lambda8(C8218SJowARcXwM sJowARcXwM) {
        return (C7768HISPj7KHQ7) sJowARcXwM.getValue();
    }

    private final boolean hasInvalidChar(String str) {
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!Character.isLetterOrDigit(charAt) && charAt != '.') {
                return true;
            }
        }
        return false;
    }

    /* renamed from: init$lambda-0  reason: not valid java name */
    private static final C7768HISPj7KHQ7 m4347init$lambda0(C8218SJowARcXwM sJowARcXwM) {
        return (C7768HISPj7KHQ7) sJowARcXwM.getValue();
    }

    /* renamed from: init$lambda-1  reason: not valid java name */
    private static final VungleApiClient m4348init$lambda1(C8218SJowARcXwM sJowARcXwM) {
        return (VungleApiClient) sJowARcXwM.getValue();
    }

    /* access modifiers changed from: private */
    /* renamed from: init$lambda-2  reason: not valid java name */
    public static final void m4349init$lambda2(Context context, String str, VungleInitializer vungleInitializer, C8218SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(context, "$context");
        C8255OooO0o0.OooOOO0(str, "$appId");
        C8255OooO0o0.OooOOO0(vungleInitializer, "this$0");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$vungleApiClient$delegate");
        C7519Wja3o2vx62.INSTANCE.init(context);
        m4348init$lambda1(sJowARcXwM).initialize(str);
        vungleInitializer.configure(context, str);
    }

    /* access modifiers changed from: private */
    /* renamed from: init$lambda-3  reason: not valid java name */
    public static final void m4350init$lambda3(VungleInitializer vungleInitializer) {
        C8255OooO0o0.OooOOO0(vungleInitializer, "this$0");
        vungleInitializer.onInitError(new OutOfMemory("Config: Out of Memory").logError$vungle_ads_release());
    }

    private final boolean isAppIdInvalid(String str) {
        return OooOO0.o0000Ooo(str) || hasInvalidChar(str);
    }

    public static /* synthetic */ void isInitialized$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void isInitializing$vungle_ads_release$annotations() {
    }

    private final void onInitError(VungleError vungleError) {
        this.isInitializing.set(false);
        String localizedMessage = vungleError.getLocalizedMessage();
        if (localizedMessage == null) {
            localizedMessage = "Exception code is " + vungleError.getCode();
        }
        this.initDurationMetric.setMetricType(Sdk$SDKMetric.SDKMetricType.INIT_TO_FAIL_CALLBACK_DURATION_MS);
        this.initDurationMetric.markEnd();
        oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(this.initDurationMetric, (C7753OooO0oO) null, localizedMessage);
        C7756OooOOOo.INSTANCE.runOnUiThread(new VungleInitializer$onInitError$1(this, vungleError));
        OooO.Companion.e(TAG, localizedMessage);
    }

    private final void onInitSuccess() {
        this.isInitializing.set(false);
        this.initDurationMetric.setMetricType(Sdk$SDKMetric.SDKMetricType.INIT_TO_SUCCESS_CALLBACK_DURATION_MS);
        this.initDurationMetric.markEnd();
        oOOO0O0O.oO0OOOo0.SJowARcXwM.logMetric$vungle_ads_release$default(oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE, this.initDurationMetric, (C7753OooO0oO) null, (String) null, 6, (Object) null);
        C7754OooO0oo oooO0oo = OooO.Companion;
        oooO0oo.d(TAG, "onSuccess " + Thread.currentThread().getId());
        C7756OooOOOo.INSTANCE.runOnUiThread(new VungleInitializer$onInitSuccess$1(this));
    }

    public final void deInit$vungle_ads_release() {
        C7846OoooO0O.Companion.deInit();
        VungleApiClient.Companion.reset$vungle_ads_release();
        this.isInitialized.set(false);
        this.isInitializing.set(false);
        this.initializationCallbackArray.clear();
    }

    public final void init(@NotNull String str, @NotNull Context context, @NotNull oOOO0O0O.oO0OOOo0.OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(str, RemoteConfigConstants.RequestFieldKey.APP_ID);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(oooOOOO, "initializationCallback");
        oOOO0O0O.oO0OOOo0.SJowARcXwM.logMetric$vungle_ads_release$default(oOOO0O0O.oO0OOOo0.SJowARcXwM.INSTANCE, new C7843OoooO(Sdk$SDKMetric.SDKMetricType.SDK_INIT_API), (C7753OooO0oO) null, (String) null, 6, (Object) null);
        this.initDurationMetric.markStart();
        this.initializationCallbackArray.add(oooOOOO);
        if (isAppIdInvalid(str)) {
            StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("App id invalid: ", str, ", package name: ");
            OooOOO0.append(context.getPackageName());
            onInitError(new InvalidAppId(OooOOO0.toString()).logError$vungle_ads_release());
        } else if (C7759OooOOoo.INSTANCE.isOSVersionInvalid()) {
            OooO.Companion.e(TAG, "Init: SDK is supported only for API versions 25 and above.");
            onInitError(new SdkVersionTooLow("Init: SDK is supported only for API versions 25 and above.").logError$vungle_ads_release());
        } else {
            ConfigManager.INSTANCE.setAppId$vungle_ads_release(str);
            if (this.isInitialized.get()) {
                OooO.Companion.d(TAG, "init already complete");
                onInitSuccess();
            } else if (this.isInitializing.getAndSet(true)) {
                OooO.Companion.d(TAG, "init already in progress");
            } else if (Wja3o2vx62.checkSelfPermission(context, "android.permission.ACCESS_NETWORK_STATE") == 0 && Wja3o2vx62.checkSelfPermission(context, "android.permission.INTERNET") == 0) {
                ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
                LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
                ((R7N8DF4OVS) m4347init$lambda0(HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleInitializer$init$$inlined$inject$1(context)))).getBackgroundExecutor().execute(new OooOOO(context, str, this, HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new VungleInitializer$init$$inlined$inject$2(context)), 0), new C6600OooOo00((Object) this, 21));
            } else {
                OooO.Companion.e(TAG, "Network permissions not granted");
                onInitError(new SdkNotInitialized("Network permissions not granted").logError$vungle_ads_release());
            }
        }
    }

    public final boolean isInitialized() {
        return this.isInitialized.get();
    }

    @NotNull
    public final AtomicBoolean isInitialized$vungle_ads_release() {
        return this.isInitialized;
    }

    @NotNull
    public final AtomicBoolean isInitializing$vungle_ads_release() {
        return this.isInitializing;
    }

    public final void setInitialized$vungle_ads_release(@NotNull AtomicBoolean atomicBoolean) {
        C8255OooO0o0.OooOOO0(atomicBoolean, "<set-?>");
        this.isInitialized = atomicBoolean;
    }

    public final void setInitializing$vungle_ads_release(@NotNull AtomicBoolean atomicBoolean) {
        C8255OooO0o0.OooOOO0(atomicBoolean, "<set-?>");
        this.isInitializing = atomicBoolean;
    }

    public final void setIntegrationName(@NotNull VungleWrapperFramework vungleWrapperFramework, @NotNull String str) {
        C8255OooO0o0.OooOOO0(vungleWrapperFramework, "wrapperFramework");
        C8255OooO0o0.OooOOO0(str, "wrapperFrameworkVersion");
        if (vungleWrapperFramework == VungleWrapperFramework.none) {
            OooO.Companion.e(TAG, "Wrapper is null or is none");
            return;
        }
        OooOo oooOo = OooOo.INSTANCE;
        String headerUa = oooOo.getHeaderUa();
        String str2 = vungleWrapperFramework.name() + (str.length() > 0 ? RemoteSettings.FORWARD_SLASH_STRING.concat(str) : "");
        if (OooOO0.o0Oo0oo(headerUa, str2, false)) {
            OooO.Companion.w(TAG, "Wrapper info already set");
            return;
        }
        oooOo.setHeaderUa(headerUa + ';' + str2);
        if (isInitialized()) {
            OooO.Companion.w(TAG, "VUNGLE WARNING: SDK already initialized, you should've set wrapper info before");
        }
    }
}
