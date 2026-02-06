package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import androidx.compose.animation.core.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o0000Ooo.C1284OyIbF7L6XB;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;
import org.jetbrains.annotations.NotNull;

public final class m$c extends Lambda implements Function1<C1286SJowARcXwM, Unit> {
    public final /* synthetic */ HISPj7KHQ7 a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ float f6725b;
    public final /* synthetic */ long c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m$c(HISPj7KHQ7 hISPj7KHQ7, float f, long j) {
        super(1);
        this.a = hISPj7KHQ7;
        this.f6725b = f;
        this.c = j;
    }

    public final void a(@NotNull C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "$this$drawBehind");
        long SJowARcXwM = oOOO0O0O.o00O00O.HISPj7KHQ7.SJowARcXwM(R7N8DF4OVS.cWbN6pumKk(sJowARcXwM.SJowARcXwM()) * ((Number) this.a.OooO00o()).floatValue(), R7N8DF4OVS.BsUTWEAMAI(sJowARcXwM.SJowARcXwM()));
        float f = this.f6725b;
        C1286SJowARcXwM sJowARcXwM2 = sJowARcXwM;
        C1286SJowARcXwM.OooOo0O(sJowARcXwM2, this.c, 0, SJowARcXwM, C9591OooOO0o.HISPj7KHQ7(f, f), (C1284OyIbF7L6XB) null, 242);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((C1286SJowARcXwM) obj);
        return Unit.INSTANCE;
    }
}
