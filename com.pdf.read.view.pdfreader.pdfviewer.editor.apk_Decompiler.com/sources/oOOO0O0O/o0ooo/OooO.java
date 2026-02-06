package oOOO0O0O.o0Ooo;

import com.google.common.collect.ArrayTable;

public final class OooO extends C5171HISPj7KHQ7 {
    public final /* synthetic */ ArrayTable o0000OO;
    public final /* synthetic */ int o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooO(ArrayTable arrayTable, int i, int i2) {
        super(i, 0);
        this.o0000OO0 = i2;
        this.o0000OO = arrayTable;
    }

    public final Object HISPj7KHQ7(int i) {
        switch (this.o0000OO0) {
            case 0:
                return this.o0000OO.getCell(i);
            default:
                return this.o0000OO.getValue(i);
        }
    }
}
