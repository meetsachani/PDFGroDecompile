package oOOO0O0O.o00OOOo;

import android.content.Context;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.OooOO0O;
import androidx.fragment.app.cWbN6pumKk;
import androidx.lifecycle.Lifecycle;
import androidx.navigation.DxDJysLV5r;
import androidx.navigation.OooO00o;
import androidx.navigation.eyd3OXAZgV;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oOooo0o.C3499OooOOO0;
import oOOO0O0O.oOooo0o.C3510OooOoO0;

@C3510OooOoO0("dialog")
public final class R7N8DF4OVS extends OooO00o {
    private static final Wja3o2vx62 Companion = new Object();
    private static final String TAG = "DialogFragmentNavigator";
    private final Context context;
    private final OooOO0O fragmentManager;
    private final BsUTWEAMAI observer = new BsUTWEAMAI(this);
    private final Set<String> restoredTagsAwaitingAttach = new LinkedHashSet();
    private final Map<String, cWbN6pumKk> transitioningFragments = new LinkedHashMap();

    public R7N8DF4OVS(Context context2, OooOO0O oooOO0O) {
        this.context = context2;
        this.fragmentManager = oooOO0O;
    }

    public static void OooO0OO(R7N8DF4OVS r7n8df4ovs, OooOO0O oooOO0O, Fragment fragment) {
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "this$0");
        C8255OooO0o0.OooOOO0(oooOO0O, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(fragment, "childFragment");
        if (C8259OooOO0O.OyIbF7L6XB(r7n8df4ovs.restoredTagsAwaitingAttach).remove(fragment.getTag())) {
            fragment.getLifecycle().addObserver(r7n8df4ovs.observer);
        }
        Map<String, cWbN6pumKk> map = r7n8df4ovs.transitioningFragments;
        C8259OooOO0O.OooO0O0(map).remove(fragment.getTag());
    }

    public final void BsUTWEAMAI(List list, C3499OooOOO0 oooOOO0) {
        if (this.fragmentManager.Ooooo0o()) {
            Log.i(TAG, "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) it2.next();
            OooO0Oo(eyd3oxazgv).show(this.fragmentManager, eyd3oxazgv.BsUTWEAMAI());
            eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) OooOO0.o0000O((List) Wja3o2vx62().HISPj7KHQ7().getValue());
            boolean o00000 = OooOO0.o00000((Iterable) Wja3o2vx62().Wja3o2vx62().getValue(), eyd3oxazgv2);
            Wja3o2vx62().OooO0O0(eyd3oxazgv);
            if (eyd3oxazgv2 != null && !o00000) {
                Wja3o2vx62().DxDJysLV5r(eyd3oxazgv2);
            }
        }
    }

    public final androidx.navigation.cWbN6pumKk HISPj7KHQ7() {
        return new androidx.navigation.cWbN6pumKk(this);
    }

    public final void OooO00o(eyd3OXAZgV eyd3oxazgv, boolean z) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "popUpTo");
        if (this.fragmentManager.Ooooo0o()) {
            Log.i(TAG, "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) Wja3o2vx62().HISPj7KHQ7().getValue();
        int indexOf = list.indexOf(eyd3oxazgv);
        for (eyd3OXAZgV BsUTWEAMAI : OooOO0.o0000OoO(list.subList(indexOf, list.size()))) {
            Fragment Oooo00O = this.fragmentManager.Oooo00O(BsUTWEAMAI.BsUTWEAMAI());
            if (Oooo00O != null) {
                ((cWbN6pumKk) Oooo00O).dismiss();
            }
        }
        OooO0o0(indexOf, eyd3oxazgv, z);
    }

    public final cWbN6pumKk OooO0Oo(eyd3OXAZgV eyd3oxazgv) {
        androidx.navigation.cWbN6pumKk DxDJysLV5r = eyd3oxazgv.DxDJysLV5r();
        C8255OooO0o0.OooOO0O(DxDJysLV5r, "null cannot be cast to non-null type androidx.navigation.fragment.DialogFragmentNavigator.Destination");
        eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) DxDJysLV5r;
        String OooOO0o = eyd3oxazgv2.OooOO0o();
        if (OooOO0o.charAt(0) == '.') {
            OooOO0o = this.context.getPackageName() + OooOO0o;
        }
        Fragment Wja3o2vx62 = this.fragmentManager.Oooo0o0().Wja3o2vx62(this.context.getClassLoader(), OooOO0o);
        C8255OooO0o0.OooOO0o(Wja3o2vx62, "fragmentManager.fragment…t.classLoader, className)");
        if (cWbN6pumKk.class.isAssignableFrom(Wja3o2vx62.getClass())) {
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) Wja3o2vx62;
            cwbn6pumkk.setArguments(eyd3oxazgv.eyd3OXAZgV());
            cwbn6pumkk.getLifecycle().addObserver(this.observer);
            this.transitioningFragments.put(eyd3oxazgv.BsUTWEAMAI(), cwbn6pumkk);
            return cwbn6pumkk;
        }
        throw new IllegalArgumentException(("Dialog destination " + eyd3oxazgv2.OooOO0o() + " is not an instance of DialogFragment").toString());
    }

    public final void OooO0o0(int i, eyd3OXAZgV eyd3oxazgv, boolean z) {
        eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) OooOO0.o0000O00(i - 1, (List) Wja3o2vx62().HISPj7KHQ7().getValue());
        boolean o00000 = OooOO0.o00000((Iterable) Wja3o2vx62().Wja3o2vx62().getValue(), eyd3oxazgv2);
        Wja3o2vx62().SJowARcXwM(eyd3oxazgv, z);
        if (eyd3oxazgv2 != null && !o00000) {
            Wja3o2vx62().DxDJysLV5r(eyd3oxazgv2);
        }
    }

    public final void R7N8DF4OVS(DxDJysLV5r dxDJysLV5r) {
        Lifecycle lifecycle;
        super.R7N8DF4OVS(dxDJysLV5r);
        for (eyd3OXAZgV eyd3oxazgv : (List) dxDJysLV5r.HISPj7KHQ7().getValue()) {
            cWbN6pumKk cwbn6pumkk = (cWbN6pumKk) this.fragmentManager.Oooo00O(eyd3oxazgv.BsUTWEAMAI());
            if (cwbn6pumkk == null || (lifecycle = cwbn6pumkk.getLifecycle()) == null) {
                this.restoredTagsAwaitingAttach.add(eyd3oxazgv.BsUTWEAMAI());
            } else {
                lifecycle.addObserver(this.observer);
            }
        }
        this.fragmentManager.eyd3OXAZgV(new C2323HISPj7KHQ7(this));
    }

    public final void cWbN6pumKk(eyd3OXAZgV eyd3oxazgv) {
        if (this.fragmentManager.Ooooo0o()) {
            Log.i(TAG, "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        cWbN6pumKk cwbn6pumkk = this.transitioningFragments.get(eyd3oxazgv.BsUTWEAMAI());
        if (cwbn6pumkk == null) {
            Fragment Oooo00O = this.fragmentManager.Oooo00O(eyd3oxazgv.BsUTWEAMAI());
            cwbn6pumkk = Oooo00O instanceof cWbN6pumKk ? (cWbN6pumKk) Oooo00O : null;
        }
        if (cwbn6pumkk != null) {
            cwbn6pumkk.getLifecycle().removeObserver(this.observer);
            cwbn6pumkk.dismiss();
        }
        OooO0Oo(eyd3oxazgv).show(this.fragmentManager, eyd3oxazgv.BsUTWEAMAI());
        Wja3o2vx62().R7N8DF4OVS(eyd3oxazgv);
    }
}
