package oOOO0O0O.o000000;

import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class cWbN6pumKk implements BsUTWEAMAI {
    public final /* synthetic */ Function2 HISPj7KHQ7;

    public /* synthetic */ cWbN6pumKk(Function2 function2) {
        this.HISPj7KHQ7 = function2;
    }

    public final void dispose() {
        Function2 function2 = this.HISPj7KHQ7;
        synchronized (eyd3OXAZgV.OooOOO()) {
            Iterable Wja3o2vx62 = eyd3OXAZgV.applyObservers;
            C8255OooO0o0.OooOOO0(Wja3o2vx62, "<this>");
            ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(Wja3o2vx62, 10));
            boolean z = false;
            for (Object next : Wja3o2vx62) {
                boolean z2 = true;
                if (!z && C8255OooO0o0.OooO0o(next, function2)) {
                    z = true;
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(next);
                }
            }
            eyd3OXAZgV.applyObservers = arrayList;
            Unit unit = Unit.INSTANCE;
        }
    }
}
