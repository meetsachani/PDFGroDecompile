package oOOO0O0O.o00o0000;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.HISPj7KHQ7;
import java.util.ArrayList;
import oOOO0O0O.o000OoOO.C1464eyd3OXAZgV;
import oOOO0O0O.o000ooo0.C1847OooOoo;

/* renamed from: oOOO0O0O.o00o0000.OooO0o0  reason: case insensitive filesystem */
public class C2667OooO0o0 extends C1847OooOoo {
    public static boolean OooOO0(OooOOO oooOOO) {
        return !C1847OooOoo.SJowARcXwM(oooOOO.o0000OO) || !C1847OooOoo.SJowARcXwM(oooOOO.OooOO0o()) || !C1847OooOoo.SJowARcXwM(oooOOO.OooOOO0());
    }

    public final boolean BsUTWEAMAI(Object obj) {
        return obj instanceof OooOOO;
    }

    public final void HISPj7KHQ7(View view, Object obj) {
        ((OooOOO) obj).Wja3o2vx62(view);
    }

    public final Object OooO(Object obj) {
        if (obj == null) {
            return null;
        }
        C2674OooOOoo oooOOoo = new C2674OooOOoo();
        oooOOoo.Oooo0O0((OooOOO) obj);
        return oooOOoo;
    }

    public final Object OooO00o(Object obj, Object obj2) {
        C2674OooOOoo oooOOoo = new C2674OooOOoo();
        if (obj != null) {
            oooOOoo.Oooo0O0((OooOOO) obj);
        }
        oooOOoo.Oooo0O0((OooOOO) obj2);
        return oooOOoo;
    }

    public final void OooO0O0(Object obj, View view, ArrayList arrayList) {
        ((OooOOO) obj).HISPj7KHQ7(new OooO0O0(view, arrayList));
    }

    public final void OooO0OO(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((OooOOO) obj).HISPj7KHQ7(new OooO0OO(this, obj2, arrayList, obj3, arrayList2));
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.o00o0000.OooOO0O] */
    public final void OooO0Oo(View view, Object obj) {
        if (view != null) {
            C1847OooOoo.cWbN6pumKk(new Rect(), view);
            ((OooOOO) obj).OooOoOO(new Object());
        }
    }

    public final void OooO0o(Object obj, C1464eyd3OXAZgV eyd3oxazgv, HISPj7KHQ7 hISPj7KHQ7) {
        OooOOO oooOOO = (OooOOO) obj;
        eyd3oxazgv.eyd3OXAZgV(new OyIbF7L6XB(oooOOO, hISPj7KHQ7));
        oooOOO.HISPj7KHQ7(new C2666OooO0Oo(hISPj7KHQ7));
    }

    /* JADX WARNING: type inference failed for: r2v1, types: [java.lang.Object, oOOO0O0O.o00o0000.OooOO0O] */
    public final void OooO0o0(Object obj, Rect rect) {
        ((OooOOO) obj).OooOoOO(new Object());
    }

    public final void OooO0oO(Object obj, View view, ArrayList arrayList) {
        C2674OooOOoo oooOOoo = (C2674OooOOoo) obj;
        ArrayList arrayList2 = oooOOoo.o0000OOO;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C1847OooOoo.DxDJysLV5r((View) arrayList.get(i), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        Wja3o2vx62(oooOOoo, arrayList);
    }

    public final void OooO0oo(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        C2674OooOOoo oooOOoo = (C2674OooOOoo) obj;
        if (oooOOoo != null) {
            ArrayList arrayList3 = oooOOoo.o0000OOO;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            OooOO0O(oooOOoo, arrayList, arrayList2);
        }
    }

    public final void OooOO0O(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        OooOOO oooOOO = (OooOOO) obj;
        int i = 0;
        if (oooOOO instanceof C2674OooOOoo) {
            C2674OooOOoo oooOOoo = (C2674OooOOoo) oooOOO;
            int size = oooOOoo.o0000o0O.size();
            while (i < size) {
                OooOO0O((i < 0 || i >= oooOOoo.o0000o0O.size()) ? null : (OooOOO) oooOOoo.o0000o0O.get(i), arrayList, arrayList2);
                i++;
            }
        } else if (!OooOO0(oooOOO)) {
            ArrayList arrayList3 = oooOOO.o0000OOO;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i < size2) {
                    oooOOO.Wja3o2vx62((View) arrayList2.get(i));
                    i++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    oooOOO.OooOo0o((View) arrayList.get(size3));
                }
            }
        }
    }

    public final Object OyIbF7L6XB(Object obj, Object obj2, Object obj3) {
        OooOOO oooOOO = (OooOOO) obj;
        OooOOO oooOOO2 = (OooOOO) obj2;
        OooOOO oooOOO3 = (OooOOO) obj3;
        if (oooOOO != null && oooOOO2 != null) {
            C2674OooOOoo oooOOoo = new C2674OooOOoo();
            oooOOoo.Oooo0O0(oooOOO);
            oooOOoo.Oooo0O0(oooOOO2);
            oooOOoo.Oooo0OO();
            oooOOO = oooOOoo;
        } else if (oooOOO == null) {
            oooOOO = oooOOO2 != null ? oooOOO2 : null;
        }
        if (oooOOO3 == null) {
            return oooOOO;
        }
        C2674OooOOoo oooOOoo2 = new C2674OooOOoo();
        if (oooOOO != null) {
            oooOOoo2.Oooo0O0(oooOOO);
        }
        oooOOoo2.Oooo0O0(oooOOO3);
        return oooOOoo2;
    }

    public final Object R7N8DF4OVS(Object obj) {
        if (obj != null) {
            return ((OooOOO) obj).clone();
        }
        return null;
    }

    public final void Wja3o2vx62(Object obj, ArrayList arrayList) {
        OooOOO oooOOO = (OooOOO) obj;
        if (oooOOO != null) {
            int i = 0;
            if (oooOOO instanceof C2674OooOOoo) {
                C2674OooOOoo oooOOoo = (C2674OooOOoo) oooOOO;
                int size = oooOOoo.o0000o0O.size();
                while (i < size) {
                    Wja3o2vx62((i < 0 || i >= oooOOoo.o0000o0O.size()) ? null : (OooOOO) oooOOoo.o0000o0O.get(i), arrayList);
                    i++;
                }
            } else if (!OooOO0(oooOOO) && C1847OooOoo.SJowARcXwM(oooOOO.o0000OOO)) {
                int size2 = arrayList.size();
                while (i < size2) {
                    oooOOO.Wja3o2vx62((View) arrayList.get(i));
                    i++;
                }
            }
        }
    }

    public final void eyd3OXAZgV(ViewGroup viewGroup, Object obj) {
        C2673OooOOo0.HISPj7KHQ7(viewGroup, (OooOOO) obj);
    }
}
