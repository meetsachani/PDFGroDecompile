package oOOO0O0O.oOo00Oo0;

import com.ping.comed.collect.ArrayTable;
import oOOO0O0O.oO0OooOO.C8028SJowARcXwM;

public final class OooOO0O extends OooOO0 {
    public final int o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ ArrayTable o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OooOO0O(ArrayTable arrayTable, int i, int i2) {
        super(arrayTable.rowKeyToIndex);
        this.o0000OO0 = i2;
        switch (i2) {
            case 1:
                this.o0000OOO = arrayTable;
                super(arrayTable.columnKeyToIndex);
                this.o0000OO = i;
                return;
            default:
                this.o0000OOO = arrayTable;
                this.o0000OO = i;
                return;
        }
    }

    public final Object OyIbF7L6XB(int i, Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO.set(i, this.o0000OO, obj);
            default:
                return this.o0000OOO.set(this.o0000OO, i, obj);
        }
    }

    public final Object SJowARcXwM(int i) {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OOO.at(i, this.o0000OO);
            default:
                return this.o0000OOO.at(this.o0000OO, i);
        }
    }

    public final String cWbN6pumKk() {
        switch (this.o0000OO0) {
            case 0:
                return C8028SJowARcXwM.o0000o0o;
            default:
                return C8028SJowARcXwM.o0000o0O;
        }
    }
}
