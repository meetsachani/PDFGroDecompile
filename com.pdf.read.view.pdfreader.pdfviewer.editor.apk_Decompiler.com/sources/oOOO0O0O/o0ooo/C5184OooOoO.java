package oOOO0O0O.o0Ooo;

import com.google.common.collect.ImmutableSortedMultiset;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* renamed from: oOOO0O0O.o0Ooo.OooOoO  reason: case insensitive filesystem */
public final /* synthetic */ class C5184OooOoO implements BiConsumer {
    public final /* synthetic */ Function o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ ToIntFunction o0000OOO;

    public /* synthetic */ C5184OooOoO(Function function, ToIntFunction toIntFunction, int i) {
        this.o0000OO0 = i;
        this.o0000OO = function;
        this.o0000OOO = toIntFunction;
    }

    public final void accept(Object obj, Object obj2) {
        switch (this.o0000OO0) {
            case 0:
                Object apply = this.o0000OO.apply(obj2);
                apply.getClass();
                ((o000OOO) obj).add(apply, this.o0000OOO.applyAsInt(obj2));
                return;
            default:
                ImmutableSortedMultiset.mapAndAdd(obj2, (o000OOO) obj, this.o0000OO, this.o0000OOO);
                return;
        }
    }
}
