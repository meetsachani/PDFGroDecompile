package oOOO0O0O.OooO;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.OooOo0.C0450Wja3o2vx62;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o00o0000.C2671OooOOOo;
import oOOO0O0O.o00o0000.C2673OooOOo0;
import oOOO0O0O.o00o0000.OooOOO;

/* renamed from: oOOO0O0O.OooO.OooOoo  reason: case insensitive filesystem */
public final class C0390OooOoo implements View.OnAttachStateChangeListener, ViewTreeObserver.OnPreDrawListener {
    public ViewGroup o0000OO;
    public final /* synthetic */ int o0000OO0;
    public Cloneable o0000OOO;

    public /* synthetic */ C0390OooOoo(int i) {
        this.o0000OO0 = i;
    }

    private final void HISPj7KHQ7(View view) {
    }

    private final void Wja3o2vx62(View view) {
    }

    public final boolean onPreDraw() {
        switch (this.o0000OO0) {
            case 0:
                ViewGroup viewGroup = this.o0000OO;
                viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
                viewGroup.removeOnAttachStateChangeListener(this);
                ArrayList arrayList = C0392OooOooO.HISPj7KHQ7;
                ViewGroup viewGroup2 = this.o0000OO;
                if (arrayList.remove(viewGroup2)) {
                    C0450Wja3o2vx62 HISPj7KHQ7 = C0392OooOooO.HISPj7KHQ7();
                    ArrayList arrayList2 = (ArrayList) HISPj7KHQ7.get(viewGroup2);
                    ArrayList arrayList3 = null;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        HISPj7KHQ7.put(viewGroup2, arrayList2);
                    } else if (arrayList2.size() > 0) {
                        arrayList3 = new ArrayList(arrayList2);
                    }
                    C0387OooOoO oooOoO = (C0387OooOoO) this.o0000OOO;
                    arrayList2.add(oooOoO);
                    oooOoO.OooO0O0(new C0391OooOoo0(this, HISPj7KHQ7));
                    oooOoO.SJowARcXwM(viewGroup2, false);
                    if (arrayList3 != null) {
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            ((C0387OooOoO) it2.next()).OooOoO(viewGroup2);
                        }
                    }
                    oooOoO.R7N8DF4OVS(viewGroup2);
                }
                return true;
            default:
                ViewGroup viewGroup3 = this.o0000OO;
                viewGroup3.getViewTreeObserver().removeOnPreDrawListener(this);
                viewGroup3.removeOnAttachStateChangeListener(this);
                ArrayList arrayList4 = C2673OooOOo0.HISPj7KHQ7;
                ViewGroup viewGroup4 = this.o0000OO;
                if (arrayList4.remove(viewGroup4)) {
                    C0798eyd3OXAZgV Wja3o2vx62 = C2673OooOOo0.Wja3o2vx62();
                    ArrayList arrayList5 = (ArrayList) Wja3o2vx62.get(viewGroup4);
                    ArrayList arrayList6 = null;
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList();
                        Wja3o2vx62.put(viewGroup4, arrayList5);
                    } else if (arrayList5.size() > 0) {
                        arrayList6 = new ArrayList(arrayList5);
                    }
                    OooOOO oooOOO = (OooOOO) this.o0000OOO;
                    arrayList5.add(oooOOO);
                    oooOOO.HISPj7KHQ7(new C2671OooOOOo(this, Wja3o2vx62));
                    oooOOO.SJowARcXwM(viewGroup4, false);
                    if (arrayList6 != null) {
                        Iterator it3 = arrayList6.iterator();
                        while (it3.hasNext()) {
                            ((OooOOO) it3.next()).OooOo(viewGroup4);
                        }
                    }
                    oooOOO.OooOo0(viewGroup4);
                }
                return true;
        }
    }

    public final void onViewAttachedToWindow(View view) {
        int i = this.o0000OO0;
    }

    public final void onViewDetachedFromWindow(View view) {
        switch (this.o0000OO0) {
            case 0:
                ViewGroup viewGroup = this.o0000OO;
                viewGroup.getViewTreeObserver().removeOnPreDrawListener(this);
                viewGroup.removeOnAttachStateChangeListener(this);
                ArrayList arrayList = C0392OooOooO.HISPj7KHQ7;
                ViewGroup viewGroup2 = this.o0000OO;
                arrayList.remove(viewGroup2);
                ArrayList arrayList2 = (ArrayList) C0392OooOooO.HISPj7KHQ7().get(viewGroup2);
                if (arrayList2 != null && arrayList2.size() > 0) {
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        ((C0387OooOoO) it2.next()).OooOoO(viewGroup2);
                    }
                }
                ((C0387OooOoO) this.o0000OOO).OooO0oO(true);
                return;
            default:
                ViewGroup viewGroup3 = this.o0000OO;
                viewGroup3.getViewTreeObserver().removeOnPreDrawListener(this);
                viewGroup3.removeOnAttachStateChangeListener(this);
                ArrayList arrayList3 = C2673OooOOo0.HISPj7KHQ7;
                ViewGroup viewGroup4 = this.o0000OO;
                arrayList3.remove(viewGroup4);
                ArrayList arrayList4 = (ArrayList) C2673OooOOo0.Wja3o2vx62().get(viewGroup4);
                if (arrayList4 != null && arrayList4.size() > 0) {
                    Iterator it3 = arrayList4.iterator();
                    while (it3.hasNext()) {
                        ((OooOOO) it3.next()).OooOo(viewGroup4);
                    }
                }
                ((OooOOO) this.o0000OOO).OyIbF7L6XB(true);
                return;
        }
    }
}
