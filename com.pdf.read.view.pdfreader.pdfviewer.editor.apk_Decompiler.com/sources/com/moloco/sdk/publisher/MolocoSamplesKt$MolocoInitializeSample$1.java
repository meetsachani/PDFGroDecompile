package com.moloco.sdk.publisher;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import com.moloco.sdk.internal.MolocoLogger;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class MolocoSamplesKt$MolocoInitializeSample$1 implements MolocoInitializationListener {
    final /* synthetic */ Context $appContext;

    public MolocoSamplesKt$MolocoInitializeSample$1(Context context) {
        this.$appContext = context;
    }

    public final void onMolocoInitializationStatus(@NotNull MolocoInitStatus molocoInitStatus) {
        C8255OooO0o0.OooOOO0(molocoInitStatus, "molocoInitStatus");
        if (molocoInitStatus.getInitialization() == Initialization.SUCCESS) {
            Moloco.getBidToken(this.$appContext, MolocoSamplesKt$MolocoInitializeSample$1$onMolocoInitializationStatus$1.INSTANCE);
        } else {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, MBridgeConstans.DYNAMIC_VIEW_WX_APP, molocoInitStatus.getDescription(), (Throwable) null, false, 12, (Object) null);
        }
    }
}
