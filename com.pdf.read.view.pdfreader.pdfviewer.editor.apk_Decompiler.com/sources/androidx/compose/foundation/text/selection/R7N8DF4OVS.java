package androidx.compose.foundation.text.selection;

import androidx.compose.runtime.BsUTWEAMAI;
import java.util.Map;
import oOOO0O0O.o00Oo0.OooO;
import oOOO0O0O.o00Oo0.OooOO0;
import oOOO0O0O.o00oO0o.C3045OoooOo0;

public abstract class R7N8DF4OVS {
    private static final C3045OoooOo0 LocalSelectionRegistrar = BsUTWEAMAI.DxDJysLV5r(SelectionRegistrarKt$LocalSelectionRegistrar$1.INSTANCE);

    public static final C3045OoooOo0 HISPj7KHQ7() {
        return LocalSelectionRegistrar;
    }

    public static final boolean Wja3o2vx62(OooO oooO, long j) {
        Map Wja3o2vx62;
        if (oooO == null || (Wja3o2vx62 = ((OooOO0) oooO).Wja3o2vx62()) == null) {
            return false;
        }
        return Wja3o2vx62.containsKey(Long.valueOf(j));
    }
}
