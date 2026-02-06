package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.mraid.MraidFullscreenContentControllerImpl$special$$inlined$mapNotNull$1$2", f = "MraidFullscreenContentControllerImpl.kt", l = {225}, m = "emit")
public final class k$c$a$a extends ContinuationImpl {
    public /* synthetic */ Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f6499b;
    public Object c;
    public final /* synthetic */ SJowARcXwM d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$c$a$a(SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
        this.d = sJowARcXwM;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.a = obj;
        this.f6499b |= Integer.MIN_VALUE;
        return this.d.emit((Object) null, this);
    }
}
