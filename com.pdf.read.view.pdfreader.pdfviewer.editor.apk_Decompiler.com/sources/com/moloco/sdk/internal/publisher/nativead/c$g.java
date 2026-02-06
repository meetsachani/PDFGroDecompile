package com.moloco.sdk.internal.publisher.nativead;

import com.moloco.sdk.acm.SJowARcXwM;
import com.moloco.sdk.internal.publisher.C6893OooOo0;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", l = {155, 171}, m = "handleBidParsing-BWLJW6A")
public final class c$g extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6328b;
    public Object c;
    public /* synthetic */ Object d;
    public final /* synthetic */ DxDJysLV5r e;
    public int f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$g(DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super c$g> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.e = dxDJysLV5r;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        Object Wja3o2vx62 = DxDJysLV5r.Wja3o2vx62(this.e, (SJowARcXwM) null, (String) null, (C6893OooOo0) null, this);
        return Wja3o2vx62 == CoroutineSingletons.COROUTINE_SUSPENDED ? Wja3o2vx62 : Result.m4390boximpl(Wja3o2vx62);
    }
}
