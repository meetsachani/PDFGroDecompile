package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OyIbF7L6XB;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;

public final class h$b extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ OyIbF7L6XB a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ C3036Oooo0oO f6710b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h$b(OyIbF7L6XB oyIbF7L6XB, C3036Oooo0oO oooo0oO) {
        super(1);
        this.a = oyIbF7L6XB;
        this.f6710b = oooo0oO;
    }

    public final void a(boolean z) {
        C7031OooOo0o oooOo0o = ((BsUTWEAMAI) this.a).o000O0o;
        Boolean valueOf = Boolean.valueOf(z);
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, valueOf);
        this.f6710b.setValue(Boolean.valueOf(z));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }
}
