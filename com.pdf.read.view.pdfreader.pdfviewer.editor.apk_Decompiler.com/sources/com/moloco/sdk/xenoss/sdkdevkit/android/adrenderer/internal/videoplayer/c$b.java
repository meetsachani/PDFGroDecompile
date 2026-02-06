package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.OooOOO0;
import org.jetbrains.annotations.Nullable;

public final class c$b extends Lambda implements Function1<Throwable, Unit> {
    public final /* synthetic */ OooOOO0 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BsUTWEAMAI f6782b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$b(OooOOO0 oooOOO0, BsUTWEAMAI bsUTWEAMAI) {
        super(1);
        this.a = oooOOO0;
        this.f6782b = bsUTWEAMAI;
    }

    public final void a(@Nullable Throwable th) {
        ((C4159OooOo0o) this.a).o00000(this.f6782b);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Throwable) obj);
        return Unit.INSTANCE;
    }
}
