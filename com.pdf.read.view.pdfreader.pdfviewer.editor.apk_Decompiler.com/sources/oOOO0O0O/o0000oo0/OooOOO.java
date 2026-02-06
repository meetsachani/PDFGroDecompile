package oOOO0O0O.o0000Oo0;

import androidx.compose.ui.semantics.BsUTWEAMAI;
import androidx.compose.ui.semantics.DxDJysLV5r;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o0000o0.cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOO {
    private final Set<Integer> children = new LinkedHashSet();
    private final cWbN6pumKk unmergedConfig;

    public OooOOO(DxDJysLV5r dxDJysLV5r, Map map) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "semanticsNode");
        C8255OooO0o0.OooOOO0(map, "currentSemanticsNodes");
        this.unmergedConfig = dxDJysLV5r.OooO0o0();
        List BsUTWEAMAI = dxDJysLV5r.BsUTWEAMAI(false);
        int size = BsUTWEAMAI.size();
        for (int i = 0; i < size; i++) {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) BsUTWEAMAI.get(i);
            if (map.containsKey(Integer.valueOf(dxDJysLV5r2.cWbN6pumKk()))) {
                this.children.add(Integer.valueOf(dxDJysLV5r2.cWbN6pumKk()));
            }
        }
    }

    public final Set HISPj7KHQ7() {
        return this.children;
    }

    public final cWbN6pumKk Wja3o2vx62() {
        return this.unmergedConfig;
    }

    public final boolean eyd3OXAZgV() {
        return this.unmergedConfig.DxDJysLV5r(BsUTWEAMAI.OooO0oO());
    }
}
