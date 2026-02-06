package oOOO0O0O.o0OOoOOO;

import java.util.ArrayList;
import java.util.Arrays;
import oOOO0O0O.o00OO0O.eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OOoOOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4385HISPj7KHQ7 extends eyd3OXAZgV {
    public final ArrayList BsUTWEAMAI = new ArrayList();
    public final ArrayList DxDJysLV5r = new ArrayList();
    public final long eyd3OXAZgV;

    public C4385HISPj7KHQ7(int i, long j) {
        super(i, 1);
        this.eyd3OXAZgV = j;
    }

    public final C4385HISPj7KHQ7 BsUTWEAMAI(int i) {
        ArrayList arrayList = this.BsUTWEAMAI;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C4385HISPj7KHQ7 hISPj7KHQ7 = (C4385HISPj7KHQ7) arrayList.get(i2);
            if (hISPj7KHQ7.Wja3o2vx62 == i) {
                return hISPj7KHQ7;
            }
        }
        return null;
    }

    public final C4404Wja3o2vx62 R7N8DF4OVS(int i) {
        ArrayList arrayList = this.DxDJysLV5r;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C4404Wja3o2vx62 wja3o2vx62 = (C4404Wja3o2vx62) arrayList.get(i2);
            if (wja3o2vx62.Wja3o2vx62 == i) {
                return wja3o2vx62;
            }
        }
        return null;
    }

    public final String toString() {
        return eyd3OXAZgV.Wja3o2vx62(this.Wja3o2vx62) + " leaves: " + Arrays.toString(this.DxDJysLV5r.toArray()) + " containers: " + Arrays.toString(this.BsUTWEAMAI.toArray());
    }
}
