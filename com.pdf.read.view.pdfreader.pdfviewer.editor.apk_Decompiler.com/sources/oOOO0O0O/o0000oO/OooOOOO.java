package oOOO0O0O.o0000OO;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.Map;
import kotlin.jvm.functions.Function1;

public final class OooOOOO implements OooOOO {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ C1179OooOOOo Wja3o2vx62;
    private final Map<HISPj7KHQ7, Integer> alignmentLines;
    public final /* synthetic */ Function1 eyd3OXAZgV;
    private final int height;
    private final int width;

    public OooOOOO(int i, int i2, Map map, C1179OooOOOo oooOOOo, Function1 function1) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = oooOOOo;
        this.eyd3OXAZgV = function1;
        this.width = i;
        this.height = i2;
        this.alignmentLines = map;
    }

    public final Map DxDJysLV5r() {
        return this.alignmentLines;
    }

    public final void eyd3OXAZgV() {
        OooOo oooOo = C1187OooOoO0.HISPj7KHQ7;
        LayoutDirection layoutDirection = this.Wja3o2vx62.getLayoutDirection();
        int eyd3OXAZgV2 = C1187OooOoO0.parentWidth;
        LayoutDirection HISPj7KHQ72 = C1187OooOoO0.parentLayoutDirection;
        C1187OooOoO0.parentWidth = this.HISPj7KHQ7;
        C1187OooOoO0.parentLayoutDirection = layoutDirection;
        this.eyd3OXAZgV.invoke(oooOo);
        C1187OooOoO0.parentWidth = eyd3OXAZgV2;
        C1187OooOoO0.parentLayoutDirection = HISPj7KHQ72;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }
}
