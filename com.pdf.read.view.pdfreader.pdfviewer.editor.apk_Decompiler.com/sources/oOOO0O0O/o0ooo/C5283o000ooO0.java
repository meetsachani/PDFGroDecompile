package oOOO0O0O.o0Ooo;

import com.google.common.collect.HashBasedTable;
import java.util.Iterator;
import java.util.function.BinaryOperator;

/* renamed from: oOOO0O0O.o0Ooo.o000ooO0  reason: case insensitive filesystem */
public final /* synthetic */ class C5283o000ooO0 implements BinaryOperator {
    public final /* synthetic */ BinaryOperator HISPj7KHQ7;

    public /* synthetic */ C5283o000ooO0(BinaryOperator binaryOperator) {
        this.HISPj7KHQ7 = binaryOperator;
    }

    public final Object apply(Object obj, Object obj2) {
        C5284o000ooOO o000oooo = (C5284o000ooOO) obj;
        o000oooo.getClass();
        Iterator it2 = ((C5284o000ooOO) obj2).HISPj7KHQ7.iterator();
        while (it2.hasNext()) {
            C5286o000ooo0 o000ooo0 = (C5286o000ooo0) it2.next();
            Object rowKey = o000ooo0.getRowKey();
            Object columnKey = o000ooo0.getColumnKey();
            Object value = o000ooo0.getValue();
            HashBasedTable hashBasedTable = o000oooo.Wja3o2vx62;
            C5286o000ooo0 o000ooo02 = (C5286o000ooo0) hashBasedTable.get(rowKey, columnKey);
            if (o000ooo02 == null) {
                C5286o000ooo0 o000ooo03 = new C5286o000ooo0(rowKey, columnKey, value);
                o000oooo.HISPj7KHQ7.add(o000ooo03);
                hashBasedTable.put(rowKey, columnKey, o000ooo03);
            } else {
                o000ooo02.HISPj7KHQ7(value, this.HISPj7KHQ7);
            }
        }
        return o000oooo;
    }
}
