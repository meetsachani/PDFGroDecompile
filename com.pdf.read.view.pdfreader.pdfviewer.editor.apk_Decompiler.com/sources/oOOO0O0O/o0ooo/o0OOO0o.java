package oOOO0O0O.o0Ooo;

import com.google.common.collect.ImmutableSortedMultiset;
import java.util.Comparator;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class o0OOO0o implements Function {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Object Wja3o2vx62;

    public /* synthetic */ o0OOO0o(Object obj, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = obj;
    }

    public final Object apply(Object obj) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return ImmutableSortedMultiset.copyOfSortedEntries((Comparator) this.Wja3o2vx62, ((o000OOO) obj).entrySet());
            default:
                Function1 function1 = (Function1) this.Wja3o2vx62;
                C8255OooO0o0.OooOOO0(function1, "$tmp0");
                return function1.invoke(obj);
        }
    }
}
