package oOOO0O0O.o00oo0;

import java.util.List;
import oOOO0O0O.o00oo0o0.C3294DxDJysLV5r;
import oOOO0O0O.o00ooO0.C3312HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00oo0.OooO00o  reason: case insensitive filesystem */
public final class C3221OooO00o extends C3223OooO0OO {
    private final C3294DxDJysLV5r gradientColor;

    public C3221OooO00o(List list) {
        super(list);
        int i = 0;
        for (int i2 = 0; i2 < list.size(); i2++) {
            C3294DxDJysLV5r dxDJysLV5r = (C3294DxDJysLV5r) ((C3312HISPj7KHQ7) list.get(i2)).HISPj7KHQ7;
            if (dxDJysLV5r != null) {
                i = Math.max(i, dxDJysLV5r.BsUTWEAMAI());
            }
        }
        this.gradientColor = new C3294DxDJysLV5r(new float[i], new int[i]);
    }

    public final Object cWbN6pumKk(C3312HISPj7KHQ7 hISPj7KHQ7, float f) {
        this.gradientColor.R7N8DF4OVS((C3294DxDJysLV5r) hISPj7KHQ7.HISPj7KHQ7, (C3294DxDJysLV5r) hISPj7KHQ7.Wja3o2vx62, f);
        return this.gradientColor;
    }
}
