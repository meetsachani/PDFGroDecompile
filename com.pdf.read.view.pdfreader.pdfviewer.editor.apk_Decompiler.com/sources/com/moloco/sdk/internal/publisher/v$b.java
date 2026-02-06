package com.moloco.sdk.internal.publisher;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.InitializationHandler", f = "InitializationHandler.kt", l = {85}, m = "awaitAdFactory")
public final class v$b extends ContinuationImpl {
    public /* synthetic */ Object a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooOo00 f6354b;
    public int c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public v$b(OooOo00 oooOo00, C9872eyd3OXAZgV<? super v$b> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.f6354b = oooOo00;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.f6354b.eyd3OXAZgV(this);
    }
}
