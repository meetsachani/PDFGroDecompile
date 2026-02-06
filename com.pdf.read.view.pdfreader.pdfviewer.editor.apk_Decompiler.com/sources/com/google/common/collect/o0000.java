package com.google.common.collect;

import java.util.Map;
import oOOO0O0O.o0Ooo0oO.C5368OooO0o;

public final class o0000 implements C5368OooO0o {
    public final /* synthetic */ Synchronized$SynchronizedTable o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ o0000(Synchronized$SynchronizedTable synchronized$SynchronizedTable, int i) {
        this.o0000OO0 = i;
        this.o0000OO = synchronized$SynchronizedTable;
    }

    public final Object apply(Object obj) {
        switch (this.o0000OO0) {
            case 0:
                return new Synchronized$SynchronizedMap((Map) obj, this.o0000OO.mutex);
            default:
                return new Synchronized$SynchronizedMap((Map) obj, this.o0000OO.mutex);
        }
    }
}
