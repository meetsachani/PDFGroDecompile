package com.moloco.sdk.internal.publisher.nativead;

import com.moloco.sdk.internal.ortb.model.C6877OooOo0o;
import com.moloco.sdk.internal.publisher.C6893OooOo0;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", l = {187}, m = "handleOrtbParsing-BWLJW6A")
public final class c$h extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6329b;
    public /* synthetic */ Object c;
    public final /* synthetic */ DxDJysLV5r d;
    public int e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$h(DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super c$h> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.d = dxDJysLV5r;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.c = obj;
        this.e |= Integer.MIN_VALUE;
        Object DxDJysLV5r = DxDJysLV5r.DxDJysLV5r(this.d, (String) null, (C6877OooOo0o) null, (C6893OooOo0) null, this);
        return DxDJysLV5r == CoroutineSingletons.COROUTINE_SUSPENDED ? DxDJysLV5r : Result.m4390boximpl(DxDJysLV5r);
    }
}
