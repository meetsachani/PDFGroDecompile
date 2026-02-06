package androidx.compose.material;

import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class SJowARcXwM implements OooOOO0 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ Function2 Wja3o2vx62;
    public final /* synthetic */ float eyd3OXAZgV;

    public /* synthetic */ SJowARcXwM(float f, Function2 function2, int i) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = function2;
        this.eyd3OXAZgV = f;
    }

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        C1186OooOoO oooOoO;
        C1186OooOoO oooOoO2;
        C1179OooOOOo oooOOOo2 = oooOOOo;
        long j2 = j;
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(oooOOOo, "$this$Layout");
                Iterable<C1178OooOO0o> iterable = list;
                for (C1178OooOO0o oooOO0o : iterable) {
                    if (C8255OooO0o0.OooO0o(C9591OooOO0o.OooOOo0(oooOO0o), "icon")) {
                        C1186OooOoO cWbN6pumKk = oooOO0o.cWbN6pumKk(j2);
                        Function2 function2 = this.Wja3o2vx62;
                        if (function2 != null) {
                            for (C1178OooOO0o oooOO0o2 : iterable) {
                                if (C8255OooO0o0.OooO0o(C9591OooOO0o.OooOOo0(oooOO0o2), "label")) {
                                    oooOoO = oooOO0o2.cWbN6pumKk(C1483HISPj7KHQ7.Wja3o2vx62(j, 0, 0, 0, 0, 11));
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        oooOoO = null;
                        if (function2 == null) {
                            int SJowARcXwM = C1483HISPj7KHQ7.SJowARcXwM(j);
                            return oooOOOo.OooOooo(cWbN6pumKk.OooOoOO(), SJowARcXwM, HISPj7KHQ7.BsUTWEAMAI(), new BottomNavigationKt$placeIcon$1(cWbN6pumKk, (SJowARcXwM - cWbN6pumKk.OooO0oO()) / 2));
                        }
                        C8255OooO0o0.OooOO0(oooOoO);
                        return OyIbF7L6XB.DxDJysLV5r(oooOOOo, oooOoO, cWbN6pumKk, j, this.eyd3OXAZgV);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            default:
                C8255OooO0o0.OooOOO0(oooOOOo, "$this$Layout");
                Iterable<C1178OooOO0o> iterable2 = list;
                for (C1178OooOO0o oooOO0o3 : iterable2) {
                    if (C8255OooO0o0.OooO0o(C9591OooOO0o.OooOOo0(oooOO0o3), "icon")) {
                        C1186OooOoO cWbN6pumKk2 = oooOO0o3.cWbN6pumKk(j2);
                        Function2 function22 = this.Wja3o2vx62;
                        if (function22 != null) {
                            for (C1178OooOO0o oooOO0o4 : iterable2) {
                                if (C8255OooO0o0.OooO0o(C9591OooOO0o.OooOOo0(oooOO0o4), "label")) {
                                    oooOoO2 = oooOO0o4.cWbN6pumKk(C1483HISPj7KHQ7.Wja3o2vx62(j, 0, 0, 0, 0, 11));
                                }
                            }
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        oooOoO2 = null;
                        if (function22 == null) {
                            return oooOOOo.OooOooo(C1483HISPj7KHQ7.OyIbF7L6XB(j), C1483HISPj7KHQ7.SJowARcXwM(j), HISPj7KHQ7.BsUTWEAMAI(), new NavigationRailKt$placeIcon$1(cWbN6pumKk2, Math.max(0, (C1483HISPj7KHQ7.OyIbF7L6XB(j) - cWbN6pumKk2.OooOoOO()) / 2), Math.max(0, (C1483HISPj7KHQ7.SJowARcXwM(j) - cWbN6pumKk2.OooO0oO()) / 2)));
                        }
                        C8255OooO0o0.OooOO0(oooOoO2);
                        return C0316OooOoO0.R7N8DF4OVS(oooOOOo, oooOoO2, cWbN6pumKk2, j, this.eyd3OXAZgV);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }
}
