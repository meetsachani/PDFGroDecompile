package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.LifecycleAwareAdCountdownButtonKt$LifecycleAwareAdCountdownButton$1$1$invokeSuspend$$inlined$filter$1$2", f = "LifecycleAwareAdCountdownButton.kt", l = {223}, m = "emit")
public final class t$a$c$a$a extends ContinuationImpl {
    public /* synthetic */ Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f6593b;
    public Object c;
    public Object d;
    public final /* synthetic */ C6936OooO0oo e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public t$a$c$a$a(C6936OooO0oo oooO0oo, C9872eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
        this.e = oooO0oo;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.a = obj;
        this.f6593b |= Integer.MIN_VALUE;
        return this.e.emit((Object) null, this);
    }
}
