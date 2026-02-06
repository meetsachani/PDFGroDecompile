package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0909OooO00o;
import oOOO0O0O.OooooO0.C0910OooO0O0;
import oOOO0O0O.OooooO0.C0913OooO0o;
import oOOO0O0O.OooooO0.C0914OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class SJowARcXwM implements C0913OooO0o, C0914OooO0o0 {
    private C0909OooO00o latestConsumptionScope;
    private final C0910OooO0O0 origin;

    public SJowARcXwM(C0910OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "origin");
        this.origin = oooO0O0;
    }

    public final Object HISPj7KHQ7(MutatePriority mutatePriority, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        Object HISPj7KHQ7 = this.origin.HISPj7KHQ7(mutatePriority, new IgnorePointerDraggableState$drag$2(this, function2, (C9872eyd3OXAZgV<? super IgnorePointerDraggableState$drag$2>) null), eyd3oxazgv);
        return HISPj7KHQ7 == CoroutineSingletons.COROUTINE_SUSPENDED ? HISPj7KHQ7 : Unit.INSTANCE;
    }

    public final void Wja3o2vx62(long j, float f) {
        C0909OooO00o oooO00o = this.latestConsumptionScope;
        if (oooO00o != null) {
            oooO00o.HISPj7KHQ7(f);
        }
    }

    public final void eyd3OXAZgV(C0909OooO00o oooO00o) {
        this.latestConsumptionScope = oooO00o;
    }
}
