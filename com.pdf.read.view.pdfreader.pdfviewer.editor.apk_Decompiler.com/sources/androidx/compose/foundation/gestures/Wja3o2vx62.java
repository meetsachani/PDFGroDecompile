package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OooO0O0;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0909OooO00o;
import oOOO0O0O.OooooO0.C0910OooO0O0;
import oOOO0O0O.OooooO0.C0927eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class Wja3o2vx62 implements C0910OooO0O0 {
    /* access modifiers changed from: private */
    public final C0909OooO00o dragScope = new C0927eyd3OXAZgV(this, 0);
    private final Function1<Float, Unit> onDelta;
    /* access modifiers changed from: private */
    public final OooO0O0 scrollMutex = new OooO0O0();

    public Wja3o2vx62(Function1 function1) {
        this.onDelta = function1;
    }

    public final Function1 BsUTWEAMAI() {
        return this.onDelta;
    }

    public final Object HISPj7KHQ7(MutatePriority mutatePriority, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        Object OooOo0O = C6887OooO0oo.OooOo0O(new DefaultDraggableState$drag$2(this, mutatePriority, function2, (C9872eyd3OXAZgV<? super DefaultDraggableState$drag$2>) null), eyd3oxazgv);
        return OooOo0O == CoroutineSingletons.COROUTINE_SUSPENDED ? OooOo0O : Unit.INSTANCE;
    }

    public final void Wja3o2vx62(float f) {
        this.onDelta.invoke(Float.valueOf(f));
    }
}
