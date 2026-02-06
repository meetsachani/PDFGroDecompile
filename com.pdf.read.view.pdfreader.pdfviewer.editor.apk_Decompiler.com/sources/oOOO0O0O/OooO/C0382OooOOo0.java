package oOOO0O0O.OooO;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import oOOO0O0O.OooOO0.C0417OooOoO0;

/* renamed from: oOOO0O0O.OooO.OooOOo0  reason: case insensitive filesystem */
public class C0382OooOOo0 extends C0417OooOoO0 {
    public static boolean OooOO0o(C0387OooOoO oooOoO) {
        return !C0417OooOoO0.OooO00o(oooOoO.o0000OO) || !C0417OooOoO0.OooO00o(oooOoO.OooOoOO()) || !C0417OooOoO0.OooO00o(oooOoO.OooOoo0());
    }

    public final boolean BsUTWEAMAI(Object obj) {
        return obj instanceof C0387OooOoO;
    }

    public final void HISPj7KHQ7(View view, Object obj) {
        if (obj != null) {
            ((C0387OooOoO) obj).OooOOOO(view);
        }
    }

    public final void OooO(Object obj, View view, ArrayList arrayList) {
        C0393OooOooo oooOooo = (C0393OooOooo) obj;
        ArrayList arrayList2 = oooOooo.o0000OOO;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0417OooOoO0.DxDJysLV5r((View) arrayList.get(i), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        Wja3o2vx62(oooOooo, arrayList);
    }

    public final Object OooO0O0(Object obj, Object obj2, Object obj3) {
        C0393OooOooo oooOooo = new C0393OooOooo();
        if (obj != null) {
            oooOooo.Oooo0OO((C0387OooOoO) obj);
        }
        if (obj2 != null) {
            oooOooo.Oooo0OO((C0387OooOoO) obj2);
        }
        if (obj3 != null) {
            oooOooo.Oooo0OO((C0387OooOoO) obj3);
        }
        return oooOooo;
    }

    public final void OooO0OO(View view, Object obj) {
        if (obj != null) {
            ((C0387OooOoO) obj).OooOo00(view);
        }
    }

    public final void OooO0Oo(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        C0387OooOoO oooOoO = (C0387OooOoO) obj;
        int i = 0;
        if (oooOoO instanceof C0393OooOooo) {
            C0393OooOooo oooOooo = (C0393OooOooo) oooOoO;
            int Oooo0oO = oooOooo.Oooo0oO();
            while (i < Oooo0oO) {
                OooO0Oo(oooOooo.Oooo0o(i), arrayList, arrayList2);
                i++;
            }
        } else if (!OooOO0o(oooOoO)) {
            ArrayList arrayList3 = oooOoO.o0000OOO;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size) {
                    oooOoO.OooOOOO((View) arrayList2.get(i));
                    i++;
                }
                for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                    oooOoO.OooOo00((View) arrayList.get(size2));
                }
            }
        }
    }

    public final void OooO0o(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((C0387OooOoO) obj).OooO0O0(new C0380OooOOOo(this, obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    public final void OooO0o0(Object obj, View view, ArrayList arrayList) {
        ((C0387OooOoO) obj).OooO0O0(new OooOOOO(view, arrayList));
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.OooO.OooOo, java.lang.Object] */
    public final void OooO0oO(View view, Object obj) {
        if (view != null) {
            C0417OooOoO0.OyIbF7L6XB(new Rect(), view);
            ((C0387OooOoO) obj).OooO00o(new Object());
        }
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.OooO.OooOo, java.lang.Object] */
    public final void OooO0oo(Object obj, Rect rect) {
        if (obj != null) {
            ((C0387OooOoO) obj).OooO00o(new Object());
        }
    }

    public final void OooOO0(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        C0393OooOooo oooOooo = (C0393OooOooo) obj;
        if (oooOooo != null) {
            ArrayList arrayList3 = oooOooo.o0000OOO;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            OooO0Oo(oooOooo, arrayList, arrayList2);
        }
    }

    public final Object OooOO0O(Object obj) {
        if (obj == null) {
            return null;
        }
        C0393OooOooo oooOooo = new C0393OooOooo();
        oooOooo.Oooo0OO((C0387OooOoO) obj);
        return oooOooo;
    }

    public final void Wja3o2vx62(Object obj, ArrayList arrayList) {
        C0387OooOoO oooOoO = (C0387OooOoO) obj;
        if (oooOoO != null) {
            int i = 0;
            if (oooOoO instanceof C0393OooOooo) {
                C0393OooOooo oooOooo = (C0393OooOooo) oooOoO;
                int Oooo0oO = oooOooo.Oooo0oO();
                while (i < Oooo0oO) {
                    Wja3o2vx62(oooOooo.Oooo0o(i), arrayList);
                    i++;
                }
            } else if (!OooOO0o(oooOoO) && C0417OooOoO0.OooO00o(oooOoO.o0000OOO)) {
                int size = arrayList.size();
                while (i < size) {
                    oooOoO.OooOOOO((View) arrayList.get(i));
                    i++;
                }
            }
        }
    }

    public final Object cWbN6pumKk(Object obj) {
        if (obj != null) {
            return ((C0387OooOoO) obj).clone();
        }
        return null;
    }

    public final void eyd3OXAZgV(ViewGroup viewGroup, Object obj) {
        C0392OooOooO.Wja3o2vx62(viewGroup, (C0387OooOoO) obj);
    }
}
