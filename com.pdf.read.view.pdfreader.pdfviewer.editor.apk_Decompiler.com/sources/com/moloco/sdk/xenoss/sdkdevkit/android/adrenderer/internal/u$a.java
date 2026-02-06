package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.errors.d;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final /* synthetic */ class u$a extends FunctionReferenceImpl implements Function1<d, Unit> {
    public u$a(Object obj) {
        super(1, obj, OooOo00.class, "onError", "onError(Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/errors/MraidAdError;)V", 0);
    }

    public final void a(@NotNull d dVar) {
        C8255OooO0o0.OooOOO0(dVar, "p0");
        OooOo00 oooOo00 = (OooOo00) this.receiver;
        if (oooOo00.o0000o) {
            R7N8DF4OVS r7n8df4ovs = oooOo00.o0000o0o;
            if (r7n8df4ovs != null) {
                r7n8df4ovs.HISPj7KHQ7(Wja3o2vx62.OooO0o(dVar));
                return;
            }
            return;
        }
        eyd3OXAZgV eyd3oxazgv = oooOo00.o0000o0O;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.HISPj7KHQ7(Wja3o2vx62.OooO0o(dVar));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        a((d) obj);
        return Unit.INSTANCE;
    }
}
