package oOOO0O0O.o000OO;

import androidx.compose.ui.platform.eyd3OXAZgV;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooO {
    private final Map<OooO0o, C1416OooO0oo> previousPointerInputData = new LinkedHashMap();

    public final void HISPj7KHQ7() {
        this.previousPointerInputData.clear();
    }

    public final R7N8DF4OVS Wja3o2vx62(OooOO0 oooOO0, C1419OooOOo oooOOo) {
        boolean z;
        long j;
        long j2;
        C1419OooOOo oooOOo2 = oooOOo;
        C8255OooO0o0.OooOOO0(oooOOo2, "positionCalculator");
        LinkedHashMap linkedHashMap = new LinkedHashMap(oooOO0.Wja3o2vx62().size());
        List Wja3o2vx62 = oooOO0.Wja3o2vx62();
        int size = Wja3o2vx62.size();
        for (int i = 0; i < size; i++) {
            OooOO0O oooOO0O = (OooOO0O) Wja3o2vx62.get(i);
            C1416OooO0oo oooO0oo = this.previousPointerInputData.get(new OooO0o(oooOO0O.eyd3OXAZgV()));
            if (oooO0oo == null) {
                z = false;
                j2 = oooOO0O.OyIbF7L6XB();
                j = oooOO0O.BsUTWEAMAI();
            } else {
                long eyd3OXAZgV = oooO0oo.eyd3OXAZgV();
                j2 = eyd3OXAZgV;
                z = oooO0oo.HISPj7KHQ7();
                j = ((eyd3OXAZgV) oooOOo2).Oooo00o(oooO0oo.Wja3o2vx62());
            }
            linkedHashMap.put(new OooO0o(oooOO0O.eyd3OXAZgV()), new C1415OooO0oO(oooOO0O.eyd3OXAZgV(), oooOO0O.OyIbF7L6XB(), oooOO0O.BsUTWEAMAI(), oooOO0O.HISPj7KHQ7(), j2, j, z, oooOO0O.SJowARcXwM(), oooOO0O.Wja3o2vx62(), oooOO0O.cWbN6pumKk()));
            if (oooOO0O.HISPj7KHQ7()) {
                this.previousPointerInputData.put(new OooO0o(oooOO0O.eyd3OXAZgV()), new C1416OooO0oo(oooOO0O.OyIbF7L6XB(), oooOO0O.SJowARcXwM(), oooOO0O.R7N8DF4OVS(), oooOO0O.HISPj7KHQ7()));
            } else {
                this.previousPointerInputData.remove(new OooO0o(oooOO0O.eyd3OXAZgV()));
            }
        }
        return new R7N8DF4OVS(linkedHashMap, oooOO0);
    }
}
