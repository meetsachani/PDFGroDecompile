package oOOO0O0O.o00O0OOo;

import androidx.media3.common.Wja3o2vx62;
import oOOO0O0O.o00O00o0.o00O0O;
import oOOO0O0O.o0Ooo.C5193Oooo00o;

public final class OyIbF7L6XB implements Comparable {
    private final boolean isDefault;
    private final boolean isWithinRendererCapabilities;

    public OyIbF7L6XB(Wja3o2vx62 wja3o2vx62, int i) {
        this.isDefault = (wja3o2vx62.BsUTWEAMAI & 1) == 0 ? false : true;
        this.isWithinRendererCapabilities = o00O0O.cWbN6pumKk(i, false);
    }

    /* renamed from: HISPj7KHQ7 */
    public final int compareTo(OyIbF7L6XB oyIbF7L6XB) {
        return C5193Oooo00o.OooO00o().cWbN6pumKk(this.isWithinRendererCapabilities, oyIbF7L6XB.isWithinRendererCapabilities).cWbN6pumKk(this.isDefault, oyIbF7L6XB.isDefault).OyIbF7L6XB();
    }
}
