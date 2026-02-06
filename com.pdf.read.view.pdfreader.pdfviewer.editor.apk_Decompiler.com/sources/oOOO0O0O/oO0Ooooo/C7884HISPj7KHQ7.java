package oOOO0O0O.oO0OOoOO;

import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO00OooO.C7398eyd3OXAZgV;
import oOOO0O0O.oOOoOOO0.C9557HISPj7KHQ7;
import oOOO0O0O.oOOoOOO0.C9571OyIbF7L6XB;
import oOOO0O0O.oOOoOOO0.C9572R7N8DF4OVS;
import oOOO0O0O.oOOoOOO0.C9574Wja3o2vx62;

/* renamed from: oOOO0O0O.oO0OOoOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7884HISPj7KHQ7 implements C7398eyd3OXAZgV {
    private final float[] array;
    private final int phase = 0;

    public C7884HISPj7KHQ7(C9557HISPj7KHQ7 hISPj7KHQ7) {
        this.array = hISPj7KHQ7.o00000o0();
    }

    public final C9574Wja3o2vx62 DxDJysLV5r() {
        C9557HISPj7KHQ7 hISPj7KHQ7 = new C9557HISPj7KHQ7();
        C9557HISPj7KHQ7 hISPj7KHQ72 = new C9557HISPj7KHQ7();
        float[] fArr = this.array;
        hISPj7KHQ72.clear();
        for (float r7n8df4ovs : fArr) {
            hISPj7KHQ72.OooOoOO(new C9572R7N8DF4OVS(r7n8df4ovs));
        }
        hISPj7KHQ7.OooOoOO(hISPj7KHQ72);
        hISPj7KHQ7.OooOoOO(C9571OyIbF7L6XB.Oooo00O((long) this.phase));
        return hISPj7KHQ7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PDLineDashPattern{array=");
        sb.append(Arrays.toString(this.array));
        sb.append(", phase=");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.phase, "}");
    }
}
