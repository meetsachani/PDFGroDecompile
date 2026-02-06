package oOOO0O0O.o000OO;

import android.view.MotionEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class R7N8DF4OVS {
    private final Map<OooO0o, C1415OooO0oO> changes;
    private final OooOO0 pointerInputEvent;
    private boolean suppressMovementConsumption;

    public R7N8DF4OVS(LinkedHashMap linkedHashMap, OooOO0 oooOO0) {
        this.changes = linkedHashMap;
        this.pointerInputEvent = oooOO0;
    }

    public final void BsUTWEAMAI(boolean z) {
        this.suppressMovementConsumption = z;
    }

    public final boolean DxDJysLV5r(long j) {
        Object obj;
        List Wja3o2vx62 = this.pointerInputEvent.Wja3o2vx62();
        int size = Wja3o2vx62.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = Wja3o2vx62.get(i);
            if (OooO0o.HISPj7KHQ7(((OooOO0O) obj).eyd3OXAZgV(), j)) {
                break;
            }
            i++;
        }
        OooOO0O oooOO0O = (OooOO0O) obj;
        if (oooOO0O != null) {
            return oooOO0O.DxDJysLV5r();
        }
        return false;
    }

    public final Map HISPj7KHQ7() {
        return this.changes;
    }

    public final MotionEvent Wja3o2vx62() {
        return this.pointerInputEvent.HISPj7KHQ7();
    }

    public final boolean eyd3OXAZgV() {
        return this.suppressMovementConsumption;
    }
}
