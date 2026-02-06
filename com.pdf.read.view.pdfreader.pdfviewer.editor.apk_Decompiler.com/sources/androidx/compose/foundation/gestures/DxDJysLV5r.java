package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OooO0O0;
import androidx.compose.runtime.BsUTWEAMAI;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0906DxDJysLV5r;
import oOOO0O0O.OooooO0.C0908OooO;
import oOOO0O0O.OooooO0.C0918OooOO0O;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class DxDJysLV5r implements C0918OooOO0O {
    /* access modifiers changed from: private */
    public final C3036Oooo0oO isScrollingState = BsUTWEAMAI.cWbN6pumKk(Boolean.FALSE, C3031Oooo00o.o0000Oo);
    private final Function1<Float, Float> onDelta;
    /* access modifiers changed from: private */
    public final OooO0O0 scrollMutex = new OooO0O0();
    /* access modifiers changed from: private */
    public final C0908OooO scrollScope = new C0906DxDJysLV5r(this);

    public DxDJysLV5r(Function1 function1) {
        this.onDelta = function1;
    }

    public final Object HISPj7KHQ7(MutatePriority mutatePriority, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooOo0O = C6887OooO0oo.OooOo0O(new DefaultScrollableState$scroll$2(this, mutatePriority, function2, (C9872eyd3OXAZgV<? super DefaultScrollableState$scroll$2>) null), eyd3oxazgv);
        return OooOo0O == CoroutineSingletons.COROUTINE_SUSPENDED ? OooOo0O : Unit.INSTANCE;
    }

    public final float Wja3o2vx62(float f) {
        return this.onDelta.invoke(Float.valueOf(f)).floatValue();
    }

    public final Function1 cWbN6pumKk() {
        return this.onDelta;
    }

    public final boolean eyd3OXAZgV() {
        return ((Boolean) this.isScrollingState.getValue()).booleanValue();
    }
}
