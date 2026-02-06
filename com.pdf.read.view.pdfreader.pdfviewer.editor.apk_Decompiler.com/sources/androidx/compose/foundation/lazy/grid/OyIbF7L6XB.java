package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Oooooo.C1007OooOOo;
import oOOO0O0O.Oooooo.C1015eyd3OXAZgV;
import oOOO0O0O.Oooooo.OooO0OO;
import oOOO0O0O.Oooooo.OooOO0O;
import oOOO0O0O.Oooooo.OooOOO;
import oOOO0O0O.Oooooo.OooOOO0;
import oOOO0O0O.Oooooo.OooOOOO;
import oOOO0O0O.OoooooO.C1047OooO00o;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB {
    private final Function2<Integer, Integer, C1483HISPj7KHQ7> childConstraints;
    private final int gridItemsCount;
    /* access modifiers changed from: private */
    public final boolean isVertical;
    private final OooOOO measuredItemProvider;
    private final C1007OooOOo measuredLineFactory;
    private final int spaceBetweenLines;
    private final cWbN6pumKk spanLayoutProvider;

    public OyIbF7L6XB(boolean z, List list, int i, int i2, int i3, OooOOO oooOOO, cWbN6pumKk cwbn6pumkk, OooO0OO oooO0OO) {
        this.isVertical = z;
        this.gridItemsCount = i2;
        this.spaceBetweenLines = i3;
        this.measuredItemProvider = oooOOO;
        this.spanLayoutProvider = cwbn6pumkk;
        this.measuredLineFactory = oooO0OO;
        this.childConstraints = new LazyMeasuredLineProvider$childConstraints$1(list, i, this);
    }

    public final OooOOOO Wja3o2vx62(int i) {
        OooOO0O Wja3o2vx62 = this.spanLayoutProvider.Wja3o2vx62(i);
        int size = Wja3o2vx62.Wja3o2vx62().size();
        int i2 = (size == 0 || Wja3o2vx62.HISPj7KHQ7() + size == this.gridItemsCount) ? 0 : this.spaceBetweenLines;
        OooOOO0[] oooOOO0Arr = new OooOOO0[size];
        if (size <= 0) {
            C1007OooOOo oooOOo = this.measuredLineFactory;
            List Wja3o2vx622 = Wja3o2vx62.Wja3o2vx62();
            OooO0OO oooO0OO = (OooO0OO) oooOOo;
            oooO0OO.getClass();
            C8255OooO0o0.OooOOO0(Wja3o2vx622, "spans");
            return new OooOOOO(i, oooOOO0Arr, Wja3o2vx622, oooO0OO.HISPj7KHQ7, oooO0OO.Wja3o2vx62.size(), ((C1047OooO00o) oooO0OO.eyd3OXAZgV).getLayoutDirection(), i2, oooO0OO.DxDJysLV5r);
        }
        this.childConstraints.invoke(0, Integer.valueOf((int) ((C1015eyd3OXAZgV) Wja3o2vx62.Wja3o2vx62().get(0)).HISPj7KHQ7())).getClass();
        this.measuredItemProvider.HISPj7KHQ7(Wja3o2vx62.HISPj7KHQ7());
        throw null;
    }

    public final Function2 eyd3OXAZgV() {
        return this.childConstraints;
    }
}
