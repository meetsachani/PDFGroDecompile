package com.moloco.sdk.internal.publisher.nativead;

import com.moloco.sdk.internal.ortb.model.C6877OooOo0o;
import com.moloco.sdk.internal.publisher.C6893OooOo0;
import com.moloco.sdk.internal.publisher.nativead.model.SJowARcXwM;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", l = {201, 214, 221}, m = "handleAssetsFetching-yxL6bBk")
public final class c$e extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public Object f6326b;
    public Object c;
    public /* synthetic */ Object d;
    public final /* synthetic */ DxDJysLV5r e;
    public int f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$e(DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super c$e> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.e = dxDJysLV5r;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.d = obj;
        this.f |= Integer.MIN_VALUE;
        Object HISPj7KHQ7 = this.e.HISPj7KHQ7((C6877OooOo0o) null, (SJowARcXwM) null, (C6893OooOo0) null, 0, this);
        return HISPj7KHQ7 == CoroutineSingletons.COROUTINE_SUSPENDED ? HISPj7KHQ7 : Result.m4390boximpl(HISPj7KHQ7);
    }
}
