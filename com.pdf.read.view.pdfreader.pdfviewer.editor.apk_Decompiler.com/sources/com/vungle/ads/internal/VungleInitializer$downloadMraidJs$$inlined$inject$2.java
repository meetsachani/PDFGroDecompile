package com.vungle.ads.internal;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO00o.C7406OooO0o0;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import org.jetbrains.annotations.NotNull;

public final class VungleInitializer$downloadMraidJs$$inlined$inject$2 extends Lambda implements Function0<C7406OooO0o0> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VungleInitializer$downloadMraidJs$$inlined$inject$2(Context context) {
        super(0);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oO00o.OooO0o0, java.lang.Object] */
    @NotNull
    public final C7406OooO0o0 invoke() {
        return C7846OoooO0O.Companion.getInstance(this.$context).getService(C7406OooO0o0.class);
    }
}
