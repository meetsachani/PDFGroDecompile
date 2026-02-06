package androidx.compose.material;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.SwipeableState$special$$inlined$filter$1$2", f = "Swipeable.kt", l = {224}, m = "emit")
public final class SwipeableState$special$$inlined$filter$1$2$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C0322Oooo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SwipeableState$special$$inlined$filter$1$2$1(C0322Oooo oooo, C9872eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
        this.this$0 = oooo;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((Object) null, this);
    }
}
