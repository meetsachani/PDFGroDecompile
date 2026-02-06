package oOOO0O0O.o0ooO0OO;

import java.util.HashMap;
import java.util.Map;

public final class o00oO0O {
    public final int HISPj7KHQ7;
    public final float Wja3o2vx62;
    private final Map<Integer, Float> correctedHeightsForLastRow;
    public final float eyd3OXAZgV;

    public o00oO0O(int i, float f, float f2, HashMap hashMap) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = f;
        this.eyd3OXAZgV = f2;
        this.correctedHeightsForLastRow = hashMap;
    }

    public final void HISPj7KHQ7(C6771o0ooOO0 o0oooo0, int i) {
        oo000o OooO0oO = o0oooo0.OooO0oO(i);
        Float f = this.correctedHeightsForLastRow.get(Integer.valueOf(i));
        if (f != null) {
            OooO0oO.o0000Oo0 = f.floatValue();
            OooO0oO.o0000Oo = true;
        }
    }
}
