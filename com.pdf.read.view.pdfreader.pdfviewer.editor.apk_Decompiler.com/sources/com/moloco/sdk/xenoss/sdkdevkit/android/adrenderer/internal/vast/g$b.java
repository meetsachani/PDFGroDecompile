package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class g$b extends Lambda implements Function1<Pair<? extends Boolean, ? extends Boolean>, Unit> {
    public final /* synthetic */ Ref$IntRef a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Ref$IntRef f6622b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g$b(Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2) {
        super(1);
        this.a = ref$IntRef;
        this.f6622b = ref$IntRef2;
    }

    public final void a(@NotNull Pair<Boolean, Boolean> pair) {
        C8255OooO0o0.OooOOO0(pair, "<name for destructuring parameter 0>");
        boolean booleanValue = pair.component1().booleanValue();
        boolean booleanValue2 = pair.component2().booleanValue();
        if (booleanValue) {
            this.a.element++;
        }
        if (booleanValue2) {
            this.f6622b.element++;
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((Pair) obj);
        return Unit.INSTANCE;
    }
}
