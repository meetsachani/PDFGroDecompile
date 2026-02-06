package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.theme.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import org.jetbrains.annotations.Nullable;

public final class k$c extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    public final /* synthetic */ int a;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public k$c(int i) {
        super(2);
        this.a = i;
    }

    public final void a(@Nullable C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2 = this.a | 1;
        float f = SJowARcXwM.HISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-838285503);
        if (i2 != 0 || !dxDJysLV5r.OoooO0()) {
            eyd3OXAZgV.HISPj7KHQ7(false, DxDJysLV5r.HISPj7KHQ7, dxDJysLV5r, 48, 1);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new k$c(i2));
        }
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        a((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }
}
