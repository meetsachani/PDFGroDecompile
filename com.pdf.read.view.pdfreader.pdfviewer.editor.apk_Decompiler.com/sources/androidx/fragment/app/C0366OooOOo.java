package androidx.fragment.app;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000ooo0.C1850OooOooo;
import oOOO0O0O.o000ooo0.C1853Oooo0O0;
import oOOO0O0O.o000ooo0.Oooo0;
import oOOO0O0O.o000ooo0.Oooo000;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: androidx.fragment.app.OooOOo  reason: case insensitive filesystem */
public abstract class C0366OooOOo {
    private final ViewGroup container;
    private boolean isContainerPostponed;
    private boolean operationDirectionIsPop;
    private final List<Oooo0> pendingOperations = new ArrayList();
    private final List<Oooo0> runningOperations = new ArrayList();

    public C0366OooOOo(ViewGroup viewGroup) {
        C8255OooO0o0.OooOOO0(viewGroup, "container");
        this.container = viewGroup;
    }

    public static void HISPj7KHQ7(C0366OooOOo oooOOo, C0367OooOOo0 oooOOo0) {
        C8255OooO0o0.OooOOO0(oooOOo, "this$0");
        if (oooOOo.pendingOperations.contains(oooOOo0)) {
            SpecialEffectsController$Operation$State BsUTWEAMAI = oooOOo0.BsUTWEAMAI();
            View view = oooOOo0.R7N8DF4OVS().mView;
            C8255OooO0o0.OooOO0o(view, "operation.fragment.mView");
            BsUTWEAMAI.applyState(view);
        }
    }

    public static final C0366OooOOo OooO0o(ViewGroup viewGroup, OooOO0O oooOO0O) {
        C8255OooO0o0.OooOOO0(viewGroup, "container");
        C8255OooO0o0.OooOOO0(oooOO0O, "fragmentManager");
        C8255OooO0o0.OooOO0o(oooOO0O.OoooO0(), "fragmentManager.specialEffectsControllerFactory");
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof C0366OooOOo) {
            return (C0366OooOOo) tag;
        }
        C0366OooOOo oooOOo = new C0366OooOOo(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, oooOOo);
        return oooOOo;
    }

    public static void Wja3o2vx62(C0366OooOOo oooOOo, C0367OooOOo0 oooOOo0) {
        C8255OooO0o0.OooOOO0(oooOOo, "this$0");
        oooOOo.pendingOperations.remove(oooOOo0);
        oooOOo.runningOperations.remove(oooOOo0);
    }

    public final void BsUTWEAMAI(OooOOO oooOOO) {
        C8255OooO0o0.OooOOO0(oooOOO, "fragmentStateManager");
        if (OooOO0O.OoooOo0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing hide operation for fragment " + oooOOO.OooO0O0());
        }
        eyd3OXAZgV(SpecialEffectsController$Operation$State.GONE, SpecialEffectsController$Operation$LifecycleImpact.NONE, oooOOO);
    }

    public final void DxDJysLV5r(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, OooOOO oooOOO) {
        C8255OooO0o0.OooOOO0(specialEffectsController$Operation$State, "finalState");
        C8255OooO0o0.OooOOO0(oooOOO, "fragmentStateManager");
        if (OooOO0O.OoooOo0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing add operation for fragment " + oooOOO.OooO0O0());
        }
        eyd3OXAZgV(specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact.ADDING, oooOOO);
    }

    public final void OooO(boolean z) {
        this.operationDirectionIsPop = z;
    }

    public final Oooo0 OooO00o(Fragment fragment) {
        Object obj;
        Iterator it2 = this.pendingOperations.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            Oooo0 oooo0 = (Oooo0) obj;
            if (C8255OooO0o0.OooO0o(oooo0.R7N8DF4OVS(), fragment) && !oooo0.SJowARcXwM()) {
                break;
            }
        }
        return (Oooo0) obj;
    }

    public final void OooO0O0() {
        String str;
        String str2;
        if (OooOO0O.OoooOo0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        ViewGroup viewGroup = this.container;
        int i = C1550OoooOo0.HISPj7KHQ7;
        boolean isAttachedToWindow = viewGroup.isAttachedToWindow();
        synchronized (this.pendingOperations) {
            try {
                OooO0oo();
                for (Oooo0 OooO0OO : this.pendingOperations) {
                    OooO0OO.OooO0OO();
                }
                Iterator it2 = OooOO0.o0000ooO(this.runningOperations).iterator();
                while (it2.hasNext()) {
                    Oooo0 oooo0 = (Oooo0) it2.next();
                    if (OooOO0O.OoooOo0(2)) {
                        if (isAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.container + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + oooo0);
                    }
                    oooo0.Wja3o2vx62();
                }
                Iterator it3 = OooOO0.o0000ooO(this.pendingOperations).iterator();
                while (it3.hasNext()) {
                    Oooo0 oooo02 = (Oooo0) it3.next();
                    if (OooOO0O.OoooOo0(2)) {
                        if (isAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.container + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + oooo02);
                    }
                    oooo02.Wja3o2vx62();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0OO() {
        if (this.isContainerPostponed) {
            if (OooOO0O.OoooOo0(2)) {
                Log.v("FragmentManager", "SpecialEffectsController: Forcing postponed operations");
            }
            this.isContainerPostponed = false;
            OyIbF7L6XB();
        }
    }

    public final SpecialEffectsController$Operation$LifecycleImpact OooO0Oo(OooOOO oooOOO) {
        Object obj;
        C8255OooO0o0.OooOOO0(oooOOO, "fragmentStateManager");
        Fragment OooO0O0 = oooOOO.OooO0O0();
        C8255OooO0o0.OooOO0o(OooO0O0, "fragmentStateManager.fragment");
        Oooo0 OooO00o = OooO00o(OooO0O0);
        SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact = null;
        SpecialEffectsController$Operation$LifecycleImpact cWbN6pumKk = OooO00o != null ? OooO00o.cWbN6pumKk() : null;
        Iterator it2 = this.runningOperations.iterator();
        while (true) {
            if (!it2.hasNext()) {
                obj = null;
                break;
            }
            obj = it2.next();
            Oooo0 oooo0 = (Oooo0) obj;
            if (C8255OooO0o0.OooO0o(oooo0.R7N8DF4OVS(), OooO0O0) && !oooo0.SJowARcXwM()) {
                break;
            }
        }
        Oooo0 oooo02 = (Oooo0) obj;
        if (oooo02 != null) {
            specialEffectsController$Operation$LifecycleImpact = oooo02.cWbN6pumKk();
        }
        int i = cWbN6pumKk == null ? -1 : C1853Oooo0O0.HISPj7KHQ7[cWbN6pumKk.ordinal()];
        return (i == -1 || i == 1) ? specialEffectsController$Operation$LifecycleImpact : cWbN6pumKk;
    }

    public final ViewGroup OooO0o0() {
        return this.container;
    }

    public final void OooO0oO() {
        Fragment fragment;
        Oooo0 oooo0;
        synchronized (this.pendingOperations) {
            try {
                OooO0oo();
                List<Oooo0> list = this.pendingOperations;
                ListIterator<Oooo0> listIterator = list.listIterator(list.size());
                while (true) {
                    fragment = null;
                    if (!listIterator.hasPrevious()) {
                        oooo0 = null;
                        break;
                    }
                    oooo0 = listIterator.previous();
                    Oooo0 oooo02 = oooo0;
                    Oooo000 oooo000 = SpecialEffectsController$Operation$State.Companion;
                    View view = oooo02.R7N8DF4OVS().mView;
                    C8255OooO0o0.OooOO0o(view, "operation.fragment.mView");
                    oooo000.getClass();
                    SpecialEffectsController$Operation$State HISPj7KHQ7 = Oooo000.HISPj7KHQ7(view);
                    SpecialEffectsController$Operation$State BsUTWEAMAI = oooo02.BsUTWEAMAI();
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State = SpecialEffectsController$Operation$State.VISIBLE;
                    if (BsUTWEAMAI == specialEffectsController$Operation$State && HISPj7KHQ7 != specialEffectsController$Operation$State) {
                        break;
                    }
                }
                Oooo0 oooo03 = oooo0;
                if (oooo03 != null) {
                    fragment = oooo03.R7N8DF4OVS();
                }
                this.isContainerPostponed = fragment != null ? fragment.isPostponed() : false;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO0oo() {
        for (Oooo0 next : this.pendingOperations) {
            if (next.cWbN6pumKk() == SpecialEffectsController$Operation$LifecycleImpact.ADDING) {
                View requireView = next.R7N8DF4OVS().requireView();
                C8255OooO0o0.OooOO0o(requireView, "fragment.requireView()");
                Oooo000 oooo000 = SpecialEffectsController$Operation$State.Companion;
                int visibility = requireView.getVisibility();
                oooo000.getClass();
                next.OooO0O0(Oooo000.Wja3o2vx62(visibility), SpecialEffectsController$Operation$LifecycleImpact.NONE);
            }
        }
    }

    public final void OyIbF7L6XB() {
        if (!this.isContainerPostponed) {
            ViewGroup viewGroup = this.container;
            int i = C1550OoooOo0.HISPj7KHQ7;
            if (!viewGroup.isAttachedToWindow()) {
                OooO0O0();
                this.operationDirectionIsPop = false;
                return;
            }
            synchronized (this.pendingOperations) {
                try {
                    if (!this.pendingOperations.isEmpty()) {
                        ArrayList o0000ooO = OooOO0.o0000ooO(this.runningOperations);
                        this.runningOperations.clear();
                        Iterator it2 = o0000ooO.iterator();
                        while (it2.hasNext()) {
                            Oooo0 oooo0 = (Oooo0) it2.next();
                            if (OooOO0O.OoooOo0(2)) {
                                Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + oooo0);
                            }
                            oooo0.Wja3o2vx62();
                            if (!oooo0.OyIbF7L6XB()) {
                                this.runningOperations.add(oooo0);
                            }
                        }
                        OooO0oo();
                        ArrayList o0000ooO2 = OooOO0.o0000ooO(this.pendingOperations);
                        this.pendingOperations.clear();
                        this.runningOperations.addAll(o0000ooO2);
                        if (OooOO0O.OoooOo0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                        }
                        Iterator it3 = o0000ooO2.iterator();
                        while (it3.hasNext()) {
                            ((Oooo0) it3.next()).OooO0OO();
                        }
                        SJowARcXwM(o0000ooO2, this.operationDirectionIsPop);
                        this.operationDirectionIsPop = false;
                        if (OooOO0O.OoooOo0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Finished executing pending operations");
                        }
                    }
                    Unit unit = Unit.INSTANCE;
                } finally {
                }
            }
        }
    }

    public final void R7N8DF4OVS(OooOOO oooOOO) {
        C8255OooO0o0.OooOOO0(oooOOO, "fragmentStateManager");
        if (OooOO0O.OoooOo0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing remove operation for fragment " + oooOOO.OooO0O0());
        }
        eyd3OXAZgV(SpecialEffectsController$Operation$State.REMOVED, SpecialEffectsController$Operation$LifecycleImpact.REMOVING, oooOOO);
    }

    public abstract void SJowARcXwM(ArrayList arrayList, boolean z);

    public final void cWbN6pumKk(OooOOO oooOOO) {
        C8255OooO0o0.OooOOO0(oooOOO, "fragmentStateManager");
        if (OooOO0O.OoooOo0(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Enqueuing show operation for fragment " + oooOOO.OooO0O0());
        }
        eyd3OXAZgV(SpecialEffectsController$Operation$State.VISIBLE, SpecialEffectsController$Operation$LifecycleImpact.NONE, oooOOO);
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o000OoOO.eyd3OXAZgV, java.lang.Object] */
    public final void eyd3OXAZgV(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, OooOOO oooOOO) {
        synchronized (this.pendingOperations) {
            ? obj = new Object();
            Fragment OooO0O0 = oooOOO.OooO0O0();
            C8255OooO0o0.OooOO0o(OooO0O0, "fragmentStateManager.fragment");
            Oooo0 OooO00o = OooO00o(OooO0O0);
            if (OooO00o != null) {
                OooO00o.OooO0O0(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact);
                return;
            }
            C0367OooOOo0 oooOOo0 = new C0367OooOOo0(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact, oooOOO, obj);
            this.pendingOperations.add(oooOOo0);
            oooOOo0.HISPj7KHQ7(new C1850OooOooo(this, oooOOo0, 0));
            oooOOo0.HISPj7KHQ7(new C1850OooOooo(this, oooOOo0, 1));
            Unit unit = Unit.INSTANCE;
        }
    }
}
