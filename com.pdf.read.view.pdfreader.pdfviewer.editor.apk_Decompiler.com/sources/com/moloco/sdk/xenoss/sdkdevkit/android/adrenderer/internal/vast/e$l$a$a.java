package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.VastAdLoaderImpl$tryLoadVastRenderAd$$inlined$mapNotNull$1$2", f = "VastAdLoader.kt", l = {227, 238, 258}, m = "emit")
public final class e$l$a$a extends ContinuationImpl {
    public /* synthetic */ Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f6614b;
    public Object c;
    public final /* synthetic */ cWbN6pumKk d;
    public Object e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public e$l$a$a(cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
        this.d = cwbn6pumkk;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.a = obj;
        this.f6614b |= Integer.MIN_VALUE;
        return this.d.emit((Object) null, this);
    }
}
