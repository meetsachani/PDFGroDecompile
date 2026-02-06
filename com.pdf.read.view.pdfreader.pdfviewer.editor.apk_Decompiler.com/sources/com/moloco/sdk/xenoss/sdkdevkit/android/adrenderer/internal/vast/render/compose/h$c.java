package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.BsUTWEAMAI;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.cWbN6pumKk;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOoO0.o0ooOOo;

public final class h$c extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ OyIbF7L6XB a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h$c(OyIbF7L6XB oyIbF7L6XB) {
        super(1);
        this.a = oyIbF7L6XB;
    }

    public final void a(boolean z) {
        if (z) {
            cWbN6pumKk cwbn6pumkk = ((BsUTWEAMAI) this.a).o000Oo0;
            if (Integer.compareUnsigned(cwbn6pumkk.o0000Oo0, 0) > 0) {
                cwbn6pumkk.HISPj7KHQ7(((long) cwbn6pumkk.o0000Oo0) & 4294967295L);
                return;
            }
            return;
        }
        cWbN6pumKk cwbn6pumkk2 = ((BsUTWEAMAI) this.a).o000Oo0;
        cwbn6pumkk2.getClass();
        MolocoLogger.info$default(MolocoLogger.INSTANCE, "LinearGoNextActionImpl", "Canceling timer", (Throwable) null, false, 12, (Object) null);
        o0ooOOo o0ooooo = cwbn6pumkk2.o0000OOo;
        if (o0ooooo != null) {
            o0ooooo.Wja3o2vx62((CancellationException) null);
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }
}
