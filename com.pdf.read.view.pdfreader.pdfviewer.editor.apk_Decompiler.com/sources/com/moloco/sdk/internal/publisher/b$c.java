package com.moloco.sdk.internal.publisher;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.AdCreator", f = "AdCreator.kt", l = {391}, m = "awaitAdFactoryWithTimeoutOrNull")
public final class b$c extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6302b;
    public /* synthetic */ Object c;
    public final /* synthetic */ eyd3OXAZgV d;
    public int e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$c(eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super b$c> eyd3oxazgv2) {
        super(eyd3oxazgv2);
        this.d = eyd3oxazgv;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        return eyd3OXAZgV.Wja3o2vx62(this.d, (Function1) null, (s) null, this);
    }
}
