package com.moloco.sdk.internal.unity_bridge;

import android.content.Context;
import android.os.Handler;
import com.ironsource.d9;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.unity_bridge.internal.BsUTWEAMAI;
import com.moloco.sdk.internal.unity_bridge.internal.DxDJysLV5r;
import com.moloco.sdk.internal.unity_bridge.internal.a$a;
import com.moloco.sdk.publisher.InterstitialAd;
import com.moloco.sdk.publisher.MediationInfo;
import com.moloco.sdk.publisher.Moloco;
import com.moloco.sdk.publisher.init.MolocoInitParams;
import kotlin.HISPj7KHQ7;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;
import org.jetbrains.annotations.NotNull;

public final class MolocoUnityPlugin {
    @NotNull
    public static final MolocoUnityPlugin INSTANCE = new MolocoUnityPlugin();
    @NotNull
    private static final String TAG = "MolocoUnityPlugin";
    @NotNull
    private static final C8218SJowARcXwM adManager$delegate = HISPj7KHQ7.Wja3o2vx62(MolocoUnityPlugin$adManager$2.INSTANCE);
    @NotNull
    private static final C8218SJowARcXwM context$delegate = HISPj7KHQ7.Wja3o2vx62(MolocoUnityPlugin$context$2.INSTANCE);
    /* access modifiers changed from: private */
    @NotNull
    public static final C8491OoooOO0 initState = C8503Oooooo0.HISPj7KHQ7(Boolean.FALSE);

    private MolocoUnityPlugin() {
    }

    private final BsUTWEAMAI getAdManager() {
        return (BsUTWEAMAI) adManager$delegate.getValue();
    }

    private final Context getContext() {
        return (Context) context$delegate.getValue();
    }

    public static final void initializeSdk(@NotNull String str, @NotNull String str2, @NotNull MolocoUnityInitCallback molocoUnityInitCallback) {
        C8255OooO0o0.OooOOO0(str, "appKey");
        C8255OooO0o0.OooOOO0(str2, "mediationName");
        C8255OooO0o0.OooOOO0(molocoUnityInitCallback, "callback");
        Moloco.initialize(new MolocoInitParams(INSTANCE.getContext(), str, new MediationInfo(str2)), new MolocoUnityPlugin$initializeSdk$1(str, str2, molocoUnityInitCallback));
    }

    public static final void loadInterstitial(@NotNull String str, @NotNull String str2, @NotNull MolocoUnityLoadCallback molocoUnityLoadCallback) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(str2, "bidResponse");
        C8255OooO0o0.OooOOO0(molocoUnityLoadCallback, "callback");
        if (!((Boolean) ((C7031OooOo0o) initState).getValue()).booleanValue()) {
            INSTANCE.logUninitializedAccessError(d9.g.E);
            return;
        }
        BsUTWEAMAI adManager = INSTANCE.getAdManager();
        String obj = OooOO0.o0000ooO(str).toString();
        adManager.getClass();
        C8255OooO0o0.OooOOO0(obj, "adUnitId");
        Moloco.createInterstitial$default(obj, (String) null, new a$a(BsUTWEAMAI.HISPj7KHQ7(), adManager, obj, str2, molocoUnityLoadCallback), 2, (Object) null);
    }

    private final void logUninitializedAccessError(String str) {
        MolocoLogger.error$default(MolocoLogger.INSTANCE, TAG, OooOOO0.OooO00o("ERROR: Failed to execute ", str, "() - please ensure the Moloco Unity Plugin has been initialized by calling 'MolocoSdk.InitializeSdk();'!"), (Throwable) null, false, 12, (Object) null);
    }

    public static final void showInterstitial(@NotNull String str, @NotNull MolocoUnityShowCallback molocoUnityShowCallback) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(molocoUnityShowCallback, "callback");
        if (!((Boolean) ((C7031OooOo0o) initState).getValue()).booleanValue()) {
            INSTANCE.logUninitializedAccessError(d9.g.H);
            return;
        }
        BsUTWEAMAI adManager = INSTANCE.getAdManager();
        String obj = OooOO0.o0000ooO(str).toString();
        adManager.getClass();
        C8255OooO0o0.OooOOO0(obj, "adUnitId");
        Handler HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7();
        InterstitialAd interstitialAd = (InterstitialAd) adManager.HISPj7KHQ7.get(obj);
        if (interstitialAd == null || !interstitialAd.isLoaded()) {
            if (interstitialAd != null) {
                interstitialAd.destroy();
            }
            HISPj7KHQ7.post(new com.facebook.HISPj7KHQ7(10, molocoUnityShowCallback, obj));
            return;
        }
        interstitialAd.show(new DxDJysLV5r(HISPj7KHQ7, molocoUnityShowCallback));
    }
}
