package com.vungle.ads.internal.load;

import android.content.Context;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oOo00oO0.C9903SJowARcXwM;
import org.jetbrains.annotations.NotNull;

/* renamed from: com.vungle.ads.internal.load.BaseAdLoader$onAdReady$lambda-3$$inlined$inject$1  reason: invalid class name */
public final class BaseAdLoader$onAdReady$lambda3$$inlined$inject$1 extends Lambda implements Function0<C9903SJowARcXwM> {
    final /* synthetic */ Context $context;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BaseAdLoader$onAdReady$lambda3$$inlined$inject$1(Context context) {
        super(0);
        this.$context = context;
    }

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.oOo00oO0.SJowARcXwM, java.lang.Object] */
    @NotNull
    public final C9903SJowARcXwM invoke() {
        return C7846OoooO0O.Companion.getInstance(this.$context).getService(C9903SJowARcXwM.class);
    }
}
