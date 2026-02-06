package oOOO0O0O.o00OoO;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.C0372OooOO0o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: oOOO0O0O.o00OoO.OooOOO0  reason: case insensitive filesystem */
public final class C2391OooOOO0 extends C2451o0ooOO0 {
    private static final boolean DEBUG = false;
    private static TimeInterpolator sDefaultInterpolator;
    public final ArrayList BsUTWEAMAI = new ArrayList();
    public final ArrayList DxDJysLV5r = new ArrayList();
    public final ArrayList R7N8DF4OVS = new ArrayList();
    public final ArrayList SJowARcXwM = new ArrayList();
    public final ArrayList Wja3o2vx62 = new ArrayList();
    public final ArrayList cWbN6pumKk = new ArrayList();
    public final ArrayList eyd3OXAZgV = new ArrayList();
    private ArrayList<C0372OooOO0o> mPendingAdditions = new ArrayList<>();
    private ArrayList<C2388OooOO0O> mPendingChanges = new ArrayList<>();
    private ArrayList<C2389OooOO0o> mPendingMoves = new ArrayList<>();
    private ArrayList<C0372OooOO0o> mPendingRemovals = new ArrayList<>();

    public static void OooOO0O(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((C0372OooOO0o) list.get(size)).itemView.animate().cancel();
        }
    }

    /* JADX WARNING: type inference failed for: r1v6, types: [java.lang.Object, oOOO0O0O.o00OoO.OooOO0o] */
    public final boolean OooO(C0372OooOO0o oooOO0o, int i, int i2, int i3, int i4) {
        View view = oooOO0o.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) oooOO0o.itemView.getTranslationY());
        OooOOOO(oooOO0o);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            R7N8DF4OVS(oooOO0o);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX((float) (-i5));
        }
        if (i6 != 0) {
            view.setTranslationY((float) (-i6));
        }
        ArrayList<C2389OooOO0o> arrayList = this.mPendingMoves;
        ? obj = new Object();
        obj.HISPj7KHQ7 = oooOO0o;
        obj.Wja3o2vx62 = translationX;
        obj.eyd3OXAZgV = translationY;
        obj.DxDJysLV5r = i3;
        obj.BsUTWEAMAI = i4;
        arrayList.add(obj);
        return true;
    }

    public final boolean OooO0Oo() {
        return !this.mPendingAdditions.isEmpty() || !this.mPendingChanges.isEmpty() || !this.mPendingMoves.isEmpty() || !this.mPendingRemovals.isEmpty() || !this.R7N8DF4OVS.isEmpty() || !this.cWbN6pumKk.isEmpty() || !this.BsUTWEAMAI.isEmpty() || !this.SJowARcXwM.isEmpty() || !this.eyd3OXAZgV.isEmpty() || !this.Wja3o2vx62.isEmpty() || !this.DxDJysLV5r.isEmpty();
    }

    public final void OooO0o0() {
        boolean z = !this.mPendingRemovals.isEmpty();
        boolean z2 = !this.mPendingMoves.isEmpty();
        boolean z3 = !this.mPendingChanges.isEmpty();
        boolean z4 = !this.mPendingAdditions.isEmpty();
        if (z || z2 || z4 || z3) {
            Iterator<C0372OooOO0o> it2 = this.mPendingRemovals.iterator();
            while (it2.hasNext()) {
                C0372OooOO0o next = it2.next();
                View view = next.itemView;
                ViewPropertyAnimator animate = view.animate();
                this.cWbN6pumKk.add(next);
                animate.setDuration(OooO0OO()).alpha(0.0f).setListener(new C2386OooO0oo(this, next, animate, view)).start();
            }
            this.mPendingRemovals.clear();
            if (z2) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(this.mPendingMoves);
                this.eyd3OXAZgV.add(arrayList);
                this.mPendingMoves.clear();
                C2385OooO0oO oooO0oO = new C2385OooO0oO(this, arrayList, 0);
                if (z) {
                    View view2 = ((C2389OooOO0o) arrayList.get(0)).HISPj7KHQ7.itemView;
                    long OooO0OO = OooO0OO();
                    int i = C1550OoooOo0.HISPj7KHQ7;
                    view2.postOnAnimationDelayed(oooO0oO, OooO0OO);
                } else {
                    oooO0oO.run();
                }
            }
            if (z3) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(this.mPendingChanges);
                this.DxDJysLV5r.add(arrayList2);
                this.mPendingChanges.clear();
                C2385OooO0oO oooO0oO2 = new C2385OooO0oO(this, arrayList2, 1);
                if (z) {
                    View view3 = ((C2388OooOO0O) arrayList2.get(0)).HISPj7KHQ7.itemView;
                    long OooO0OO2 = OooO0OO();
                    int i2 = C1550OoooOo0.HISPj7KHQ7;
                    view3.postOnAnimationDelayed(oooO0oO2, OooO0OO2);
                } else {
                    oooO0oO2.run();
                }
            }
            if (z4) {
                ArrayList arrayList3 = new ArrayList();
                arrayList3.addAll(this.mPendingAdditions);
                this.Wja3o2vx62.add(arrayList3);
                this.mPendingAdditions.clear();
                C2385OooO0oO oooO0oO3 = new C2385OooO0oO(this, arrayList3, 2);
                if (z || z2 || z3) {
                    long j = 0;
                    long OooO0OO3 = z ? OooO0OO() : 0;
                    long OooO0O0 = z2 ? OooO0O0() : 0;
                    if (z3) {
                        j = OooO00o();
                    }
                    View view4 = ((C0372OooOO0o) arrayList3.get(0)).itemView;
                    int i3 = C1550OoooOo0.HISPj7KHQ7;
                    view4.postOnAnimationDelayed(oooO0oO3, Math.max(OooO0O0, j) + OooO0OO3);
                    return;
                }
                oooO0oO3.run();
            }
        }
    }

    public final void OooO0oO(C0372OooOO0o oooOO0o) {
        OooOOOO(oooOO0o);
        oooOO0o.itemView.setAlpha(0.0f);
        this.mPendingAdditions.add(oooOO0o);
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, oOOO0O0O.o00OoO.OooOO0O] */
    public final boolean OooO0oo(C0372OooOO0o oooOO0o, C0372OooOO0o oooOO0o2, int i, int i2, int i3, int i4) {
        if (oooOO0o == oooOO0o2) {
            return OooO(oooOO0o, i, i2, i3, i4);
        }
        float translationX = oooOO0o.itemView.getTranslationX();
        float translationY = oooOO0o.itemView.getTranslationY();
        float alpha = oooOO0o.itemView.getAlpha();
        OooOOOO(oooOO0o);
        int i5 = (int) (((float) (i3 - i)) - translationX);
        int i6 = (int) (((float) (i4 - i2)) - translationY);
        oooOO0o.itemView.setTranslationX(translationX);
        oooOO0o.itemView.setTranslationY(translationY);
        oooOO0o.itemView.setAlpha(alpha);
        if (oooOO0o2 != null) {
            OooOOOO(oooOO0o2);
            oooOO0o2.itemView.setTranslationX((float) (-i5));
            oooOO0o2.itemView.setTranslationY((float) (-i6));
            oooOO0o2.itemView.setAlpha(0.0f);
        }
        ArrayList<C2388OooOO0O> arrayList = this.mPendingChanges;
        ? obj = new Object();
        obj.HISPj7KHQ7 = oooOO0o;
        obj.Wja3o2vx62 = oooOO0o2;
        obj.eyd3OXAZgV = i;
        obj.DxDJysLV5r = i2;
        obj.BsUTWEAMAI = i3;
        obj.R7N8DF4OVS = i4;
        arrayList.add(obj);
        return true;
    }

    public final void OooOO0(C0372OooOO0o oooOO0o) {
        OooOOOO(oooOO0o);
        this.mPendingRemovals.add(oooOO0o);
    }

    public final void OooOO0o() {
        if (!OooO0Oo()) {
            BsUTWEAMAI();
        }
    }

    public final boolean OooOOO(C2388OooOO0O oooOO0O, C0372OooOO0o oooOO0o) {
        if (oooOO0O.Wja3o2vx62 == oooOO0o) {
            oooOO0O.Wja3o2vx62 = null;
        } else if (oooOO0O.HISPj7KHQ7 != oooOO0o) {
            return false;
        } else {
            oooOO0O.HISPj7KHQ7 = null;
        }
        oooOO0o.itemView.setAlpha(1.0f);
        oooOO0o.itemView.setTranslationX(0.0f);
        oooOO0o.itemView.setTranslationY(0.0f);
        DxDJysLV5r(oooOO0o);
        return true;
    }

    public final void OooOOO0(C0372OooOO0o oooOO0o, List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            C2388OooOO0O oooOO0O = (C2388OooOO0O) list.get(size);
            if (OooOOO(oooOO0O, oooOO0o) && oooOO0O.HISPj7KHQ7 == null && oooOO0O.Wja3o2vx62 == null) {
                list.remove(oooOO0O);
            }
        }
    }

    public final void OooOOOO(C0372OooOO0o oooOO0o) {
        if (sDefaultInterpolator == null) {
            sDefaultInterpolator = new ValueAnimator().getInterpolator();
        }
        oooOO0o.itemView.animate().setInterpolator(sDefaultInterpolator);
        cWbN6pumKk(oooOO0o);
    }

    public final void SJowARcXwM() {
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            C2389OooOO0o oooOO0o = this.mPendingMoves.get(size);
            View view = oooOO0o.HISPj7KHQ7.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            DxDJysLV5r(oooOO0o.HISPj7KHQ7);
            this.mPendingMoves.remove(size);
        }
        for (int size2 = this.mPendingRemovals.size() - 1; size2 >= 0; size2--) {
            DxDJysLV5r(this.mPendingRemovals.get(size2));
            this.mPendingRemovals.remove(size2);
        }
        int size3 = this.mPendingAdditions.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            C0372OooOO0o oooOO0o2 = this.mPendingAdditions.get(size3);
            oooOO0o2.itemView.setAlpha(1.0f);
            DxDJysLV5r(oooOO0o2);
            this.mPendingAdditions.remove(size3);
        }
        for (int size4 = this.mPendingChanges.size() - 1; size4 >= 0; size4--) {
            C2388OooOO0O oooOO0O = this.mPendingChanges.get(size4);
            C0372OooOO0o oooOO0o3 = oooOO0O.HISPj7KHQ7;
            if (oooOO0o3 != null) {
                OooOOO(oooOO0O, oooOO0o3);
            }
            C0372OooOO0o oooOO0o4 = oooOO0O.Wja3o2vx62;
            if (oooOO0o4 != null) {
                OooOOO(oooOO0O, oooOO0o4);
            }
        }
        this.mPendingChanges.clear();
        if (OooO0Oo()) {
            ArrayList arrayList = this.eyd3OXAZgV;
            for (int size5 = arrayList.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList2 = (ArrayList) arrayList.get(size5);
                for (int size6 = arrayList2.size() - 1; size6 >= 0; size6--) {
                    C2389OooOO0o oooOO0o5 = (C2389OooOO0o) arrayList2.get(size6);
                    View view2 = oooOO0o5.HISPj7KHQ7.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    DxDJysLV5r(oooOO0o5.HISPj7KHQ7);
                    arrayList2.remove(size6);
                    if (arrayList2.isEmpty()) {
                        arrayList.remove(arrayList2);
                    }
                }
            }
            ArrayList arrayList3 = this.Wja3o2vx62;
            for (int size7 = arrayList3.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList4 = (ArrayList) arrayList3.get(size7);
                for (int size8 = arrayList4.size() - 1; size8 >= 0; size8--) {
                    C0372OooOO0o oooOO0o6 = (C0372OooOO0o) arrayList4.get(size8);
                    oooOO0o6.itemView.setAlpha(1.0f);
                    DxDJysLV5r(oooOO0o6);
                    arrayList4.remove(size8);
                    if (arrayList4.isEmpty()) {
                        arrayList3.remove(arrayList4);
                    }
                }
            }
            ArrayList arrayList5 = this.DxDJysLV5r;
            for (int size9 = arrayList5.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList6 = (ArrayList) arrayList5.get(size9);
                for (int size10 = arrayList6.size() - 1; size10 >= 0; size10--) {
                    C2388OooOO0O oooOO0O2 = (C2388OooOO0O) arrayList6.get(size10);
                    C0372OooOO0o oooOO0o7 = oooOO0O2.HISPj7KHQ7;
                    if (oooOO0o7 != null) {
                        OooOOO(oooOO0O2, oooOO0o7);
                    }
                    C0372OooOO0o oooOO0o8 = oooOO0O2.Wja3o2vx62;
                    if (oooOO0o8 != null) {
                        OooOOO(oooOO0O2, oooOO0o8);
                    }
                    if (arrayList6.isEmpty()) {
                        arrayList5.remove(arrayList6);
                    }
                }
            }
            OooOO0O(this.cWbN6pumKk);
            OooOO0O(this.R7N8DF4OVS);
            OooOO0O(this.BsUTWEAMAI);
            OooOO0O(this.SJowARcXwM);
            BsUTWEAMAI();
        }
    }

    public final boolean Wja3o2vx62(C0372OooOO0o oooOO0o, List list) {
        return !list.isEmpty() || !this.HISPj7KHQ7 || oooOO0o.isInvalid();
    }

    public final void cWbN6pumKk(C0372OooOO0o oooOO0o) {
        View view = oooOO0o.itemView;
        view.animate().cancel();
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            } else if (this.mPendingMoves.get(size).HISPj7KHQ7 == oooOO0o) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                DxDJysLV5r(oooOO0o);
                this.mPendingMoves.remove(size);
            }
        }
        OooOOO0(oooOO0o, this.mPendingChanges);
        if (this.mPendingRemovals.remove(oooOO0o)) {
            view.setAlpha(1.0f);
            DxDJysLV5r(oooOO0o);
        }
        if (this.mPendingAdditions.remove(oooOO0o)) {
            view.setAlpha(1.0f);
            DxDJysLV5r(oooOO0o);
        }
        ArrayList arrayList = this.DxDJysLV5r;
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList2 = (ArrayList) arrayList.get(size2);
            OooOOO0(oooOO0o, arrayList2);
            if (arrayList2.isEmpty()) {
                arrayList.remove(size2);
            }
        }
        ArrayList arrayList3 = this.eyd3OXAZgV;
        for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList4 = (ArrayList) arrayList3.get(size3);
            int size4 = arrayList4.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                } else if (((C2389OooOO0o) arrayList4.get(size4)).HISPj7KHQ7 == oooOO0o) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    DxDJysLV5r(oooOO0o);
                    arrayList4.remove(size4);
                    if (arrayList4.isEmpty()) {
                        arrayList3.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        ArrayList arrayList5 = this.Wja3o2vx62;
        for (int size5 = arrayList5.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList6 = (ArrayList) arrayList5.get(size5);
            if (arrayList6.remove(oooOO0o)) {
                view.setAlpha(1.0f);
                DxDJysLV5r(oooOO0o);
                if (arrayList6.isEmpty()) {
                    arrayList5.remove(size5);
                }
            }
        }
        this.cWbN6pumKk.remove(oooOO0o);
        this.BsUTWEAMAI.remove(oooOO0o);
        this.SJowARcXwM.remove(oooOO0o);
        this.R7N8DF4OVS.remove(oooOO0o);
        OooOO0o();
    }
}
