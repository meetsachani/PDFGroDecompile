package com.vungle.ads.internal;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OooOo.C8033Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

public final class ConfigManager$updateConfigExtension$$inlined$inject$1 extends Lambda implements Function0<C8033Wja3o2vx62> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConfigManager$updateConfigExtension$$inlined$inject$1(Context context) {
        super(0);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oO0OooOo.Wja3o2vx62, java.lang.Object] */
    @NotNull
    public final C8033Wja3o2vx62 invoke() {
        return C7846OoooO0O.Companion.getInstance(this.$context).getService(C8033Wja3o2vx62.class);
    }
}
