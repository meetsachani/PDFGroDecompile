package oOOO0O0O.OooooOO;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.OooooOO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C0928BsUTWEAMAI implements C8510cWbN6pumKk {
    public final /* synthetic */ List o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ C3036Oooo0oO o0000OOO;

    public /* synthetic */ C0928BsUTWEAMAI(ArrayList arrayList, C3036Oooo0oO oooo0oO, int i) {
        this.o0000OO0 = i;
        this.o0000OO = arrayList;
        this.o0000OOO = oooo0oO;
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OO0) {
            case 0:
                C0931OooO00o oooO00o = (C0931OooO00o) obj;
                boolean z = oooO00o instanceof C0941Wja3o2vx62;
                List list = this.o0000OO;
                if (z) {
                    list.add(oooO00o);
                } else if (oooO00o instanceof C0943eyd3OXAZgV) {
                    list.remove(((C0943eyd3OXAZgV) oooO00o).HISPj7KHQ7());
                } else if (oooO00o instanceof C0930HISPj7KHQ7) {
                    list.remove(((C0930HISPj7KHQ7) oooO00o).HISPj7KHQ7());
                }
                this.o0000OOO.setValue(Boolean.valueOf(!list.isEmpty()));
                return Unit.INSTANCE;
            case 1:
                C0931OooO00o oooO00o2 = (C0931OooO00o) obj;
                boolean z2 = oooO00o2 instanceof C0939R7N8DF4OVS;
                List list2 = this.o0000OO;
                if (z2) {
                    list2.add(oooO00o2);
                } else if (oooO00o2 instanceof C0942cWbN6pumKk) {
                    list2.remove(((C0942cWbN6pumKk) oooO00o2).HISPj7KHQ7());
                }
                this.o0000OOO.setValue(Boolean.valueOf(!list2.isEmpty()));
                return Unit.INSTANCE;
            case 2:
                C0931OooO00o oooO00o3 = (C0931OooO00o) obj;
                boolean z3 = oooO00o3 instanceof C0940SJowARcXwM;
                List list3 = this.o0000OO;
                if (z3) {
                    list3.add(oooO00o3);
                } else if (oooO00o3 instanceof C0938OyIbF7L6XB) {
                    list3.remove(((C0938OyIbF7L6XB) oooO00o3).HISPj7KHQ7());
                }
                this.o0000OOO.setValue(Boolean.valueOf(!list3.isEmpty()));
                return Unit.INSTANCE;
            default:
                C0931OooO00o oooO00o4 = (C0931OooO00o) obj;
                boolean z4 = oooO00o4 instanceof C0935OooO0o;
                List list4 = this.o0000OO;
                if (z4) {
                    list4.add(oooO00o4);
                } else if (oooO00o4 instanceof C0937OooO0oO) {
                    list4.remove(((C0937OooO0oO) oooO00o4).HISPj7KHQ7());
                } else if (oooO00o4 instanceof C0936OooO0o0) {
                    list4.remove(((C0936OooO0o0) oooO00o4).HISPj7KHQ7());
                }
                this.o0000OOO.setValue(Boolean.valueOf(!list4.isEmpty()));
                return Unit.INSTANCE;
        }
    }
}
