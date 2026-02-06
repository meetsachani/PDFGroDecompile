package com.moloco.sdk.acm.db;

import androidx.room.BsUTWEAMAI;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00Ooo0o.C2624OooO00o;
import oOOO0O0O.o0ooooo.C7143HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class cWbN6pumKk implements Callable {
    public final /* synthetic */ List o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ cWbN6pumKk(Object obj, List list, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = list;
    }

    public final Object call() {
        switch (this.o0000OO0) {
            case 0:
                StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O("DELETE FROM events WHERE id IN (");
                List<Long> list = this.o0000OO;
                C8253OooO0Oo.OooO0o(list.size(), OooOO0O);
                OooOO0O.append(")");
                String sb = OooOO0O.toString();
                SJowARcXwM sJowARcXwM = (SJowARcXwM) this.o0000OOO;
                C2624OooO00o cWbN6pumKk = sJowARcXwM.HISPj7KHQ7.cWbN6pumKk(sb);
                int i = 1;
                for (Long longValue : list) {
                    cWbN6pumKk.ooOO(i, longValue.longValue());
                    i++;
                }
                BsUTWEAMAI bsUTWEAMAI = sJowARcXwM.HISPj7KHQ7;
                bsUTWEAMAI.R7N8DF4OVS();
                try {
                    cWbN6pumKk.OooO();
                    bsUTWEAMAI.OooOo0();
                    return Unit.INSTANCE;
                } finally {
                    bsUTWEAMAI.OooO00o();
                }
            default:
                StringBuilder OooOO0O2 = C2371HISPj7KHQ7.OooOO0O("Delete from all_documents WHERE id IN(");
                List<Long> list2 = this.o0000OO;
                C8253OooO0Oo.OooO0o(list2.size(), OooOO0O2);
                OooOO0O2.append(")");
                String sb2 = OooOO0O2.toString();
                C7143HISPj7KHQ7 hISPj7KHQ7 = (C7143HISPj7KHQ7) this.o0000OOO;
                C2624OooO00o cWbN6pumKk2 = hISPj7KHQ7.__db.cWbN6pumKk(sb2);
                int i2 = 1;
                for (Long longValue2 : list2) {
                    cWbN6pumKk2.ooOO(i2, longValue2.longValue());
                    i2++;
                }
                hISPj7KHQ7.__db.R7N8DF4OVS();
                try {
                    cWbN6pumKk2.OooO();
                    hISPj7KHQ7.__db.OooOo0();
                    return Unit.INSTANCE;
                } finally {
                    hISPj7KHQ7.__db.OooO00o();
                }
        }
    }
}
