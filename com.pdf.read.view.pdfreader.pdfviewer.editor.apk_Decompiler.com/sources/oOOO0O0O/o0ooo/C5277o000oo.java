package oOOO0O0O.o0Ooo;

import com.google.common.collect.HashBasedTable;
import java.util.function.BiConsumer;
import java.util.function.BinaryOperator;
import java.util.function.Function;

/* renamed from: oOOO0O0O.o0Ooo.o000oo  reason: case insensitive filesystem */
public final /* synthetic */ class C5277o000oo implements BiConsumer {
    public final /* synthetic */ Function o0000OO;
    public final /* synthetic */ Function o0000OO0;
    public final /* synthetic */ Function o0000OOO;
    public final /* synthetic */ BinaryOperator o0000OOo;

    public /* synthetic */ C5277o000oo(Function function, Function function2, Function function3, BinaryOperator binaryOperator) {
        this.o0000OO0 = function;
        this.o0000OO = function2;
        this.o0000OOO = function3;
        this.o0000OOo = binaryOperator;
    }

    public final void accept(Object obj, Object obj2) {
        C5284o000ooOO o000oooo = (C5284o000ooOO) obj;
        Object apply = this.o0000OO0.apply(obj2);
        Object apply2 = this.o0000OO.apply(obj2);
        Object apply3 = this.o0000OOO.apply(obj2);
        HashBasedTable hashBasedTable = o000oooo.Wja3o2vx62;
        C5286o000ooo0 o000ooo0 = (C5286o000ooo0) hashBasedTable.get(apply, apply2);
        if (o000ooo0 == null) {
            C5286o000ooo0 o000ooo02 = new C5286o000ooo0(apply, apply2, apply3);
            o000oooo.HISPj7KHQ7.add(o000ooo02);
            hashBasedTable.put(apply, apply2, o000ooo02);
            return;
        }
        o000ooo0.HISPj7KHQ7(apply3, this.o0000OOo);
    }
}
