package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.o00oO0o.C3005OooO0oO;
import oOOO0O0O.o00oO0o.C3013OooOOOo;

final class Recomposer$writeObserverOf$1 extends Lambda implements Function1<Object, Unit> {
    final /* synthetic */ C3013OooOOOo $composition;
    final /* synthetic */ C0781OooOO0O $modifiedValues;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Recomposer$writeObserverOf$1(C3013OooOOOo oooOOOo, C0781OooOO0O oooOO0O) {
        super(1);
        this.$composition = oooOOOo;
        this.$modifiedValues = oooOO0O;
    }

    public final void invoke(Object obj) {
        ((C3005OooO0oO) this.$composition).OooOo0O(obj);
        C0781OooOO0O oooOO0O = this.$modifiedValues;
        if (oooOO0O != null) {
            oooOO0O.DxDJysLV5r(obj);
        }
    }
}
