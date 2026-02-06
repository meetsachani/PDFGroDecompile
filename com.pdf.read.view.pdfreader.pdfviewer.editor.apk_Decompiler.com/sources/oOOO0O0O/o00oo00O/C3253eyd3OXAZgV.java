package oOOO0O0O.o00oo00O;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00oo0.C3234OyIbF7L6XB;
import oOOO0O0O.o00ooO00.C3320OooO0OO;

/* renamed from: oOOO0O0O.o00oo00O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3253eyd3OXAZgV {
    private final List<OooOOO> contents = new ArrayList();

    public final void HISPj7KHQ7(OooOOO oooOOO) {
        this.contents.add(oooOOO);
    }

    public final void Wja3o2vx62(Path path) {
        for (int size = this.contents.size() - 1; size >= 0; size--) {
            OooOOO oooOOO = this.contents.get(size);
            Matrix matrix = C3320OooO0OO.HISPj7KHQ7;
            if (oooOOO != null && !oooOOO.OooO00o()) {
                C3320OooO0OO.HISPj7KHQ7(path, ((C3234OyIbF7L6XB) oooOOO.SJowARcXwM()).OooO0o0() / 100.0f, ((C3234OyIbF7L6XB) oooOOO.DxDJysLV5r()).OooO0o0() / 100.0f, ((C3234OyIbF7L6XB) oooOOO.R7N8DF4OVS()).OooO0o0() / 360.0f);
            }
        }
    }
}
