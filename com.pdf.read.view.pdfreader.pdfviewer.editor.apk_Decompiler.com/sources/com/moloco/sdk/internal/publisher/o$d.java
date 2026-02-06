package com.moloco.sdk.internal.publisher;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.BidLoader", f = "BidLoader.kt", l = {58}, m = "processBidResponse$moloco_sdk_release")
public final class o$d extends ContinuationImpl {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6347b;
    public final /* synthetic */ OooOOO c;
    public int d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o$d(OooOOO oooOOO, C9872eyd3OXAZgV<? super o$d> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.c = oooOOO;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.f6347b = obj;
        this.d |= Integer.MIN_VALUE;
        return this.c.Wja3o2vx62((String) null, this);
    }
}
