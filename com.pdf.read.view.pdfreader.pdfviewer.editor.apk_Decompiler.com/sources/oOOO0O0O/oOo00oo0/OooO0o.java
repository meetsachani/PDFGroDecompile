package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.ArrayTable;

public final class OooO0o extends C9844o000Oo00 {
    public final int o0000OO;
    public final int o0000OO0;
    public final /* synthetic */ C9769OooO0oO o0000OOO;

    public OooO0o(C9769OooO0oO oooO0oO, int i) {
        this.o0000OOO = oooO0oO;
        this.o0000OO = i / ((ArrayTable) oooO0oO.o0000OO).columnList.size();
        this.o0000OO0 = i % ((ArrayTable) oooO0oO.o0000OO).columnList.size();
    }

    public final Object getColumnKey() {
        return ((ArrayTable) this.o0000OOO.o0000OO).columnList.get(this.o0000OO0);
    }

    public final Object getRowKey() {
        return ((ArrayTable) this.o0000OOO.o0000OO).rowList.get(this.o0000OO);
    }

    public final Object getValue() {
        return ((ArrayTable) this.o0000OOO.o0000OO).at(this.o0000OO, this.o0000OO0);
    }
}
