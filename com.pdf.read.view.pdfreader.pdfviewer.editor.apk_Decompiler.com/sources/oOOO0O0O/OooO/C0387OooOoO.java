package oOOO0O0O.OooO;

import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import oOOO0O0O.OooOo0.C0450Wja3o2vx62;
import oOOO0O0O.OooOo0.C0451cWbN6pumKk;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.OooO.OooOoO  reason: case insensitive filesystem */
public abstract class C0387OooOoO implements Cloneable {
    private static ThreadLocal<C0450Wja3o2vx62> A = new ThreadLocal<>();
    private static final int[] h = {2, 1, 3, 4};
    private static final C0381OooOOo i = new Object();
    private ViewGroup B = null;
    private int C = 0;
    private boolean D = false;
    private boolean E = false;
    private ArrayList<C0388OooOoO0> F = null;
    private ArrayList<Animator> G = new ArrayList<>();
    private OooOo H;
    private C0450Wja3o2vx62 I;
    private C0381OooOOo J = i;
    private String j = getClass().getName();
    private long k = -1;
    private TimeInterpolator l = null;
    private ArrayList<String> m = null;
    private ArrayList<Class> n = null;
    private ArrayList<Integer> o = null;
    public final ArrayList o0000OO = new ArrayList();
    public long o0000OO0 = -1;
    public final ArrayList o0000OOO = new ArrayList();
    public C0393OooOooo o0000OOo = null;
    public final ArrayList o0000Oo = new ArrayList();
    public final boolean o0000Oo0 = false;
    private ArrayList<View> p = null;
    private ArrayList<Class> q = null;
    private ArrayList<String> r = null;
    private ArrayList<Integer> s = null;
    private ArrayList<View> t = null;
    private ArrayList<Class> u = null;
    private C0395Oooo00o v = new C0395Oooo00o();
    private C0395Oooo00o w = new C0395Oooo00o();
    private int[] x = h;
    private ArrayList<C0394Oooo00O> y;
    private ArrayList<C0394Oooo00O> z;

    public static void OooO0Oo(C0395Oooo00o oooo00o, View view, C0394Oooo00O oooo00O) {
        oooo00o.HISPj7KHQ7.put(view, oooo00O);
        int id = view.getId();
        if (id >= 0) {
            SparseArray sparseArray = oooo00o.Wja3o2vx62;
            if (sparseArray.indexOfKey(id) >= 0) {
                sparseArray.put(id, (Object) null);
            } else {
                sparseArray.put(id, view);
            }
        }
        String Wja3o2vx62 = C0456R7N8DF4OVS.Wja3o2vx62(view);
        if (Wja3o2vx62 != null) {
            C0450Wja3o2vx62 wja3o2vx62 = oooo00o.DxDJysLV5r;
            if (wja3o2vx62.containsKey(Wja3o2vx62)) {
                wja3o2vx62.put(Wja3o2vx62, (Object) null);
            } else {
                wja3o2vx62.put(Wja3o2vx62, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                C0451cWbN6pumKk cwbn6pumkk = oooo00o.eyd3OXAZgV;
                if (cwbn6pumkk.cWbN6pumKk(itemIdAtPosition) >= 0) {
                    View view2 = (View) cwbn6pumkk.BsUTWEAMAI(itemIdAtPosition);
                    if (view2 != null) {
                        C0456R7N8DF4OVS.R7N8DF4OVS(view2, false);
                        cwbn6pumkk.OyIbF7L6XB(itemIdAtPosition, (Object) null);
                        return;
                    }
                    return;
                }
                C0456R7N8DF4OVS.R7N8DF4OVS(view, true);
                cwbn6pumkk.OyIbF7L6XB(itemIdAtPosition, view);
            }
        }
    }

    public static boolean OooOO0(C0394Oooo00O oooo00O, C0394Oooo00O oooo00O2, String str) {
        Object obj = oooo00O.HISPj7KHQ7.get(str);
        Object obj2 = oooo00O2.HISPj7KHQ7.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return !obj.equals(obj2);
    }

    public static C0450Wja3o2vx62 Oooo0O0() {
        C0450Wja3o2vx62 wja3o2vx62 = A.get();
        if (wja3o2vx62 != null) {
            return wja3o2vx62;
        }
        C0450Wja3o2vx62 wja3o2vx622 = new C0450Wja3o2vx62();
        A.set(wja3o2vx622);
        return wja3o2vx622;
    }

    public void BsUTWEAMAI(TimeInterpolator timeInterpolator) {
        this.l = timeInterpolator;
    }

    public void DxDJysLV5r(long j2) {
        this.o0000OO0 = j2;
    }

    public Animator HISPj7KHQ7(ViewGroup viewGroup, C0394Oooo00O oooo00O, C0394Oooo00O oooo00O2) {
        return null;
    }

    public boolean OooO(C0394Oooo00O oooo00O, C0394Oooo00O oooo00O2) {
        if (oooo00O == null || oooo00O2 == null) {
            return false;
        }
        String[] OooOO0O = OooOO0O();
        if (OooOO0O != null) {
            int length = OooOO0O.length;
            int i2 = 0;
            while (i2 < length) {
                if (!OooOO0(oooo00O, oooo00O2, OooOO0O[i2])) {
                    i2++;
                }
            }
            return false;
        }
        for (String OooOO0 : oooo00O.HISPj7KHQ7.keySet()) {
            if (OooOO0(oooo00O, oooo00O2, OooOO0)) {
            }
        }
        return false;
        return true;
    }

    public void OooO00o(OooOo oooOo) {
        this.H = oooOo;
    }

    public void OooO0O0(C0388OooOoO0 oooOoO0) {
        if (this.F == null) {
            this.F = new ArrayList<>();
        }
        this.F.add(oooOoO0);
    }

    public abstract void OooO0OO(C0394Oooo00O oooo00O);

    public final void OooO0o(C0450Wja3o2vx62 wja3o2vx62, C0450Wja3o2vx62 wja3o2vx622, C0450Wja3o2vx62 wja3o2vx623, C0450Wja3o2vx62 wja3o2vx624) {
        View view;
        int size = wja3o2vx623.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view2 = (View) wja3o2vx623.valueAt(i2);
            if (view2 != null && OooO0oo(view2) && (view = (View) wja3o2vx624.get(wja3o2vx623.keyAt(i2))) != null && OooO0oo(view)) {
                C0394Oooo00O oooo00O = (C0394Oooo00O) wja3o2vx62.get(view2);
                C0394Oooo00O oooo00O2 = (C0394Oooo00O) wja3o2vx622.get(view);
                if (!(oooo00O == null || oooo00O2 == null)) {
                    this.y.add(oooo00O);
                    this.z.add(oooo00O2);
                    wja3o2vx62.remove(view2);
                    wja3o2vx622.remove(view);
                }
            }
        }
    }

    public final void OooO0o0(C0450Wja3o2vx62 wja3o2vx62, C0450Wja3o2vx62 wja3o2vx622) {
        C0394Oooo00O oooo00O;
        View view;
        for (int size = wja3o2vx62.size() - 1; size >= 0; size--) {
            View view2 = (View) wja3o2vx62.keyAt(size);
            if (!(view2 == null || !OooO0oo(view2) || (oooo00O = (C0394Oooo00O) wja3o2vx622.remove(view2)) == null || (view = oooo00O.Wja3o2vx62) == null || !OooO0oo(view))) {
                this.y.add((C0394Oooo00O) wja3o2vx62.removeAt(size));
                this.z.add(oooo00O);
            }
        }
    }

    public final void OooO0oO(boolean z2) {
        C0395Oooo00o oooo00o;
        if (z2) {
            this.v.HISPj7KHQ7.clear();
            this.v.Wja3o2vx62.clear();
            oooo00o = this.v;
        } else {
            this.w.HISPj7KHQ7.clear();
            this.w.Wja3o2vx62.clear();
            oooo00o = this.w;
        }
        oooo00o.eyd3OXAZgV.HISPj7KHQ7();
    }

    public final boolean OooO0oo(View view) {
        ArrayList<Class> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.o;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.p;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class> arrayList5 = this.q;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i2 = 0; i2 < size; i2++) {
                if (this.q.get(i2).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.r != null) {
            int i3 = C0456R7N8DF4OVS.HISPj7KHQ7;
            if (view.getTransitionName() != null && this.r.contains(view.getTransitionName())) {
                return false;
            }
        }
        ArrayList arrayList6 = this.o0000OO;
        int size2 = arrayList6.size();
        ArrayList arrayList7 = this.o0000OOO;
        if ((size2 == 0 && arrayList7.size() == 0 && (((arrayList = this.n) == null || arrayList.isEmpty()) && ((arrayList2 = this.m) == null || arrayList2.isEmpty()))) || arrayList6.contains(Integer.valueOf(id)) || arrayList7.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList8 = this.m;
        if (arrayList8 != null) {
            int i4 = C0456R7N8DF4OVS.HISPj7KHQ7;
            if (arrayList8.contains(view.getTransitionName())) {
                return true;
            }
        }
        if (this.n != null) {
            for (int i5 = 0; i5 < this.n.size(); i5++) {
                if (this.n.get(i5).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String[] OooOO0O() {
        return null;
    }

    public void OooOO0o() {
    }

    public void OooOOO(long j2) {
        this.k = j2;
    }

    public final C0394Oooo00O OooOOO0(View view, boolean z2) {
        C0393OooOooo oooOooo = this.o0000OOo;
        if (oooOooo != null) {
            return oooOooo.OooOOO0(view, z2);
        }
        ArrayList<C0394Oooo00O> arrayList = z2 ? this.y : this.z;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            }
            C0394Oooo00O oooo00O = arrayList.get(i2);
            if (oooo00O == null) {
                return null;
            }
            if (oooo00O.Wja3o2vx62 == view) {
                break;
            }
            i2++;
        }
        if (i2 < 0) {
            return null;
        }
        return (z2 ? this.z : this.y).get(i2);
    }

    public void OooOOOO(View view) {
        this.o0000OOO.add(view);
    }

    public void OooOOOo(C0388OooOoO0 oooOoO0) {
        ArrayList<C0388OooOoO0> arrayList = this.F;
        if (arrayList != null) {
            arrayList.remove(oooOoO0);
            if (this.F.size() == 0) {
                this.F = null;
            }
        }
    }

    public final void OooOOo(C0450Wja3o2vx62 wja3o2vx62, C0450Wja3o2vx62 wja3o2vx622) {
        for (int i2 = 0; i2 < wja3o2vx62.size(); i2++) {
            C0394Oooo00O oooo00O = (C0394Oooo00O) wja3o2vx62.valueAt(i2);
            if (OooO0oo(oooo00O.Wja3o2vx62)) {
                this.y.add(oooo00O);
                this.z.add((Object) null);
            }
        }
        for (int i3 = 0; i3 < wja3o2vx622.size(); i3++) {
            C0394Oooo00O oooo00O2 = (C0394Oooo00O) wja3o2vx622.valueAt(i3);
            if (OooO0oo(oooo00O2.Wja3o2vx62)) {
                this.z.add(oooo00O2);
                this.y.add((Object) null);
            }
        }
    }

    public abstract void OooOOo0(C0394Oooo00O oooo00O);

    public final long OooOOoo() {
        return this.k;
    }

    public void OooOo(View view) {
        if (!this.E) {
            C0450Wja3o2vx62 Oooo0O0 = Oooo0O0();
            int size = Oooo0O0.size();
            OooO0OO BsUTWEAMAI = eyd3OXAZgV.BsUTWEAMAI(view);
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                C0386OooOo0o oooOo0o = (C0386OooOo0o) Oooo0O0.valueAt(size);
                if (oooOo0o.HISPj7KHQ7 != null && BsUTWEAMAI.equals(oooOo0o.DxDJysLV5r)) {
                    C5505OooOOO0.OooOoo((Animator) Oooo0O0.keyAt(size));
                }
            }
            ArrayList<C0388OooOoO0> arrayList = this.F;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.F.clone();
                int size2 = arrayList2.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    ((C0388OooOoO0) arrayList2.get(i2)).b();
                }
            }
            this.D = true;
        }
    }

    public final void OooOo0(View view, boolean z2) {
        if (view != null) {
            int id = view.getId();
            ArrayList<Integer> arrayList = this.o;
            if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
                ArrayList<View> arrayList2 = this.p;
                if (arrayList2 == null || !arrayList2.contains(view)) {
                    ArrayList<Class> arrayList3 = this.q;
                    if (arrayList3 != null) {
                        int size = arrayList3.size();
                        int i2 = 0;
                        while (i2 < size) {
                            if (!this.q.get(i2).isInstance(view)) {
                                i2++;
                            } else {
                                return;
                            }
                        }
                    }
                    if (view.getParent() instanceof ViewGroup) {
                        C0394Oooo00O oooo00O = new C0394Oooo00O();
                        oooo00O.Wja3o2vx62 = view;
                        if (z2) {
                            OooO0OO(oooo00O);
                        } else {
                            OooOOo0(oooo00O);
                        }
                        oooo00O.eyd3OXAZgV.add(this);
                        OooOo0O(oooo00O);
                        OooO0Oo(z2 ? this.v : this.w, view, oooo00O);
                    }
                    if (view instanceof ViewGroup) {
                        ArrayList<Integer> arrayList4 = this.s;
                        if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                            ArrayList<View> arrayList5 = this.t;
                            if (arrayList5 == null || !arrayList5.contains(view)) {
                                ArrayList<Class> arrayList6 = this.u;
                                if (arrayList6 != null) {
                                    int size2 = arrayList6.size();
                                    int i3 = 0;
                                    while (i3 < size2) {
                                        if (!this.u.get(i3).isInstance(view)) {
                                            i3++;
                                        } else {
                                            return;
                                        }
                                    }
                                }
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int i4 = 0; i4 < viewGroup.getChildCount(); i4++) {
                                    OooOo0(viewGroup.getChildAt(i4), z2);
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    public void OooOo00(View view) {
        this.o0000OOO.remove(view);
    }

    public void OooOo0O(C0394Oooo00O oooo00O) {
    }

    public final TimeInterpolator OooOo0o() {
        return this.l;
    }

    public void OooOoO(View view) {
        if (this.D) {
            if (!this.E) {
                C0450Wja3o2vx62 Oooo0O0 = Oooo0O0();
                int size = Oooo0O0.size();
                OooO0OO BsUTWEAMAI = eyd3OXAZgV.BsUTWEAMAI(view);
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    C0386OooOo0o oooOo0o = (C0386OooOo0o) Oooo0O0.valueAt(size);
                    if (oooOo0o.HISPj7KHQ7 != null && BsUTWEAMAI.equals(oooOo0o.DxDJysLV5r)) {
                        C5505OooOOO0.Oooo00O((Animator) Oooo0O0.keyAt(size));
                    }
                }
                ArrayList<C0388OooOoO0> arrayList = this.F;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.F.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((C0388OooOoO0) arrayList2.get(i2)).c();
                    }
                }
            }
            this.D = false;
        }
    }

    public void OooOoO0() {
        OooOoo();
        C0450Wja3o2vx62 Oooo0O0 = Oooo0O0();
        Iterator<Animator> it2 = this.G.iterator();
        while (it2.hasNext()) {
            Animator next = it2.next();
            if (Oooo0O0.containsKey(next)) {
                OooOoo();
                if (next != null) {
                    next.addListener(new SJowARcXwM(1, (Object) this, (Object) Oooo0O0));
                    long j2 = this.o0000OO0;
                    if (j2 >= 0) {
                        next.setDuration(j2);
                    }
                    long j3 = this.k;
                    if (j3 >= 0) {
                        next.setStartDelay(j3);
                    }
                    TimeInterpolator timeInterpolator = this.l;
                    if (timeInterpolator != null) {
                        next.setInterpolator(timeInterpolator);
                    }
                    next.addListener(new C0385OooOo0O(this, 0));
                    next.start();
                }
            }
        }
        this.G.clear();
        OooOooO();
    }

    public final ArrayList OooOoOO() {
        return this.m;
    }

    public final void OooOoo() {
        if (this.C == 0) {
            ArrayList<C0388OooOoO0> arrayList = this.F;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.F.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((C0388OooOoO0) arrayList2.get(i2)).d();
                }
            }
            this.E = false;
        }
        this.C++;
    }

    public final ArrayList OooOoo0() {
        return this.n;
    }

    public final void OooOooO() {
        int i2 = this.C - 1;
        this.C = i2;
        if (i2 == 0) {
            ArrayList<C0388OooOoO0> arrayList = this.F;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.F.clone();
                int size = arrayList2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    ((C0388OooOoO0) arrayList2.get(i3)).HISPj7KHQ7(this);
                }
            }
            for (int i4 = 0; i4 < this.v.eyd3OXAZgV.OooO00o(); i4++) {
                View view = (View) this.v.eyd3OXAZgV.OooO0O0(i4);
                if (view != null) {
                    int i5 = C0456R7N8DF4OVS.HISPj7KHQ7;
                    view.setHasTransientState(false);
                }
            }
            for (int i6 = 0; i6 < this.w.eyd3OXAZgV.OooO00o(); i6++) {
                View view2 = (View) this.w.eyd3OXAZgV.OooO0O0(i6);
                if (view2 != null) {
                    int i7 = C0456R7N8DF4OVS.HISPj7KHQ7;
                    view2.setHasTransientState(false);
                }
            }
            this.E = true;
        }
    }

    public final C0381OooOOo OooOooo() {
        return this.J;
    }

    /* renamed from: Oooo0 */
    public C0387OooOoO clone() {
        try {
            C0387OooOoO oooOoO = (C0387OooOoO) super.clone();
            oooOoO.G = new ArrayList<>();
            oooOoO.v = new C0395Oooo00o();
            oooOoO.w = new C0395Oooo00o();
            oooOoO.y = null;
            oooOoO.z = null;
            return oooOoO;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final OooOo Oooo00o() {
        return this.H;
    }

    public void OyIbF7L6XB(C0381OooOOo oooOOo) {
        if (oooOOo == null) {
            oooOOo = i;
        }
        this.J = oooOOo;
    }

    public final void R7N8DF4OVS(ViewGroup viewGroup) {
        C0386OooOo0o oooOo0o;
        View view;
        View view2;
        this.y = new ArrayList<>();
        this.z = new ArrayList<>();
        C0395Oooo00o oooo00o = this.v;
        C0395Oooo00o oooo00o2 = this.w;
        C0450Wja3o2vx62 wja3o2vx62 = new C0450Wja3o2vx62(oooo00o.HISPj7KHQ7);
        C0450Wja3o2vx62 wja3o2vx622 = new C0450Wja3o2vx62(oooo00o2.HISPj7KHQ7);
        int i2 = 0;
        while (true) {
            int[] iArr = this.x;
            if (i2 >= iArr.length) {
                break;
            }
            int i3 = iArr[i2];
            if (i3 == 1) {
                OooO0o0(wja3o2vx62, wja3o2vx622);
            } else if (i3 == 2) {
                OooO0o(wja3o2vx62, wja3o2vx622, oooo00o.DxDJysLV5r, oooo00o2.DxDJysLV5r);
            } else if (i3 == 3) {
                SparseArray sparseArray = oooo00o.Wja3o2vx62;
                SparseArray sparseArray2 = oooo00o2.Wja3o2vx62;
                int size = sparseArray.size();
                for (int i4 = 0; i4 < size; i4++) {
                    View view3 = (View) sparseArray.valueAt(i4);
                    if (view3 != null && OooO0oo(view3) && (view2 = (View) sparseArray2.get(sparseArray.keyAt(i4))) != null && OooO0oo(view2)) {
                        C0394Oooo00O oooo00O = (C0394Oooo00O) wja3o2vx62.get(view3);
                        C0394Oooo00O oooo00O2 = (C0394Oooo00O) wja3o2vx622.get(view2);
                        if (!(oooo00O == null || oooo00O2 == null)) {
                            this.y.add(oooo00O);
                            this.z.add(oooo00O2);
                            wja3o2vx62.remove(view3);
                            wja3o2vx622.remove(view2);
                        }
                    }
                }
            } else if (i3 == 4) {
                C0451cWbN6pumKk cwbn6pumkk = oooo00o.eyd3OXAZgV;
                int OooO00o = cwbn6pumkk.OooO00o();
                for (int i5 = 0; i5 < OooO00o; i5++) {
                    View view4 = (View) cwbn6pumkk.OooO0O0(i5);
                    if (view4 != null && OooO0oo(view4)) {
                        View view5 = (View) oooo00o2.eyd3OXAZgV.BsUTWEAMAI(cwbn6pumkk.SJowARcXwM(i5));
                        if (view5 != null && OooO0oo(view5)) {
                            C0394Oooo00O oooo00O3 = (C0394Oooo00O) wja3o2vx62.get(view4);
                            C0394Oooo00O oooo00O4 = (C0394Oooo00O) wja3o2vx622.get(view5);
                            if (!(oooo00O3 == null || oooo00O4 == null)) {
                                this.y.add(oooo00O3);
                                this.z.add(oooo00O4);
                                wja3o2vx62.remove(view4);
                                wja3o2vx622.remove(view5);
                            }
                        }
                    }
                }
            }
            i2++;
        }
        OooOOo(wja3o2vx62, wja3o2vx622);
        C0450Wja3o2vx62 Oooo0O0 = Oooo0O0();
        int size2 = Oooo0O0.size();
        OooO0OO BsUTWEAMAI = eyd3OXAZgV.BsUTWEAMAI(viewGroup);
        while (true) {
            size2--;
            if (size2 >= 0) {
                Animator animator = (Animator) Oooo0O0.keyAt(size2);
                if (!(animator == null || (oooOo0o = (C0386OooOo0o) Oooo0O0.get(animator)) == null || (view = oooOo0o.HISPj7KHQ7) == null || !BsUTWEAMAI.equals(oooOo0o.DxDJysLV5r))) {
                    C0394Oooo00O eyd3OXAZgV = eyd3OXAZgV(view, true);
                    C0394Oooo00O OooOOO0 = OooOOO0(view, true);
                    if (!(eyd3OXAZgV == null && OooOOO0 == null) && oooOo0o.BsUTWEAMAI.OooO(oooOo0o.eyd3OXAZgV, OooOOO0)) {
                        if (animator.isRunning() || animator.isStarted()) {
                            animator.cancel();
                        } else {
                            Oooo0O0.remove(animator);
                        }
                    }
                }
            } else {
                cWbN6pumKk(viewGroup, this.v, this.w, this.y, this.z);
                OooOoO0();
                return;
            }
        }
    }

    public final void SJowARcXwM(ViewGroup viewGroup, boolean z2) {
        C0450Wja3o2vx62 wja3o2vx62;
        ArrayList<String> arrayList;
        ArrayList<Class> arrayList2;
        OooO0oO(z2);
        ArrayList arrayList3 = this.o0000OO;
        int size = arrayList3.size();
        ArrayList arrayList4 = this.o0000OOO;
        if ((size > 0 || arrayList4.size() > 0) && (((arrayList = this.m) == null || arrayList.isEmpty()) && ((arrayList2 = this.n) == null || arrayList2.isEmpty()))) {
            for (int i2 = 0; i2 < arrayList3.size(); i2++) {
                View findViewById = viewGroup.findViewById(((Integer) arrayList3.get(i2)).intValue());
                if (findViewById != null) {
                    C0394Oooo00O oooo00O = new C0394Oooo00O();
                    oooo00O.Wja3o2vx62 = findViewById;
                    if (z2) {
                        OooO0OO(oooo00O);
                    } else {
                        OooOOo0(oooo00O);
                    }
                    oooo00O.eyd3OXAZgV.add(this);
                    OooOo0O(oooo00O);
                    OooO0Oo(z2 ? this.v : this.w, findViewById, oooo00O);
                }
            }
            for (int i3 = 0; i3 < arrayList4.size(); i3++) {
                View view = (View) arrayList4.get(i3);
                C0394Oooo00O oooo00O2 = new C0394Oooo00O();
                oooo00O2.Wja3o2vx62 = view;
                if (z2) {
                    OooO0OO(oooo00O2);
                } else {
                    OooOOo0(oooo00O2);
                }
                oooo00O2.eyd3OXAZgV.add(this);
                OooOo0O(oooo00O2);
                OooO0Oo(z2 ? this.v : this.w, view, oooo00O2);
            }
        } else {
            OooOo0(viewGroup, z2);
        }
        if (!z2 && (wja3o2vx62 = this.I) != null) {
            int size2 = wja3o2vx62.size();
            ArrayList arrayList5 = new ArrayList(size2);
            for (int i4 = 0; i4 < size2; i4++) {
                arrayList5.add(this.v.DxDJysLV5r.remove((String) this.I.keyAt(i4)));
            }
            for (int i5 = 0; i5 < size2; i5++) {
                View view2 = (View) arrayList5.get(i5);
                if (view2 != null) {
                    this.v.DxDJysLV5r.put((String) this.I.valueAt(i5), view2);
                }
            }
        }
    }

    public String Wja3o2vx62(String str) {
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
        OooOO0O.append(getClass().getSimpleName());
        OooOO0O.append("@");
        OooOO0O.append(Integer.toHexString(hashCode()));
        OooOO0O.append(": ");
        String sb = OooOO0O.toString();
        if (this.o0000OO0 != -1) {
            sb = C2371HISPj7KHQ7.OooO0o(C2371HISPj7KHQ7.OooOO0o(sb, "dur("), this.o0000OO0, ") ");
        }
        if (this.k != -1) {
            sb = C2371HISPj7KHQ7.OooO0o(C2371HISPj7KHQ7.OooOO0o(sb, "dly("), this.k, ") ");
        }
        if (this.l != null) {
            StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(sb, "interp(");
            OooOO0o.append(this.l);
            OooOO0o.append(") ");
            sb = OooOO0o.toString();
        }
        ArrayList arrayList = this.o0000OO;
        int size = arrayList.size();
        ArrayList arrayList2 = this.o0000OOO;
        if (size <= 0 && arrayList2.size() <= 0) {
            return sb;
        }
        String OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(sb, "tgts(");
        if (arrayList.size() > 0) {
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                if (i2 > 0) {
                    OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(OyIbF7L6XB, ", ");
                }
                StringBuilder OooOO0O2 = C2371HISPj7KHQ7.OooOO0O(OyIbF7L6XB);
                OooOO0O2.append(arrayList.get(i2));
                OyIbF7L6XB = OooOO0O2.toString();
            }
        }
        if (arrayList2.size() > 0) {
            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                if (i3 > 0) {
                    OyIbF7L6XB = C2371HISPj7KHQ7.OyIbF7L6XB(OyIbF7L6XB, ", ");
                }
                StringBuilder OooOO0O3 = C2371HISPj7KHQ7.OooOO0O(OyIbF7L6XB);
                OooOO0O3.append(arrayList2.get(i3));
                OyIbF7L6XB = OooOO0O3.toString();
            }
        }
        return C2371HISPj7KHQ7.OyIbF7L6XB(OyIbF7L6XB, ")");
    }

    public void cWbN6pumKk(ViewGroup viewGroup, C0395Oooo00o oooo00o, C0395Oooo00o oooo00o2, ArrayList arrayList, ArrayList arrayList2) {
        int i2;
        Animator animator;
        C0394Oooo00O oooo00O;
        View view;
        Animator animator2;
        C0394Oooo00O oooo00O2;
        C0450Wja3o2vx62 Oooo0O0 = Oooo0O0();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            C0394Oooo00O oooo00O3 = (C0394Oooo00O) arrayList.get(i3);
            C0394Oooo00O oooo00O4 = (C0394Oooo00O) arrayList2.get(i3);
            if (oooo00O3 != null && !oooo00O3.eyd3OXAZgV.contains(this)) {
                oooo00O3 = null;
            }
            if (oooo00O4 != null && !oooo00O4.eyd3OXAZgV.contains(this)) {
                oooo00O4 = null;
            }
            if (!(oooo00O3 == null && oooo00O4 == null) && (oooo00O3 == null || oooo00O4 == null || OooO(oooo00O3, oooo00O4))) {
                Animator HISPj7KHQ7 = HISPj7KHQ7(viewGroup, oooo00O3, oooo00O4);
                if (HISPj7KHQ7 != null) {
                    if (oooo00O4 != null) {
                        View view2 = oooo00O4.Wja3o2vx62;
                        String[] OooOO0O = OooOO0O();
                        if (view2 != null && OooOO0O != null && OooOO0O.length > 0) {
                            C0394Oooo00O oooo00O5 = new C0394Oooo00O();
                            oooo00O5.Wja3o2vx62 = view2;
                            C0394Oooo00O oooo00O6 = (C0394Oooo00O) oooo00o2.HISPj7KHQ7.get(view2);
                            if (oooo00O6 != null) {
                                int i4 = 0;
                                while (i4 < OooOO0O.length) {
                                    HashMap hashMap = oooo00O5.HISPj7KHQ7;
                                    Animator animator3 = HISPj7KHQ7;
                                    String str = OooOO0O[i4];
                                    hashMap.put(str, oooo00O6.HISPj7KHQ7.get(str));
                                    i4++;
                                    HISPj7KHQ7 = animator3;
                                    OooOO0O = OooOO0O;
                                }
                            }
                            animator2 = HISPj7KHQ7;
                            int size2 = Oooo0O0.size();
                            int i5 = 0;
                            while (true) {
                                if (i5 >= size2) {
                                    oooo00O2 = oooo00O5;
                                    break;
                                }
                                C0386OooOo0o oooOo0o = (C0386OooOo0o) Oooo0O0.get((Animator) Oooo0O0.keyAt(i5));
                                if (oooOo0o.eyd3OXAZgV != null && oooOo0o.HISPj7KHQ7 == view2) {
                                    if (oooOo0o.Wja3o2vx62.equals(this.j) && oooOo0o.eyd3OXAZgV.equals(oooo00O5)) {
                                        oooo00O2 = oooo00O5;
                                        animator2 = null;
                                        break;
                                    }
                                }
                                i5++;
                            }
                        } else {
                            C0395Oooo00o oooo00o3 = oooo00o2;
                            animator2 = HISPj7KHQ7;
                            oooo00O2 = null;
                        }
                        view = view2;
                        oooo00O = oooo00O2;
                        animator = animator2;
                    } else {
                        C0395Oooo00o oooo00o4 = oooo00o2;
                        view = oooo00O3.Wja3o2vx62;
                        animator = HISPj7KHQ7;
                        oooo00O = null;
                    }
                    if (animator != null) {
                        i2 = size;
                        C0386OooOo0o oooOo0o2 = r0;
                        C0386OooOo0o oooOo0o3 = new C0386OooOo0o(view, this.j, this, eyd3OXAZgV.BsUTWEAMAI(viewGroup), oooo00O);
                        Oooo0O0.put(animator, oooOo0o2);
                        this.G.add(animator);
                        i3++;
                        size = i2;
                    }
                    i2 = size;
                    i3++;
                    size = i2;
                }
            } else {
                ViewGroup viewGroup2 = viewGroup;
            }
            C0395Oooo00o oooo00o5 = oooo00o2;
            i2 = size;
            i3++;
            size = i2;
        }
        for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
            Animator animator4 = this.G.get(sparseIntArray.keyAt(i6));
            animator4.setStartDelay(animator4.getStartDelay() + (((long) sparseIntArray.valueAt(i6)) - Long.MAX_VALUE));
        }
    }

    public final C0394Oooo00O eyd3OXAZgV(View view, boolean z2) {
        C0393OooOooo oooOooo = this.o0000OOo;
        if (oooOooo != null) {
            return oooOooo.eyd3OXAZgV(view, z2);
        }
        return (C0394Oooo00O) (z2 ? this.v : this.w).HISPj7KHQ7.get(view);
    }

    public final String toString() {
        return Wja3o2vx62("");
    }
}
