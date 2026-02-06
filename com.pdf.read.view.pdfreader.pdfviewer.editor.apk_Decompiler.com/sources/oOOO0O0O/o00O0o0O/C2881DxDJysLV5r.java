package oOOO0O0O.o00o0o0O;

import androidx.work.impl.model.WorkSpec;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0o.C2868OooO0Oo;
import oOOO0O0O.o00o0o.C2873cWbN6pumKk;
import oOOO0O0O.o00o0o.C2874eyd3OXAZgV;
import oOOO0O0O.o00o0o0o.C2887HISPj7KHQ7;
import oOOO0O0O.o00o0o0o.C2888Wja3o2vx62;
import oOOO0O0O.o00o0o0o.C2889eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00o0o0O.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2881DxDJysLV5r implements C2884eyd3OXAZgV, C2888Wja3o2vx62 {
    private final C2883Wja3o2vx62 callback;
    private final C2889eyd3OXAZgV[] constraintControllers;
    private final Object lock = new Object();

    public C2881DxDJysLV5r(C2868OooO0Oo oooO0Oo, C2883Wja3o2vx62 wja3o2vx62) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "trackers");
        C2873cWbN6pumKk HISPj7KHQ7 = oooO0Oo.HISPj7KHQ7();
        C8255OooO0o0.OooOOO0(HISPj7KHQ7, "tracker");
        C2887HISPj7KHQ7 hISPj7KHQ7 = new C2887HISPj7KHQ7(HISPj7KHQ7, 0);
        C2874eyd3OXAZgV Wja3o2vx62 = oooO0Oo.Wja3o2vx62();
        C8255OooO0o0.OooOOO0(Wja3o2vx62, "tracker");
        C2887HISPj7KHQ7 hISPj7KHQ72 = new C2887HISPj7KHQ7(Wja3o2vx62, 1);
        C2873cWbN6pumKk DxDJysLV5r = oooO0Oo.DxDJysLV5r();
        C8255OooO0o0.OooOOO0(DxDJysLV5r, "tracker");
        C2887HISPj7KHQ7 hISPj7KHQ73 = new C2887HISPj7KHQ7(DxDJysLV5r, 4);
        C2873cWbN6pumKk eyd3OXAZgV = oooO0Oo.eyd3OXAZgV();
        C8255OooO0o0.OooOOO0(eyd3OXAZgV, "tracker");
        C2887HISPj7KHQ7 hISPj7KHQ74 = new C2887HISPj7KHQ7(eyd3OXAZgV, 2);
        C2873cWbN6pumKk eyd3OXAZgV2 = oooO0Oo.eyd3OXAZgV();
        C8255OooO0o0.OooOOO0(eyd3OXAZgV2, "tracker");
        C2887HISPj7KHQ7 hISPj7KHQ75 = new C2887HISPj7KHQ7(eyd3OXAZgV2, 3);
        C2873cWbN6pumKk eyd3OXAZgV3 = oooO0Oo.eyd3OXAZgV();
        C8255OooO0o0.OooOOO0(eyd3OXAZgV3, "tracker");
        C2889eyd3OXAZgV eyd3oxazgv = new C2889eyd3OXAZgV(eyd3OXAZgV3);
        C2873cWbN6pumKk eyd3OXAZgV4 = oooO0Oo.eyd3OXAZgV();
        C8255OooO0o0.OooOOO0(eyd3OXAZgV4, "tracker");
        this.callback = wja3o2vx62;
        this.constraintControllers = new C2889eyd3OXAZgV[]{hISPj7KHQ7, hISPj7KHQ72, hISPj7KHQ73, hISPj7KHQ74, hISPj7KHQ75, eyd3oxazgv, new C2889eyd3OXAZgV(eyd3OXAZgV4)};
    }

    public final void BsUTWEAMAI() {
        synchronized (this.lock) {
            try {
                for (C2889eyd3OXAZgV R7N8DF4OVS : this.constraintControllers) {
                    R7N8DF4OVS.R7N8DF4OVS();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void DxDJysLV5r(Iterable iterable) {
        C8255OooO0o0.OooOOO0(iterable, "workSpecs");
        synchronized (this.lock) {
            try {
                for (C2889eyd3OXAZgV cWbN6pumKk : this.constraintControllers) {
                    cWbN6pumKk.cWbN6pumKk((C2888Wja3o2vx62) null);
                }
                for (C2889eyd3OXAZgV BsUTWEAMAI : this.constraintControllers) {
                    BsUTWEAMAI.BsUTWEAMAI(iterable);
                }
                for (C2889eyd3OXAZgV cWbN6pumKk2 : this.constraintControllers) {
                    cWbN6pumKk2.cWbN6pumKk(this);
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean HISPj7KHQ7(String str) {
        boolean z;
        C2889eyd3OXAZgV eyd3oxazgv;
        C8255OooO0o0.OooOOO0(str, "workSpecId");
        synchronized (this.lock) {
            try {
                C2889eyd3OXAZgV[] eyd3oxazgvArr = this.constraintControllers;
                int length = eyd3oxazgvArr.length;
                z = false;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        eyd3oxazgv = null;
                        break;
                    }
                    eyd3oxazgv = eyd3oxazgvArr[i];
                    if (eyd3oxazgv.eyd3OXAZgV(str)) {
                        break;
                    }
                    i++;
                }
                if (eyd3oxazgv != null) {
                    C2830OooO0oo.BsUTWEAMAI().HISPj7KHQ7(C2880BsUTWEAMAI.TAG, "Work " + str + " constrained by " + eyd3oxazgv.getClass().getSimpleName());
                }
                if (eyd3oxazgv == null) {
                    z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    public final void Wja3o2vx62(List list) {
        C8255OooO0o0.OooOOO0(list, "workSpecs");
        synchronized (this.lock) {
            try {
                ArrayList<WorkSpec> arrayList = new ArrayList<>();
                for (Object next : list) {
                    if (HISPj7KHQ7(((WorkSpec) next).HISPj7KHQ7)) {
                        arrayList.add(next);
                    }
                }
                for (WorkSpec workSpec : arrayList) {
                    C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                    String HISPj7KHQ7 = C2880BsUTWEAMAI.TAG;
                    BsUTWEAMAI.HISPj7KHQ7(HISPj7KHQ7, "Constraints met for " + workSpec);
                }
                C2883Wja3o2vx62 wja3o2vx62 = this.callback;
                if (wja3o2vx62 != null) {
                    wja3o2vx62.R7N8DF4OVS(arrayList);
                    Unit unit = Unit.INSTANCE;
                }
            } finally {
            }
        }
    }

    public final void eyd3OXAZgV(List list) {
        C8255OooO0o0.OooOOO0(list, "workSpecs");
        synchronized (this.lock) {
            C2883Wja3o2vx62 wja3o2vx62 = this.callback;
            if (wja3o2vx62 != null) {
                wja3o2vx62.HISPj7KHQ7(list);
                Unit unit = Unit.INSTANCE;
            }
        }
    }
}
