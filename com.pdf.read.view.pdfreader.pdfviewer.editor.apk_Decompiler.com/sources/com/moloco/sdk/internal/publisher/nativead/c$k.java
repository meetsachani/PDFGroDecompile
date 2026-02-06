package com.moloco.sdk.internal.publisher.nativead;

import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.nativead.NativeAdLoader", f = "NativeAdLoader.kt", l = {298}, m = "prepareAssets-8Mi8wO0")
public final class c$k extends ContinuationImpl {
    public /* synthetic */ Object a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ DxDJysLV5r f6333b;
    public int c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$k(DxDJysLV5r dxDJysLV5r, C9872eyd3OXAZgV<? super c$k> eyd3oxazgv) {
        super(eyd3oxazgv);
        this.f6333b = dxDJysLV5r;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.a = obj;
        this.c |= Integer.MIN_VALUE;
        return this.f6333b.R7N8DF4OVS((List) null, 0, this);
    }
}
