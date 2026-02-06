package oOOO0O0O.o00Oo0;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.ui.node.R7N8DF4OVS;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o00O0O00.C2071OooOOOo;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oO0.OooOOOO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOO0 implements OooO {
    private final Map<Long, C2362SJowARcXwM> _selectableMap = new LinkedHashMap();
    private final List<C2362SJowARcXwM> _selectables = new ArrayList();
    private Function1<? super Long, Unit> afterSelectableUnsubscribe;
    private AtomicLong incrementId = new AtomicLong(1);
    private Function1<? super Long, Unit> onPositionChangeCallback;
    private Function1<? super Long, Unit> onSelectableChangeCallback;
    private Function5<? super C1174OooO0Oo, ? super eyd3OXAZgV, ? super eyd3OXAZgV, ? super Boolean, ? super C2356OooO0Oo, Boolean> onSelectionUpdateCallback;
    private Function0<Unit> onSelectionUpdateEndCallback;
    private Function1<? super Long, Unit> onSelectionUpdateSelectAll;
    private Function3<? super C1174OooO0Oo, ? super eyd3OXAZgV, ? super C2356OooO0Oo, Unit> onSelectionUpdateStartCallback;
    private boolean sorted;
    private final C3036Oooo0oO subselections$delegate = BsUTWEAMAI.cWbN6pumKk(HISPj7KHQ7.BsUTWEAMAI(), C3031Oooo00o.o0000Oo);

    public final void BsUTWEAMAI(long j) {
        Function1<? super Long, Unit> function1 = this.onSelectableChangeCallback;
        if (function1 != null) {
            function1.invoke(Long.valueOf(j));
        }
    }

    public final void DxDJysLV5r(long j) {
        this.sorted = false;
        Function1<? super Long, Unit> function1 = this.onPositionChangeCallback;
        if (function1 != null) {
            function1.invoke(Long.valueOf(j));
        }
    }

    public final Map HISPj7KHQ7() {
        return this._selectableMap;
    }

    public final List OooO(R7N8DF4OVS r7n8df4ovs) {
        if (!this.sorted) {
            OooOOOO.o0ooOoO(this._selectables, new C2071OooOOOo(r7n8df4ovs, 1));
            this.sorted = true;
        }
        return this._selectables;
    }

    public final void OooO00o(Function1 function1) {
        this.afterSelectableUnsubscribe = function1;
    }

    public final void OooO0O0(Function1 function1) {
        this.onPositionChangeCallback = function1;
    }

    public final void OooO0OO(Function1 function1) {
        this.onSelectableChangeCallback = function1;
    }

    public final void OooO0Oo(Function5 function5) {
        this.onSelectionUpdateCallback = function5;
    }

    public final void OooO0o(Function1 function1) {
        this.onSelectionUpdateSelectAll = function1;
    }

    public final void OooO0o0(Function0 function0) {
        this.onSelectionUpdateEndCallback = function0;
    }

    public final void OooO0oO(Function3 function3) {
        this.onSelectionUpdateStartCallback = function3;
    }

    public final void OooO0oo(Map map) {
        C8255OooO0o0.OooOOO0(map, "<set-?>");
        this.subselections$delegate.setValue(map);
    }

    public final C2362SJowARcXwM OooOO0(C2364cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk.R7N8DF4OVS() == 0) {
            throw new IllegalArgumentException(("The selectable contains an invalid id: " + cwbn6pumkk.R7N8DF4OVS()).toString());
        } else if (!this._selectableMap.containsKey(Long.valueOf(cwbn6pumkk.R7N8DF4OVS()))) {
            this._selectableMap.put(Long.valueOf(cwbn6pumkk.R7N8DF4OVS()), cwbn6pumkk);
            this._selectables.add(cwbn6pumkk);
            this.sorted = false;
            return cwbn6pumkk;
        } else {
            throw new IllegalArgumentException(("Another selectable with the id: " + cwbn6pumkk + ".selectableId has already subscribed.").toString());
        }
    }

    public final void OooOO0O(C2362SJowARcXwM sJowARcXwM) {
        C2364cWbN6pumKk cwbn6pumkk = (C2364cWbN6pumKk) sJowARcXwM;
        if (this._selectableMap.containsKey(Long.valueOf(cwbn6pumkk.R7N8DF4OVS()))) {
            this._selectables.remove(sJowARcXwM);
            this._selectableMap.remove(Long.valueOf(cwbn6pumkk.R7N8DF4OVS()));
            Function1<? super Long, Unit> function1 = this.afterSelectableUnsubscribe;
            if (function1 != null) {
                function1.invoke(Long.valueOf(cwbn6pumkk.R7N8DF4OVS()));
            }
        }
    }

    public final void OyIbF7L6XB(C1174OooO0Oo oooO0Oo, long j, C2356OooO0Oo oooO0Oo2) {
        C8255OooO0o0.OooOOO0(oooO0Oo2, "adjustment");
        Function3<? super C1174OooO0Oo, ? super eyd3OXAZgV, ? super C2356OooO0Oo, Unit> function3 = this.onSelectionUpdateStartCallback;
        if (function3 != null) {
            function3.invoke(oooO0Oo, new eyd3OXAZgV(j), oooO0Oo2);
        }
    }

    public final boolean R7N8DF4OVS(C1174OooO0Oo oooO0Oo, long j, long j2, C2356OooO0Oo oooO0Oo2) {
        C8255OooO0o0.OooOOO0(oooO0Oo2, "adjustment");
        Function5<? super C1174OooO0Oo, ? super eyd3OXAZgV, ? super eyd3OXAZgV, ? super Boolean, ? super C2356OooO0Oo, Boolean> function5 = this.onSelectionUpdateCallback;
        if (function5 == null) {
            return true;
        }
        return function5.invoke(oooO0Oo, new eyd3OXAZgV(j), new eyd3OXAZgV(j2), Boolean.FALSE, oooO0Oo2).booleanValue();
    }

    public final void SJowARcXwM(long j) {
        Function1<? super Long, Unit> function1 = this.onSelectionUpdateSelectAll;
        if (function1 != null) {
            function1.invoke(Long.valueOf(j));
        }
    }

    public final Map Wja3o2vx62() {
        return (Map) this.subselections$delegate.getValue();
    }

    public final void cWbN6pumKk() {
        Function0<Unit> function0 = this.onSelectionUpdateEndCallback;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final long eyd3OXAZgV() {
        long andIncrement = this.incrementId.getAndIncrement();
        while (andIncrement == 0) {
            andIncrement = this.incrementId.getAndIncrement();
        }
        return andIncrement;
    }
}
