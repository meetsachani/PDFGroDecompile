package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0908OooO;
import oOOO0O0O.OooooO0.C0913OooO0o;
import oOOO0O0O.OooooO0.C0914OooO0o0;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000O0O.Wja3o2vx62;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooO00o implements C0913OooO0o, C0914OooO0o0 {
    private C0908OooO latestScrollScope = OooO0OO.NoOpScrollScope;
    private final o00000O scrollLogic;

    public OooO00o(C3036Oooo0oO oooo0oO) {
        this.scrollLogic = oooo0oO;
    }

    public final Object HISPj7KHQ7(MutatePriority mutatePriority, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        Object HISPj7KHQ7 = ((C0292OooO0Oo) this.scrollLogic.getValue()).DxDJysLV5r().HISPj7KHQ7(mutatePriority, new ScrollDraggableState$drag$2(this, function2, (C9872eyd3OXAZgV<? super ScrollDraggableState$drag$2>) null), eyd3oxazgv);
        return HISPj7KHQ7 == CoroutineSingletons.COROUTINE_SUSPENDED ? HISPj7KHQ7 : Unit.INSTANCE;
    }

    public final void Wja3o2vx62(long j, float f) {
        C0292OooO0Oo oooO0Oo = (C0292OooO0Oo) this.scrollLogic.getValue();
        oooO0Oo.HISPj7KHQ7(this.latestScrollScope, oooO0Oo.OooO0OO(f), new eyd3OXAZgV(j), Wja3o2vx62.Drag);
    }

    public final void eyd3OXAZgV(C0908OooO oooO) {
        C8255OooO0o0.OooOOO0(oooO, "<set-?>");
        this.latestScrollScope = oooO;
    }
}
