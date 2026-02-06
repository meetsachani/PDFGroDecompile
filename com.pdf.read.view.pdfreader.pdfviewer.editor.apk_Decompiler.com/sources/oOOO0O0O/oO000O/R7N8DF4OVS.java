package oOOO0O0O.oo000o;

import androidx.compose.material.ripple.HISPj7KHQ7;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS {
    private final Map<cWbN6pumKk, HISPj7KHQ7> hostToIndicationMap = new LinkedHashMap();
    private final Map<HISPj7KHQ7, cWbN6pumKk> indicationToHostMap = new LinkedHashMap();

    public final void DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7, cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "indicationInstance");
        this.indicationToHostMap.put(hISPj7KHQ7, cwbn6pumkk);
        this.hostToIndicationMap.put(cwbn6pumkk, hISPj7KHQ7);
    }

    public final HISPj7KHQ7 HISPj7KHQ7(cWbN6pumKk cwbn6pumkk) {
        C8255OooO0o0.OooOOO0(cwbn6pumkk, "rippleHostView");
        return this.hostToIndicationMap.get(cwbn6pumkk);
    }

    public final cWbN6pumKk Wja3o2vx62(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "indicationInstance");
        return this.indicationToHostMap.get(hISPj7KHQ7);
    }

    public final void eyd3OXAZgV(HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "indicationInstance");
        cWbN6pumKk cwbn6pumkk = this.indicationToHostMap.get(hISPj7KHQ7);
        if (cwbn6pumkk != null) {
            HISPj7KHQ7 remove = this.hostToIndicationMap.remove(cwbn6pumkk);
        }
        this.indicationToHostMap.remove(hISPj7KHQ7);
    }
}
