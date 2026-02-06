package com.vungle.ads.internal;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OoooO.OooOO0O;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.vungle.ads.internal.AdInternal$onSuccess$lambda-10$$inlined$inject$1  reason: invalid class name */
public final class AdInternal$onSuccess$lambda10$$inlined$inject$1 extends Lambda implements Function0<OooOO0O> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AdInternal$onSuccess$lambda10$$inlined$inject$1(Context context) {
        super(0);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oO0OoooO.OooOO0O, java.lang.Object] */
    @NotNull
    public final OooOO0O invoke() {
        return C7846OoooO0O.Companion.getInstance(this.$context).getService(OooOO0O.class);
    }
}
