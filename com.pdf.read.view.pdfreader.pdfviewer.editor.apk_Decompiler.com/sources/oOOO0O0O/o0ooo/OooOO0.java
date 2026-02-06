package oOOO0O0O.o0Ooo;

import com.google.common.collect.ArrayTable;

public final class OooOO0 extends C5287o000oooO {
    public final int o0000OO;
    public final int o0000OO0;
    public final /* synthetic */ ArrayTable o0000OOO;

    public OooOO0(ArrayTable arrayTable, int i) {
        this.o0000OOO = arrayTable;
        this.o0000OO0 = i / arrayTable.columnList.size();
        this.o0000OO = i % arrayTable.columnList.size();
    }

    public final Object getColumnKey() {
        return this.o0000OOO.columnList.get(this.o0000OO);
    }

    public final Object getRowKey() {
        return this.o0000OOO.rowList.get(this.o0000OO0);
    }

    public final Object getValue() {
        return this.o0000OOO.at(this.o0000OO0, this.o0000OO);
    }
}
