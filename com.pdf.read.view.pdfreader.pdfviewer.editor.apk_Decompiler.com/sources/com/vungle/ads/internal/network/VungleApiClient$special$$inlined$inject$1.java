package com.vungle.ads.internal.network;

import android.content.Context;
import com.vungle.ads.internal.signals.SignalManager;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import org.jetbrains.annotations.NotNull;

public final class VungleApiClient$special$$inlined$inject$1 extends Lambda implements Function0<SignalManager> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VungleApiClient$special$$inlined$inject$1(Context context) {
        super(0);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [com.vungle.ads.internal.signals.SignalManager, java.lang.Object] */
    @NotNull
    public final SignalManager invoke() {
        return C7846OoooO0O.Companion.getInstance(this.$context).getService(SignalManager.class);
    }
}
