package oOOO0O0O.o00o0oOO;

import androidx.work.WorkInfo$State;
import androidx.work.impl.WorkDatabase;
import java.util.LinkedList;
import oOOO0O0O.o00o0Oo.C2814R7N8DF4OVS;
import oOOO0O0O.o00o0Oo.OooO0OO;
import oOOO0O0O.o00o0Oo.OooOOO0;
import oOOO0O0O.o00o0Oo0.C2832OooOO0O;
import oOOO0O0O.o00o0Oo0.C2834OooOOO;
import oOOO0O0O.o00o0oO.C2892HISPj7KHQ7;
import oOOO0O0O.o00o0oO.C2898OooO0o;
import oOOO0O0O.o00o0oO.C2901OooO0oo;
import oOOO0O0O.o00o0oO.C2909eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00o0oOO.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C2916DxDJysLV5r implements Runnable {
    private final C2814R7N8DF4OVS mOperation = new C2814R7N8DF4OVS();

    public static void HISPj7KHQ7(OooOOO0 oooOOO0, String str) {
        WorkDatabase o00Ooo = oooOOO0.o00Ooo();
        C2898OooO0o OooOoo0 = o00Ooo.OooOoo0();
        C2892HISPj7KHQ7 OooOo0o = o00Ooo.OooOo0o();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            C2901OooO0oo oooO0oo = (C2901OooO0oo) OooOoo0;
            WorkInfo$State SJowARcXwM = oooO0oo.SJowARcXwM(str2);
            if (!(SJowARcXwM == WorkInfo$State.SUCCEEDED || SJowARcXwM == WorkInfo$State.FAILED)) {
                oooO0oo.OooOOO0(WorkInfo$State.CANCELLED, str2);
            }
            linkedList.addAll(((C2909eyd3OXAZgV) OooOo0o).HISPj7KHQ7(str2));
        }
        oooOOO0.ooOO().OooO0OO(str);
        for (OooO0OO eyd3OXAZgV : oooOOO0.o00O0O()) {
            eyd3OXAZgV.eyd3OXAZgV(str);
        }
    }

    public final C2814R7N8DF4OVS Wja3o2vx62() {
        return this.mOperation;
    }

    public abstract void eyd3OXAZgV();

    public final void run() {
        try {
            eyd3OXAZgV();
            this.mOperation.HISPj7KHQ7(C2834OooOOO.HISPj7KHQ7);
        } catch (Throwable th) {
            this.mOperation.HISPj7KHQ7(new C2832OooOO0O(th));
        }
    }
}
