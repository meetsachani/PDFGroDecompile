package oOOO0O0O.o00o0o0o;

import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import oOOO0O0O.o00o0o.C2873cWbN6pumKk;
import oOOO0O0O.o00o0o0O.C2881DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0o0o.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C2889eyd3OXAZgV {
    private C2888Wja3o2vx62 callback;
    private Object currentValue;
    private final List<String> matchingWorkSpecIds = new ArrayList();
    private final List<WorkSpec> matchingWorkSpecs = new ArrayList();
    private final C2873cWbN6pumKk tracker;

    public C2889eyd3OXAZgV(C2873cWbN6pumKk cwbn6pumkk) {
        this.tracker = cwbn6pumkk;
    }

    public final void BsUTWEAMAI(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "workSpecs");
        this.matchingWorkSpecs.clear();
        this.matchingWorkSpecIds.clear();
        Collection collection = this.matchingWorkSpecs;
        for (Object next : iterable) {
            if (HISPj7KHQ7((WorkSpec) next)) {
                collection.add(next);
            }
        }
        Collection collection2 = this.matchingWorkSpecIds;
        for (WorkSpec workSpec : this.matchingWorkSpecs) {
            collection2.add(workSpec.HISPj7KHQ7);
        }
        if (this.matchingWorkSpecs.isEmpty()) {
            this.tracker.BsUTWEAMAI(this);
        } else {
            this.tracker.Wja3o2vx62(this);
        }
        SJowARcXwM(this.callback, this.currentValue);
    }

    public final void DxDJysLV5r(Object obj) {
        this.currentValue = obj;
        SJowARcXwM(this.callback, obj);
    }

    public abstract boolean HISPj7KHQ7(WorkSpec workSpec);

    public final void R7N8DF4OVS() {
        if (!this.matchingWorkSpecs.isEmpty()) {
            this.matchingWorkSpecs.clear();
            this.tracker.BsUTWEAMAI(this);
        }
    }

    public final void SJowARcXwM(C2888Wja3o2vx62 wja3o2vx62, Object obj) {
        if (!this.matchingWorkSpecs.isEmpty() && wja3o2vx62 != null) {
            if (obj == null || Wja3o2vx62(obj)) {
                ((C2881DxDJysLV5r) wja3o2vx62).eyd3OXAZgV(this.matchingWorkSpecs);
                return;
            }
            ((C2881DxDJysLV5r) wja3o2vx62).Wja3o2vx62(this.matchingWorkSpecs);
        }
    }

    public abstract boolean Wja3o2vx62(Object obj);

    public final void cWbN6pumKk(C2888Wja3o2vx62 wja3o2vx62) {
        if (this.callback != wja3o2vx62) {
            this.callback = wja3o2vx62;
            SJowARcXwM(wja3o2vx62, this.currentValue);
        }
    }

    public final boolean eyd3OXAZgV(String str) {
        C8255OooO0o0.OooOOO0(str, "workSpecId");
        Object obj = this.currentValue;
        return obj != null && Wja3o2vx62(obj) && this.matchingWorkSpecIds.contains(str);
    }
}
