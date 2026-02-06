package androidx.compose.runtime.saveable;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3048Ooooo00;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class SaveableStateHolderImpl$SaveableStateProvider$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ Object $key;
    final /* synthetic */ BsUTWEAMAI $tmp0_rcvr;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SaveableStateHolderImpl$SaveableStateProvider$2(BsUTWEAMAI bsUTWEAMAI, Object obj, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$tmp0_rcvr = bsUTWEAMAI;
        this.$key = obj;
        this.$content = function2;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        this.$tmp0_rcvr.HISPj7KHQ7(this.$key, this.$content, cwbn6pumkk, C3048Ooooo00.HISPj7KHQ7(this.$$changed | 1));
    }
}
