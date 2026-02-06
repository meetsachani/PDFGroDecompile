package oOOO0O0O.OoooooO;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1192OooOooo;
import oOOO0O0O.o0000OO.OooO;
import oOOO0O0O.o0000OO.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooooO.OooO00o  reason: case insensitive filesystem */
public final class C1047OooO00o implements C1055OyIbF7L6XB, C1179OooOOOo {
    private final C1056R7N8DF4OVS itemContentFactory;
    private final HashMap<Integer, C1186OooOoO[]> placeablesCache = new HashMap<>();
    private final C1192OooOooo subcomposeMeasureScope;

    public C1047OooO00o(C1056R7N8DF4OVS r7n8df4ovs, C1192OooOooo oooOooo) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "itemContentFactory");
        C8255OooO0o0.OooOOO0(oooOooo, "subcomposeMeasureScope");
        this.itemContentFactory = r7n8df4ovs;
        this.subcomposeMeasureScope = oooOooo;
    }

    public final long OooO0Oo(long j) {
        return this.subcomposeMeasureScope.OooO0Oo(j);
    }

    public final int OooOo00(float f) {
        return this.subcomposeMeasureScope.OooOo00(f);
    }

    public final float OooOoO0(long j) {
        return this.subcomposeMeasureScope.OooOoO0(j);
    }

    public final OooOOOO OooOooo(int i, int i2, Map map, Function1 function1) {
        C8255OooO0o0.OooOOO0(map, "alignmentLines");
        C8255OooO0o0.OooOOO0(function1, "placementBlock");
        return this.subcomposeMeasureScope.OooOooo(i, i2, map, function1);
    }

    public final float Oooo(float f) {
        return ((OooO) this.subcomposeMeasureScope).R7N8DF4OVS() * f;
    }

    public final float Oooo0o(float f) {
        return f / ((OooO) this.subcomposeMeasureScope).R7N8DF4OVS();
    }

    public final float Oooo0o0(int i) {
        return this.subcomposeMeasureScope.Oooo0o0(i);
    }

    public final float Oooo0oo() {
        return ((OooO) this.subcomposeMeasureScope).Oooo0oo();
    }

    public final int OoooO(long j) {
        return this.subcomposeMeasureScope.OoooO(j);
    }

    public final long OoooOOo(long j) {
        return this.subcomposeMeasureScope.OoooOOo(j);
    }

    public final float R7N8DF4OVS() {
        return ((OooO) this.subcomposeMeasureScope).R7N8DF4OVS();
    }

    public final LayoutDirection getLayoutDirection() {
        return ((OooO) this.subcomposeMeasureScope).getLayoutDirection();
    }
}
