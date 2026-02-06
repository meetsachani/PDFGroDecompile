package androidx.navigation.fragment;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.HISPj7KHQ7;
import androidx.fragment.app.OooOO0O;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.InitializerViewModelFactoryBuilder;
import androidx.navigation.DxDJysLV5r;
import androidx.navigation.OooO00o;
import androidx.navigation.cWbN6pumKk;
import androidx.navigation.eyd3OXAZgV;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00.Wja3o2vx62;
import oOOO0O0O.o000ooo0.C1838OooOOo;
import oOOO0O0O.o000ooo0.C1840OooOOoo;
import oOOO0O0O.o000ooo0.OooOo00;
import oOOO0O0O.o00OOOo.OooO0O0;
import oOOO0O0O.o00OOOo.OyIbF7L6XB;
import oOOO0O0O.o00OOOo.SJowARcXwM;
import oOOO0O0O.oO0oO0.C8182OooOOOo;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;
import oOOO0O0O.oO0oOOoo.C8309OooO;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oO0oOOoo.C8318OooOO0;
import oOOO0O0O.oOooo0o.C3499OooOOO0;
import oOOO0O0O.oOooo0o.C3510OooOoO0;

@C3510OooOoO0("fragment")
public class FragmentNavigator extends OooO00o {
    private static final SJowARcXwM Companion = new Object();
    private static final String KEY_SAVED_IDS = "androidx-nav-fragment:navigator:savedIds";
    private static final String TAG = "FragmentNavigator";
    private final int containerId;
    private final Context context;
    private final OooOO0O fragmentManager;
    private final LifecycleEventObserver fragmentObserver = new Wja3o2vx62(this, 1);
    /* access modifiers changed from: private */
    public final Function1<eyd3OXAZgV, LifecycleEventObserver> fragmentViewObserver = new FragmentNavigator$fragmentViewObserver$1(this);
    private final List<Pair<String, Boolean>> pendingOps = new ArrayList();
    private final Set<String> savedIds = new LinkedHashSet();

    public static final class ClearEntryStateViewModel extends ViewModel {
        public WeakReference o0000OO0;

        public final void onCleared() {
            super.onCleared();
            WeakReference weakReference = this.o0000OO0;
            if (weakReference != null) {
                Function0 function0 = (Function0) weakReference.get();
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            }
            C8255OooO0o0.Ooooo00("completeTransition");
            throw null;
        }
    }

    public FragmentNavigator(Context context2, OooOO0O oooOO0O, int i) {
        this.context = context2;
        this.fragmentManager = oooOO0O;
        this.containerId = i;
    }

    public static boolean OooO() {
        return Log.isLoggable("FragmentManager", 2) || Log.isLoggable(TAG, 2);
    }

    public static void OooO0OO(DxDJysLV5r dxDJysLV5r, FragmentNavigator fragmentNavigator, OooOO0O oooOO0O, Fragment fragment) {
        Object obj;
        C8255OooO0o0.OooOOO0(fragmentNavigator, "this$0");
        C8255OooO0o0.OooOOO0(oooOO0O, "<anonymous parameter 0>");
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        List list = (List) dxDJysLV5r.HISPj7KHQ7().getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            if (C8255OooO0o0.OooO0o(((eyd3OXAZgV) obj).BsUTWEAMAI(), fragment.getTag())) {
                break;
            }
        }
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) obj;
        if (OooO()) {
            Log.v(TAG, "Attaching fragment " + fragment + " associated with entry " + eyd3oxazgv + " to FragmentManager " + fragmentNavigator.fragmentManager);
        }
        if (eyd3oxazgv != null) {
            fragment.getViewLifecycleOwnerLiveData().observe(fragment, new OooO0O0(new FragmentNavigator$attachObservers$1(fragmentNavigator, fragment, eyd3oxazgv)));
            fragment.getLifecycle().addObserver(fragmentNavigator.fragmentObserver);
            fragmentNavigator.OooO0o(fragment, eyd3oxazgv, dxDJysLV5r);
        }
    }

    public static void OooO0o0(FragmentNavigator fragmentNavigator, String str, boolean z, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            C8182OooOOOo.oo0o0Oo(new FragmentNavigator$addPendingOps$1(str), fragmentNavigator.pendingOps);
        }
        fragmentNavigator.pendingOps.add(new Pair(str, Boolean.valueOf(z)));
    }

    public final void BsUTWEAMAI(List list, C3499OooOOO0 oooOOO0) {
        if (this.fragmentManager.Ooooo0o()) {
            Log.i(TAG, "Ignoring navigate() call: FragmentManager has already saved its state");
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) it2.next();
            boolean isEmpty = ((List) Wja3o2vx62().HISPj7KHQ7().getValue()).isEmpty();
            if (oooOOO0 == null || isEmpty || !oooOOO0.OooO0OO() || !this.savedIds.remove(eyd3oxazgv.BsUTWEAMAI())) {
                HISPj7KHQ7 OooO0oO = OooO0oO(eyd3oxazgv, oooOOO0);
                if (!isEmpty) {
                    eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) OooOO0.o0000O((List) Wja3o2vx62().HISPj7KHQ7().getValue());
                    if (eyd3oxazgv2 != null) {
                        OooO0o0(this, eyd3oxazgv2.BsUTWEAMAI(), false, 6);
                    }
                    OooO0o0(this, eyd3oxazgv.BsUTWEAMAI(), false, 6);
                    String BsUTWEAMAI = eyd3oxazgv.BsUTWEAMAI();
                    if (OooO0oO.SJowARcXwM) {
                        OooO0oO.cWbN6pumKk = true;
                        OooO0oO.OyIbF7L6XB = BsUTWEAMAI;
                    } else {
                        throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
                    }
                }
                OooO0oO.R7N8DF4OVS(false);
                if (OooO()) {
                    Log.v(TAG, "Calling pushWithTransition via navigate() on entry " + eyd3oxazgv);
                }
                Wja3o2vx62().OooO0O0(eyd3oxazgv);
            } else {
                OooOO0O oooOO0O = this.fragmentManager;
                String BsUTWEAMAI2 = eyd3oxazgv.BsUTWEAMAI();
                oooOO0O.getClass();
                oooOO0O.OooOoO0(new C1840OooOOoo(oooOO0O, BsUTWEAMAI2), false);
                Wja3o2vx62().OooO0O0(eyd3oxazgv);
            }
        }
    }

    public final cWbN6pumKk HISPj7KHQ7() {
        return new cWbN6pumKk(this);
    }

    public final void OooO00o(eyd3OXAZgV eyd3oxazgv, boolean z) {
        int i;
        eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv;
        boolean z2 = z;
        C8255OooO0o0.OooOOO0(eyd3oxazgv2, "popUpTo");
        if (this.fragmentManager.Ooooo0o()) {
            Log.i(TAG, "Ignoring popBackStack() call: FragmentManager has already saved its state");
            return;
        }
        List list = (List) Wja3o2vx62().HISPj7KHQ7().getValue();
        int indexOf = list.indexOf(eyd3oxazgv2);
        List subList = list.subList(indexOf, list.size());
        eyd3OXAZgV eyd3oxazgv3 = (eyd3OXAZgV) OooOO0.o00000oO(list);
        eyd3OXAZgV eyd3oxazgv4 = (eyd3OXAZgV) OooOO0.o0000O00(indexOf - 1, list);
        if (eyd3oxazgv4 != null) {
            OooO0o0(this, eyd3oxazgv4.BsUTWEAMAI(), false, 6);
        }
        Iterable iterable = subList;
        ArrayList arrayList = new ArrayList();
        for (Object next : iterable) {
            eyd3OXAZgV eyd3oxazgv5 = (eyd3OXAZgV) next;
            C8318OooOO0 cWbN6pumKk = C8313OooO0Oo.cWbN6pumKk(OooOO0.o000000(this.pendingOps), FragmentNavigator$popBackStack$1$1.INSTANCE);
            String BsUTWEAMAI = eyd3oxazgv5.BsUTWEAMAI();
            C8309OooO oooO = new C8309OooO(cWbN6pumKk);
            int i2 = 0;
            while (true) {
                if (!oooO.hasNext()) {
                    i = -1;
                    break;
                }
                Object next2 = oooO.next();
                if (i2 < 0) {
                    oOOO0O0O.oO0oO0.OooOO0O.o00oO0O();
                    throw null;
                } else if (C8255OooO0o0.OooO0o(BsUTWEAMAI, next2)) {
                    i = i2;
                    break;
                } else {
                    i2++;
                }
            }
            if ((i >= 0) || !C8255OooO0o0.OooO0o(eyd3oxazgv5.BsUTWEAMAI(), eyd3oxazgv3.BsUTWEAMAI())) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            OooO0o0(this, ((eyd3OXAZgV) it2.next()).BsUTWEAMAI(), true, 4);
        }
        if (z2) {
            for (eyd3OXAZgV eyd3oxazgv6 : OooOO0.o0000OoO(iterable)) {
                if (C8255OooO0o0.OooO0o(eyd3oxazgv6, eyd3oxazgv3)) {
                    Log.i(TAG, "FragmentManager cannot save the state of the initial destination " + eyd3oxazgv6);
                } else {
                    OooOO0O oooOO0O = this.fragmentManager;
                    String BsUTWEAMAI2 = eyd3oxazgv6.BsUTWEAMAI();
                    oooOO0O.getClass();
                    oooOO0O.OooOoO0(new OooOo00(oooOO0O, BsUTWEAMAI2), false);
                    this.savedIds.add(eyd3oxazgv6.BsUTWEAMAI());
                }
            }
        } else {
            OooOO0O oooOO0O2 = this.fragmentManager;
            String BsUTWEAMAI3 = eyd3oxazgv.BsUTWEAMAI();
            oooOO0O2.getClass();
            oooOO0O2.OooOoO0(new C1838OooOOo(oooOO0O2, BsUTWEAMAI3, -1), false);
        }
        if (OooO()) {
            Log.v(TAG, "Calling popWithTransition via popBackStack() on entry " + eyd3oxazgv2 + " with savedState " + z2);
        }
        Wja3o2vx62().SJowARcXwM(eyd3oxazgv2, z2);
    }

    public final void OooO0o(Fragment fragment, eyd3OXAZgV eyd3oxazgv, DxDJysLV5r dxDJysLV5r) {
        C8255OooO0o0.OooOOO0(fragment, "fragment");
        ViewModelStore viewModelStore = fragment.getViewModelStore();
        C8255OooO0o0.OooOO0o(viewModelStore, "fragment.viewModelStore");
        InitializerViewModelFactoryBuilder initializerViewModelFactoryBuilder = new InitializerViewModelFactoryBuilder();
        Class cls = ClearEntryStateViewModel.class;
        initializerViewModelFactoryBuilder.addInitializer(C8256OooO0oO.Wja3o2vx62(cls), FragmentNavigator$attachClearViewModel$viewModel$1$1.INSTANCE);
        ClearEntryStateViewModel clearEntryStateViewModel = (ClearEntryStateViewModel) new ViewModelProvider(viewModelStore, initializerViewModelFactoryBuilder.build(), CreationExtras.Empty.INSTANCE).get(cls);
        WeakReference weakReference = new WeakReference(new FragmentNavigator$attachClearViewModel$1(eyd3oxazgv, dxDJysLV5r, this, fragment));
        clearEntryStateViewModel.getClass();
        clearEntryStateViewModel.o0000OO0 = weakReference;
    }

    public final HISPj7KHQ7 OooO0oO(eyd3OXAZgV eyd3oxazgv, C3499OooOOO0 oooOOO0) {
        cWbN6pumKk DxDJysLV5r = eyd3oxazgv.DxDJysLV5r();
        C8255OooO0o0.OooOO0O(DxDJysLV5r, "null cannot be cast to non-null type androidx.navigation.fragment.FragmentNavigator.Destination");
        Bundle eyd3OXAZgV = eyd3oxazgv.eyd3OXAZgV();
        String OooOO0o = ((OyIbF7L6XB) DxDJysLV5r).OooOO0o();
        int i = 0;
        if (OooOO0o.charAt(0) == '.') {
            OooOO0o = this.context.getPackageName() + OooOO0o;
        }
        Fragment Wja3o2vx62 = this.fragmentManager.Oooo0o0().Wja3o2vx62(this.context.getClassLoader(), OooOO0o);
        C8255OooO0o0.OooOO0o(Wja3o2vx62, "fragmentManager.fragment…t.classLoader, className)");
        Wja3o2vx62.setArguments(eyd3OXAZgV);
        OooOO0O oooOO0O = this.fragmentManager;
        oooOO0O.getClass();
        HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7(oooOO0O);
        int HISPj7KHQ7 = oooOOO0 != null ? oooOOO0.HISPj7KHQ7() : -1;
        int Wja3o2vx622 = oooOOO0 != null ? oooOOO0.Wja3o2vx62() : -1;
        int eyd3OXAZgV2 = oooOOO0 != null ? oooOOO0.eyd3OXAZgV() : -1;
        int DxDJysLV5r2 = oooOOO0 != null ? oooOOO0.DxDJysLV5r() : -1;
        if (!(HISPj7KHQ7 == -1 && Wja3o2vx622 == -1 && eyd3OXAZgV2 == -1 && DxDJysLV5r2 == -1)) {
            if (HISPj7KHQ7 == -1) {
                HISPj7KHQ7 = 0;
            }
            if (Wja3o2vx622 == -1) {
                Wja3o2vx622 = 0;
            }
            if (eyd3OXAZgV2 == -1) {
                eyd3OXAZgV2 = 0;
            }
            if (DxDJysLV5r2 != -1) {
                i = DxDJysLV5r2;
            }
            hISPj7KHQ7.Wja3o2vx62 = HISPj7KHQ7;
            hISPj7KHQ7.eyd3OXAZgV = Wja3o2vx622;
            hISPj7KHQ7.DxDJysLV5r = eyd3OXAZgV2;
            hISPj7KHQ7.BsUTWEAMAI = i;
        }
        int i2 = this.containerId;
        String BsUTWEAMAI = eyd3oxazgv.BsUTWEAMAI();
        if (i2 != 0) {
            hISPj7KHQ7.eyd3OXAZgV(i2, Wja3o2vx62, BsUTWEAMAI, 2);
            hISPj7KHQ7.OooO0O0(Wja3o2vx62);
            hISPj7KHQ7.OooO0oO = true;
            return hISPj7KHQ7;
        }
        throw new IllegalArgumentException("Must use non-zero containerViewId");
    }

    public final List OooO0oo() {
        return this.pendingOps;
    }

    public final Bundle OyIbF7L6XB() {
        if (this.savedIds.isEmpty()) {
            return null;
        }
        return C8258OooOO0.OooO00o(new Pair(KEY_SAVED_IDS, new ArrayList(this.savedIds)));
    }

    public final void R7N8DF4OVS(DxDJysLV5r dxDJysLV5r) {
        super.R7N8DF4OVS(dxDJysLV5r);
        if (OooO()) {
            Log.v(TAG, "onAttach");
        }
        this.fragmentManager.eyd3OXAZgV(new oOOO0O0O.o00OOOo.cWbN6pumKk(dxDJysLV5r, this));
        this.fragmentManager.DxDJysLV5r(new oOOO0O0O.o00OOOo.OooO00o(dxDJysLV5r, this));
    }

    public final void SJowARcXwM(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList(KEY_SAVED_IDS);
        if (stringArrayList != null) {
            this.savedIds.clear();
            C8182OooOOOo.o0OOO0o(stringArrayList, this.savedIds);
        }
    }

    public final void cWbN6pumKk(eyd3OXAZgV eyd3oxazgv) {
        if (this.fragmentManager.Ooooo0o()) {
            Log.i(TAG, "Ignoring onLaunchSingleTop() call: FragmentManager has already saved its state");
            return;
        }
        HISPj7KHQ7 OooO0oO = OooO0oO(eyd3oxazgv, (C3499OooOOO0) null);
        List list = (List) Wja3o2vx62().HISPj7KHQ7().getValue();
        if (list.size() > 1) {
            eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) OooOO0.o0000O00(oOOO0O0O.oO0oO0.OooOO0O.o00Oo0(list) - 1, list);
            if (eyd3oxazgv2 != null) {
                OooO0o0(this, eyd3oxazgv2.BsUTWEAMAI(), false, 6);
            }
            OooO0o0(this, eyd3oxazgv.BsUTWEAMAI(), true, 4);
            OooOO0O oooOO0O = this.fragmentManager;
            String BsUTWEAMAI = eyd3oxazgv.BsUTWEAMAI();
            oooOO0O.getClass();
            oooOO0O.OooOoO0(new C1838OooOOo(oooOO0O, BsUTWEAMAI, -1), false);
            OooO0o0(this, eyd3oxazgv.BsUTWEAMAI(), false, 2);
            String BsUTWEAMAI2 = eyd3oxazgv.BsUTWEAMAI();
            if (OooO0oO.SJowARcXwM) {
                OooO0oO.cWbN6pumKk = true;
                OooO0oO.OyIbF7L6XB = BsUTWEAMAI2;
            } else {
                throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
            }
        }
        OooO0oO.R7N8DF4OVS(false);
        Wja3o2vx62().BsUTWEAMAI(eyd3oxazgv);
    }
}
