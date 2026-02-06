package oOOO0O0O.o00oO0o;

import android.os.Trace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.OoooOo0.C0775OooO0Oo;
import oOOO0O0O.OoooOo0.C0781OooOO0O;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oO0o.OooO0o  reason: case insensitive filesystem */
public final class C3003OooO0o implements C3053Oooooo {
    private final Set<C3055OoooooO> abandoning;
    private final C0775OooO0Oo afters = new C0775OooO0Oo();
    private final List<Object> leaving = new ArrayList();
    private final List<Object> pending = new ArrayList();
    private final C0775OooO0Oo priorities = new C0775OooO0Oo();
    private C0781OooOO0O releasing;
    private final List<C3055OoooooO> remembering = new ArrayList();
    private final List<Function0<Unit>> sideEffects = new ArrayList();

    public C3003OooO0o(Set set) {
        this.abandoning = set;
    }

    public final void BsUTWEAMAI(C3055OoooooO ooooooO, int i, int i2, int i3) {
        DxDJysLV5r(i);
        if (i3 < 0 || i3 >= i) {
            this.leaving.add(ooooooO);
            return;
        }
        this.pending.add(ooooooO);
        this.priorities.HISPj7KHQ7(i2);
        this.afters.HISPj7KHQ7(i3);
    }

    public final void DxDJysLV5r(int i) {
        if (!this.pending.isEmpty()) {
            int i2 = 0;
            ArrayList arrayList = null;
            int i3 = 0;
            C0775OooO0Oo oooO0Oo = null;
            C0775OooO0Oo oooO0Oo2 = null;
            while (true) {
                C0775OooO0Oo oooO0Oo3 = this.afters;
                if (i3 >= oooO0Oo3.Wja3o2vx62) {
                    break;
                } else if (i <= oooO0Oo3.Wja3o2vx62(i3)) {
                    Object remove = this.pending.remove(i3);
                    int eyd3OXAZgV = this.afters.eyd3OXAZgV(i3);
                    int eyd3OXAZgV2 = this.priorities.eyd3OXAZgV(i3);
                    if (arrayList == null) {
                        arrayList = OooOO0O.o00o0O(remove);
                        oooO0Oo2 = new C0775OooO0Oo();
                        oooO0Oo2.HISPj7KHQ7(eyd3OXAZgV);
                        oooO0Oo = new C0775OooO0Oo();
                        oooO0Oo.HISPj7KHQ7(eyd3OXAZgV2);
                    } else {
                        C8255OooO0o0.OooOO0O(oooO0Oo, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        C8255OooO0o0.OooOO0O(oooO0Oo2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                        arrayList.add(remove);
                        oooO0Oo2.HISPj7KHQ7(eyd3OXAZgV);
                        oooO0Oo.HISPj7KHQ7(eyd3OXAZgV2);
                    }
                } else {
                    i3++;
                }
            }
            if (arrayList != null) {
                C8255OooO0o0.OooOO0O(oooO0Oo, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                C8255OooO0o0.OooOO0O(oooO0Oo2, "null cannot be cast to non-null type androidx.collection.MutableIntList");
                int size = arrayList.size() - 1;
                while (i2 < size) {
                    int i4 = i2 + 1;
                    int size2 = arrayList.size();
                    for (int i5 = i4; i5 < size2; i5++) {
                        int Wja3o2vx62 = oooO0Oo2.Wja3o2vx62(i2);
                        int Wja3o2vx622 = oooO0Oo2.Wja3o2vx62(i5);
                        if (Wja3o2vx62 < Wja3o2vx622 || (Wja3o2vx622 == Wja3o2vx62 && oooO0Oo.Wja3o2vx62(i2) < oooO0Oo.Wja3o2vx62(i5))) {
                            Object obj = arrayList.get(i2);
                            arrayList.set(i2, arrayList.get(i5));
                            arrayList.set(i5, obj);
                            int Wja3o2vx623 = oooO0Oo.Wja3o2vx62(i2);
                            oooO0Oo.DxDJysLV5r(i2, oooO0Oo.Wja3o2vx62(i5));
                            oooO0Oo.DxDJysLV5r(i5, Wja3o2vx623);
                            int Wja3o2vx624 = oooO0Oo2.Wja3o2vx62(i2);
                            oooO0Oo2.DxDJysLV5r(i2, oooO0Oo2.Wja3o2vx62(i5));
                            oooO0Oo2.DxDJysLV5r(i5, Wja3o2vx624);
                        }
                    }
                    i2 = i4;
                }
                this.leaving.addAll(arrayList);
            }
        }
    }

    public final void HISPj7KHQ7() {
        if (!this.abandoning.isEmpty()) {
            Trace.beginSection("Compose:abandons");
            try {
                Iterator<C3055OoooooO> it2 = this.abandoning.iterator();
                while (it2.hasNext()) {
                    it2.remove();
                    it2.next().Wja3o2vx62();
                }
                Unit unit = Unit.INSTANCE;
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }

    public final void R7N8DF4OVS(C3055OoooooO ooooooO) {
        this.remembering.add(ooooooO);
    }

    public final void Wja3o2vx62() {
        DxDJysLV5r(Integer.MIN_VALUE);
        if (!this.leaving.isEmpty()) {
            Trace.beginSection("Compose:onForgotten");
            try {
                for (int size = this.leaving.size() - 1; -1 < size; size--) {
                    Object obj = this.leaving.get(size);
                    if (obj instanceof C3055OoooooO) {
                        this.abandoning.remove(obj);
                        ((C3055OoooooO) obj).DxDJysLV5r();
                    }
                }
                Unit unit = Unit.INSTANCE;
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (!this.remembering.isEmpty()) {
            Trace.beginSection("Compose:onRemembered");
            try {
                List<C3055OoooooO> list = this.remembering;
                int size2 = list.size();
                for (int i = 0; i < size2; i++) {
                    C3055OoooooO ooooooO = list.get(i);
                    this.abandoning.remove(ooooooO);
                    ooooooO.HISPj7KHQ7();
                }
                Unit unit2 = Unit.INSTANCE;
                Trace.endSection();
            } catch (Throwable th2) {
                Trace.endSection();
                throw th2;
            }
        }
    }

    public final void cWbN6pumKk(Function0 function0) {
        this.sideEffects.add(function0);
    }

    public final void eyd3OXAZgV() {
        if (!this.sideEffects.isEmpty()) {
            Trace.beginSection("Compose:sideeffects");
            try {
                List<Function0<Unit>> list = this.sideEffects;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i).invoke();
                }
                this.sideEffects.clear();
                Unit unit = Unit.INSTANCE;
                Trace.endSection();
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
    }
}
