package com.grow.common.utilities.ads;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.applovin.mediation.AppLovinUtils;
import com.applovin.sdk.AppLovinMediationProvider;
import com.applovin.sdk.AppLovinPrivacySettings;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkInitializationConfiguration;
import com.google.ads.mediation.inmobi.InMobiConsent;
import com.google.ads.mediation.line.LineExtras;
import com.google.ads.mediation.line.LineMediationAdapter;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.RequestConfiguration;
import com.grow.common.utilities.ads.all_ads.app_open.AppOpenAdManager;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.metadata.a;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o0o00OOO.C4776OooO00o;
import oOOO0O0O.oO0OOOo0.C7857OooooOo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class AdModuleApplication extends Application implements Application.ActivityLifecycleCallbacks, DefaultLifecycleObserver {
    public static final /* synthetic */ int o0000OO0 = 0;
    /* access modifiers changed from: private */
    @Nullable
    public WeakReference<Activity> currentActivity;
    @NotNull
    private final AtomicBoolean isMobileAdsInitializeCalled = new AtomicBoolean(false);

    public static /* synthetic */ void initializeMobileAds$default(AdModuleApplication adModuleApplication, Context context, boolean z, ArrayList arrayList, Function1 function1, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                arrayList = new ArrayList();
            }
            if ((i & 8) != 0) {
                function1 = null;
            }
            adModuleApplication.initializeMobileAds(context, z, arrayList, function1);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: initializeMobileAds");
    }

    public final void initialiseAppLovinMediation(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, AppLovinUtils.ServerParameterKeys.SDK_KEY);
        AppLovinSdk.getInstance(this).initialize(AppLovinSdkInitializationConfiguration.builder(str, (Context) this).setMediationProvider(AppLovinMediationProvider.MAX).build(), new C4776OooO00o(18));
        AppLovinPrivacySettings.setHasUserConsent(true, this);
        AppLovinPrivacySettings.setDoNotSell(true, this);
    }

    public final void initialiseInMobiMediation() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE, true);
            jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, "1");
        } catch (JSONException e) {
            e.printStackTrace();
        }
        InMobiConsent.updateGDPRConsent(jSONObject);
    }

    public final void initialiseIronSourceMediation() {
        IronSource.setConsent(true);
        IronSource.setMetaData(a.a, "true");
    }

    public final void initialiseLiftOffMediation() {
        C7857OooooOo.setGDPRStatus(true, "v1.0.0");
        C7857OooooOo.setCCPAStatus(true);
    }

    public final void initialiseLineMediation() {
        ((AdRequest.Builder) new AdRequest.Builder().addNetworkExtrasBundle(LineMediationAdapter.class, new LineExtras(true).build())).build();
    }

    public final void initialiseMintegralMediation() {
        MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
        mBridgeSDK.setConsentStatus((Context) this, 1);
        mBridgeSDK.setDoNotTrackStatus(this, false);
    }

    public final void initialiseMolocoMediation() {
        MolocoPrivacy.setPrivacy(new MolocoPrivacy.PrivacySettings(Boolean.TRUE, (Boolean) null, (Boolean) null, 6, (C8263OyIbF7L6XB) null));
    }

    public final void initializeMobileAds(@NotNull Context context, boolean z, @NotNull ArrayList<String> arrayList, @Nullable Function1<? super Boolean, Unit> function1) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(arrayList, "deviceIDs");
        if (z) {
            return;
        }
        if (!this.isMobileAdsInitializeCalled.getAndSet(true)) {
            if (!arrayList.isEmpty()) {
                RequestConfiguration build = new RequestConfiguration.Builder().setTestDeviceIds(arrayList).build();
                C8255OooO0o0.OooOO0o(build, "build(...)");
                MobileAds.setRequestConfiguration(build);
            }
            HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62()), (C9869SJowARcXwM) null, (CoroutineStart) null, new AdModuleApplication$initializeMobileAds$1(context, function1, (C9872eyd3OXAZgV<? super AdModuleApplication$initializeMobileAds$1>) null), 3);
        } else if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    public final void loadAppLovIn() {
        HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62()), (C9869SJowARcXwM) null, (CoroutineStart) null, new AdModuleApplication$loadAppLovIn$1(this, (C9872eyd3OXAZgV<? super AdModuleApplication$loadAppLovIn$1>) null), 3);
    }

    public abstract void loadAppOpenAdInOnPause(Activity activity);

    public void onActivityCreated(@NotNull Activity activity, @Nullable Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityDestroyed(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityPaused(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onActivityResumed(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.currentActivity = new WeakReference<>(activity);
    }

    public void onActivitySaveInstanceState(@NotNull Activity activity, @NotNull Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(bundle, "outState");
    }

    public void onActivityStarted(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        if (!AppOpenAdManager.INSTANCE.isShowingAd()) {
            this.currentActivity = new WeakReference<>(activity);
        }
    }

    public void onActivityStopped(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public void onCreate() {
        super.onCreate();
        registerActivityLifecycleCallbacks(this);
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this);
    }

    public void onPause(@NotNull LifecycleOwner lifecycleOwner) {
        Activity activity;
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        super.onPause(lifecycleOwner);
        WeakReference<Activity> weakReference = this.currentActivity;
        if (weakReference != null && (activity = weakReference.get()) != null) {
            loadAppOpenAdInOnPause(activity);
        }
    }

    public void onResume(LifecycleOwner lifecycleOwner) {
        C8255OooO0o0.OooOOO0(lifecycleOwner, "owner");
        if (lifecycleOwner.equals(ProcessLifecycleOwner.Companion.get()) && lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            WeakReference<Activity> weakReference = this.currentActivity;
            if ((weakReference != null ? weakReference.get() : null) != null) {
                HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8374OooOooO.Wja3o2vx62()), (C9869SJowARcXwM) null, (CoroutineStart) null, new AdModuleApplication$onResume$1(this, (C9872eyd3OXAZgV<? super AdModuleApplication$onResume$1>) null), 3);
            }
        }
        super.onResume(lifecycleOwner);
    }

    public abstract void showAppOpenAdInOnResume(Activity activity);
}
