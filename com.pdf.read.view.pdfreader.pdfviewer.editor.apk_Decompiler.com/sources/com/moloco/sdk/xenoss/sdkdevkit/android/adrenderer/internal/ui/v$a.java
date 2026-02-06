package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class v$a extends Lambda implements Function1<eyd3OXAZgV, Unit> {
    public final /* synthetic */ Function1<eyd3OXAZgV, Unit> a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C3036Oooo0oO f6596b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public v$a(Function1<? super eyd3OXAZgV, Unit> function1, C3036Oooo0oO oooo0oO) {
        super(1);
        this.a = function1;
        this.f6596b = oooo0oO;
    }

    public final void a(@NotNull eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "it");
        this.f6596b.setValue(eyd3oxazgv);
        this.a.invoke(eyd3oxazgv);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((eyd3OXAZgV) obj);
        return Unit.INSTANCE;
    }
}
