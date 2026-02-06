package com.moloco.sdk.internal.unity_bridge;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.publisher.Initialization;
import com.moloco.sdk.publisher.MolocoInitStatus;
import com.moloco.sdk.publisher.MolocoInitializationListener;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import org.jetbrains.annotations.NotNull;

public final class MolocoUnityPlugin$initializeSdk$1 implements MolocoInitializationListener {
    final /* synthetic */ String $appKey;
    final /* synthetic */ MolocoUnityInitCallback $callback;
    final /* synthetic */ String $mediationName;

    public MolocoUnityPlugin$initializeSdk$1(String str, String str2, MolocoUnityInitCallback molocoUnityInitCallback) {
        this.$appKey = str;
        this.$mediationName = str2;
        this.$callback = molocoUnityInitCallback;
    }

    public final void onMolocoInitializationStatus(@NotNull MolocoInitStatus molocoInitStatus) {
        C8255OooO0o0.OooOOO0(molocoInitStatus, "initStatus");
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.info$default(molocoLogger, "MolocoUnityPlugin", "initialized " + this.$appKey + ' ' + this.$mediationName + ' ' + molocoInitStatus.getInitialization(), (Throwable) null, false, 12, (Object) null);
        boolean z = molocoInitStatus.getInitialization() == Initialization.SUCCESS;
        MolocoUnityInitCallback molocoUnityInitCallback = this.$callback;
        C8491OoooOO0 access$getInitState$p = MolocoUnityPlugin.initState;
        Boolean valueOf = Boolean.valueOf(z);
        C7031OooOo0o oooOo0o = (C7031OooOo0o) access$getInitState$p;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, valueOf);
        molocoUnityInitCallback.onInitialized(z);
    }
}
