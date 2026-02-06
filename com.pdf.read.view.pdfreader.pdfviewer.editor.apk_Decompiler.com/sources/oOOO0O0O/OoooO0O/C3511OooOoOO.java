package oOOO0O0O.oOooo0o;

import androidx.navigation.eyd3OXAZgV;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.EmptySet;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO0.C8194OooOooO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoo0.C8491OoooOO0;
import oOOO0O0O.oO0oOoo0.C8501OooooOo;
import oOOO0O0O.oO0oOoo0.C8503Oooooo0;

/* renamed from: oOOO0O0O.oOooo0o.OooOoOO  reason: case insensitive filesystem */
public abstract class C3511OooOoOO {
    private final C8491OoooOO0 _backStack;
    private final C8491OoooOO0 _transitionsInProgress;
    private final C8501OooooOo backStack;
    private final ReentrantLock backStackLock = new ReentrantLock(true);
    private boolean isNavigating;
    private final C8501OooooOo transitionsInProgress;

    public C3511OooOoOO() {
        C7031OooOo0o HISPj7KHQ7 = C8503Oooooo0.HISPj7KHQ7(EmptyList.INSTANCE);
        this._backStack = HISPj7KHQ7;
        C7031OooOo0o HISPj7KHQ72 = C8503Oooooo0.HISPj7KHQ7(EmptySet.INSTANCE);
        this._transitionsInProgress = HISPj7KHQ72;
        this.backStack = BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ7);
        this.transitionsInProgress = BsUTWEAMAI.eyd3OXAZgV(HISPj7KHQ72);
    }

    public final void BsUTWEAMAI(eyd3OXAZgV eyd3oxazgv) {
        int i;
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            ArrayList o0000ooO = OooOO0.o0000ooO((Collection) this.backStack.getValue());
            ListIterator listIterator = o0000ooO.listIterator(o0000ooO.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (C8255OooO0o0.OooO0o(((eyd3OXAZgV) listIterator.previous()).BsUTWEAMAI(), eyd3oxazgv.BsUTWEAMAI())) {
                        i = listIterator.nextIndex();
                        break;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            o0000ooO.set(i, eyd3oxazgv);
            C7031OooOo0o oooOo0o = (C7031OooOo0o) this._backStack;
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, o0000ooO);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public void DxDJysLV5r(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "entry");
        C8491OoooOO0 ooooOO0 = this._transitionsInProgress;
        Set set = (Set) ((C7031OooOo0o) ooooOO0).getValue();
        C8255OooO0o0.OooOOO0(set, "<this>");
        LinkedHashSet linkedHashSet = new LinkedHashSet(C8190OooOoO0.Wja3o2vx62(set.size()));
        boolean z = false;
        for (Object next : set) {
            boolean z2 = true;
            if (!z && C8255OooO0o0.OooO0o(next, eyd3oxazgv)) {
                z = true;
                z2 = false;
            }
            if (z2) {
                linkedHashSet.add(next);
            }
        }
        C7031OooOo0o oooOo0o = (C7031OooOo0o) ooooOO0;
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, linkedHashSet);
    }

    public final C8501OooooOo HISPj7KHQ7() {
        return this.backStack;
    }

    public void OooO00o(eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "backStackEntry");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            C8491OoooOO0 ooooOO0 = this._backStack;
            ArrayList o0000Oo0 = OooOO0.o0000Oo0(eyd3oxazgv, (Collection) ((C7031OooOo0o) ooooOO0).getValue());
            C7031OooOo0o oooOo0o = (C7031OooOo0o) ooooOO0;
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, o0000Oo0);
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void OooO0O0(eyd3OXAZgV eyd3oxazgv) {
        Iterable iterable = (Iterable) ((C7031OooOo0o) this._transitionsInProgress).getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (((eyd3OXAZgV) it2.next()) == eyd3oxazgv) {
                    Iterable<eyd3OXAZgV> iterable2 = (Iterable) this.backStack.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        for (eyd3OXAZgV eyd3oxazgv2 : iterable2) {
                            if (eyd3oxazgv2 == eyd3oxazgv) {
                                return;
                            }
                        }
                    }
                }
            }
        }
        eyd3OXAZgV eyd3oxazgv3 = (eyd3OXAZgV) OooOO0.o0000O((List) this.backStack.getValue());
        if (eyd3oxazgv3 != null) {
            C7031OooOo0o oooOo0o = (C7031OooOo0o) this._transitionsInProgress;
            LinkedHashSet Oooooo0 = C8194OooOooO.Oooooo0((Set) oooOo0o.getValue(), eyd3oxazgv3);
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, Oooooo0);
        }
        C7031OooOo0o oooOo0o2 = (C7031OooOo0o) this._transitionsInProgress;
        LinkedHashSet Oooooo02 = C8194OooOooO.Oooooo0((Set) oooOo0o2.getValue(), eyd3oxazgv);
        oooOo0o2.getClass();
        oooOo0o2.OooO0o0((Object) null, Oooooo02);
        OooO00o(eyd3oxazgv);
    }

    public final void OooO0OO(boolean z) {
        this.isNavigating = z;
    }

    public void OyIbF7L6XB(eyd3OXAZgV eyd3oxazgv) {
        C7031OooOo0o oooOo0o = (C7031OooOo0o) this._transitionsInProgress;
        LinkedHashSet Oooooo0 = C8194OooOooO.Oooooo0((Set) oooOo0o.getValue(), eyd3oxazgv);
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, Oooooo0);
    }

    public final void R7N8DF4OVS(eyd3OXAZgV eyd3oxazgv) {
        List list = (List) this.backStack.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            eyd3OXAZgV eyd3oxazgv2 = (eyd3OXAZgV) listIterator.previous();
            if (C8255OooO0o0.OooO0o(eyd3oxazgv2.BsUTWEAMAI(), eyd3oxazgv.BsUTWEAMAI())) {
                C7031OooOo0o oooOo0o = (C7031OooOo0o) this._transitionsInProgress;
                LinkedHashSet Oooooo0 = C8194OooOooO.Oooooo0(C8194OooOooO.Oooooo0((Set) oooOo0o.getValue(), eyd3oxazgv2), eyd3oxazgv);
                oooOo0o.getClass();
                oooOo0o.OooO0o0((Object) null, Oooooo0);
                BsUTWEAMAI(eyd3oxazgv);
                return;
            }
        }
        throw new NoSuchElementException("List contains no element matching the predicate.");
    }

    public void SJowARcXwM(eyd3OXAZgV eyd3oxazgv, boolean z) {
        Object obj;
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "popUpTo");
        Iterable iterable = (Iterable) ((C7031OooOo0o) this._transitionsInProgress).getValue();
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it2 = iterable.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (((eyd3OXAZgV) it2.next()) == eyd3oxazgv) {
                    Iterable<eyd3OXAZgV> iterable2 = (Iterable) this.backStack.getValue();
                    if (!(iterable2 instanceof Collection) || !((Collection) iterable2).isEmpty()) {
                        for (eyd3OXAZgV eyd3oxazgv2 : iterable2) {
                            if (eyd3oxazgv2 == eyd3oxazgv) {
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
        C7031OooOo0o oooOo0o = (C7031OooOo0o) this._transitionsInProgress;
        LinkedHashSet Oooooo0 = C8194OooOooO.Oooooo0((Set) oooOo0o.getValue(), eyd3oxazgv);
        oooOo0o.getClass();
        oooOo0o.OooO0o0((Object) null, Oooooo0);
        List list = (List) this.backStack.getValue();
        ListIterator listIterator = list.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                obj = null;
                break;
            }
            obj = listIterator.previous();
            eyd3OXAZgV eyd3oxazgv3 = (eyd3OXAZgV) obj;
            if (!C8255OooO0o0.OooO0o(eyd3oxazgv3, eyd3oxazgv) && ((List) this.backStack.getValue()).lastIndexOf(eyd3oxazgv3) < ((List) this.backStack.getValue()).lastIndexOf(eyd3oxazgv)) {
                break;
            }
        }
        eyd3OXAZgV eyd3oxazgv4 = (eyd3OXAZgV) obj;
        if (eyd3oxazgv4 != null) {
            C7031OooOo0o oooOo0o2 = (C7031OooOo0o) this._transitionsInProgress;
            LinkedHashSet Oooooo02 = C8194OooOooO.Oooooo0((Set) oooOo0o2.getValue(), eyd3oxazgv4);
            oooOo0o2.getClass();
            oooOo0o2.OooO0o0((Object) null, Oooooo02);
        }
        cWbN6pumKk(eyd3oxazgv, z);
    }

    public final C8501OooooOo Wja3o2vx62() {
        return this.transitionsInProgress;
    }

    public void cWbN6pumKk(eyd3OXAZgV eyd3oxazgv, boolean z) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "popUpTo");
        ReentrantLock reentrantLock = this.backStackLock;
        reentrantLock.lock();
        try {
            C8491OoooOO0 ooooOO0 = this._backStack;
            ArrayList arrayList = new ArrayList();
            Iterator it2 = ((Iterable) ((C7031OooOo0o) ooooOO0).getValue()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (!(!C8255OooO0o0.OooO0o((eyd3OXAZgV) next, eyd3oxazgv))) {
                    break;
                }
                arrayList.add(next);
            }
            C7031OooOo0o oooOo0o = (C7031OooOo0o) ooooOO0;
            oooOo0o.getClass();
            oooOo0o.OooO0o0((Object) null, arrayList);
            Unit unit = Unit.INSTANCE;
            reentrantLock.unlock();
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.isNavigating;
    }
}
