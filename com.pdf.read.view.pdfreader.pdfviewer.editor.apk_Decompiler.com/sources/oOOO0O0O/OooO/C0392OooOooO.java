package oOOO0O0O.OooO;

import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.OooOo0.C0450Wja3o2vx62;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;

/* renamed from: oOOO0O0O.OooO.OooOooO  reason: case insensitive filesystem */
public abstract class C0392OooOooO {
    public static final ArrayList HISPj7KHQ7 = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private static C0387OooOoO f3626b;
    private static ThreadLocal<WeakReference<C0450Wja3o2vx62>> c = new ThreadLocal<>();

    static {
        C0393OooOooo oooOooo = new C0393OooOooo();
        oooOooo.Oooo0o0();
        oooOooo.Oooo0OO(new OooOOO0(2));
        oooOooo.Oooo0OO(new OooOO0O());
        oooOooo.Oooo0OO(new OooOOO0(1));
        f3626b = oooOooo;
    }

    public static C0450Wja3o2vx62 HISPj7KHQ7() {
        C0450Wja3o2vx62 wja3o2vx62;
        WeakReference weakReference = c.get();
        if (weakReference != null && (wja3o2vx62 = (C0450Wja3o2vx62) weakReference.get()) != null) {
            return wja3o2vx62;
        }
        C0450Wja3o2vx62 wja3o2vx622 = new C0450Wja3o2vx62();
        c.set(new WeakReference(wja3o2vx622));
        return wja3o2vx622;
    }

    public static void Wja3o2vx62(ViewGroup viewGroup, C0387OooOoO oooOoO) {
        ArrayList arrayList = HISPj7KHQ7;
        if (!arrayList.contains(viewGroup)) {
            int i = C0456R7N8DF4OVS.HISPj7KHQ7;
            if (viewGroup.isLaidOut()) {
                arrayList.add(viewGroup);
                C0387OooOoO Oooo0 = oooOoO.clone();
                ArrayList arrayList2 = (ArrayList) HISPj7KHQ7().get(viewGroup);
                if (arrayList2 != null && arrayList2.size() > 0) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ((C0387OooOoO) it2.next()).OooOo(viewGroup);
                    }
                }
                if (Oooo0 != null) {
                    Oooo0.SJowARcXwM(viewGroup, true);
                }
                OooOo00 HISPj7KHQ72 = OooOo00.HISPj7KHQ7(viewGroup);
                if (HISPj7KHQ72 != null) {
                    HISPj7KHQ72.Wja3o2vx62();
                }
                viewGroup.setTag(2131296933, (Object) null);
                if (Oooo0 != null) {
                    C0390OooOoo oooOoo = new C0390OooOoo(0);
                    oooOoo.o0000OOO = Oooo0;
                    oooOoo.o0000OO = viewGroup;
                    viewGroup.addOnAttachStateChangeListener(oooOoo);
                    viewGroup.getViewTreeObserver().addOnPreDrawListener(oooOoo);
                }
            }
        }
    }
}
