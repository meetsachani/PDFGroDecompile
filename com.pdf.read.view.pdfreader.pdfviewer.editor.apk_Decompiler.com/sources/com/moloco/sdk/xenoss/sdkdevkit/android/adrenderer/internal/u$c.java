package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

public final /* synthetic */ class u$c extends FunctionReferenceImpl implements Function0<Unit> {
    public u$c(Object obj) {
        super(0, obj, OooOo00.class, "destroy", "destroy()V", 0);
    }

    public final void a() {
        ((OooOo00) this.receiver).destroy();
    }

    public /* bridge */ /* synthetic */ Object invoke() {
        a();
        return Unit.INSTANCE;
    }
}
