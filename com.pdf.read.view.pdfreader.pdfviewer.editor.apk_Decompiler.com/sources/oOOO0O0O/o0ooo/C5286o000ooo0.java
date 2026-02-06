package oOOO0O0O.o0Ooo;

import java.util.function.BinaryOperator;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Ooo.o000ooo0  reason: case insensitive filesystem */
public final class C5286o000ooo0 extends C5287o000oooO {
    private final Object column;
    private final Object row;
    private Object value;

    public C5286o000ooo0(Object obj, Object obj2, Object obj3) {
        C5505OooOOO0.OoooO0O(obj, "row");
        this.row = obj;
        C5505OooOOO0.OoooO0O(obj2, "column");
        this.column = obj2;
        C5505OooOOO0.OoooO0O(obj3, "value");
        this.value = obj3;
    }

    public final void HISPj7KHQ7(Object obj, BinaryOperator binaryOperator) {
        C5505OooOOO0.OoooO0O(obj, "value");
        Object apply = binaryOperator.apply(this.value, obj);
        C5505OooOOO0.OoooO0O(apply, "mergeFunction.apply");
        this.value = apply;
    }

    public final Object getColumnKey() {
        return this.column;
    }

    public final Object getRowKey() {
        return this.row;
    }

    public final Object getValue() {
        return this.value;
    }
}
