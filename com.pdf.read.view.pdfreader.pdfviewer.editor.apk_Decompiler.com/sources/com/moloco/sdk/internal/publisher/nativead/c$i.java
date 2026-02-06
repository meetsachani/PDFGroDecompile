package com.moloco.sdk.internal.publisher.nativead;

import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.publisher.OooO0O0;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", l = {103}, m = "load-BWLJW6A")
public final class c$i extends ContinuationImpl {
    public /* synthetic */ Object a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DxDJysLV5r f6330b;
    public int c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$i(DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super c$i> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.f6330b = dxDJysLV5r;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        Object cWbN6pumKk = this.f6330b.cWbN6pumKk((String) null, (SJowARcXwM) null, (OooO0O0) null, this);
        return cWbN6pumKk == CoroutineSingletons.COROUTINE_SUSPENDED ? cWbN6pumKk : Result.m4390boximpl(cWbN6pumKk);
    }
}
