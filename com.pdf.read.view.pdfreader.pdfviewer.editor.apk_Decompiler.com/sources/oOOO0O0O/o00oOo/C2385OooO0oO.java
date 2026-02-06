package oOOO0O0O.o00OoO;

import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.recyclerview.widget.C0372OooOO0o;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: oOOO0O0O.o00OoO.OooO0oO  reason: case insensitive filesystem */
public final class C2385OooO0oO implements Runnable {
    public final /* synthetic */ ArrayList o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ C2391OooOOO0 o0000OOO;

    public /* synthetic */ C2385OooO0oO(C2391OooOOO0 oooOOO0, ArrayList arrayList, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = oooOOO0;
        this.o0000OO = arrayList;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ArrayList arrayList = this.o0000OO;
                Iterator it2 = arrayList.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    C2391OooOOO0 oooOOO0 = this.o0000OOO;
                    if (hasNext) {
                        C2389OooOO0o oooOO0o = (C2389OooOO0o) it2.next();
                        C0372OooOO0o oooOO0o2 = oooOO0o.HISPj7KHQ7;
                        oooOOO0.getClass();
                        View view = oooOO0o2.itemView;
                        int i = oooOO0o.DxDJysLV5r - oooOO0o.Wja3o2vx62;
                        int i2 = oooOO0o.BsUTWEAMAI - oooOO0o.eyd3OXAZgV;
                        if (i != 0) {
                            view.animate().translationX(0.0f);
                        }
                        if (i2 != 0) {
                            view.animate().translationY(0.0f);
                        }
                        ViewPropertyAnimator animate = view.animate();
                        oooOOO0.R7N8DF4OVS.add(oooOO0o2);
                        animate.setDuration(oooOOO0.OooO0O0()).setListener(new C2378OooO(oooOOO0, oooOO0o2, i, view, i2, animate)).start();
                    } else {
                        arrayList.clear();
                        oooOOO0.eyd3OXAZgV.remove(arrayList);
                        return;
                    }
                }
            case 1:
                ArrayList arrayList2 = this.o0000OO;
                Iterator it3 = arrayList2.iterator();
                while (true) {
                    boolean hasNext2 = it3.hasNext();
                    C2391OooOOO0 oooOOO02 = this.o0000OOO;
                    if (hasNext2) {
                        C2388OooOO0O oooOO0O = (C2388OooOO0O) it3.next();
                        oooOOO02.getClass();
                        C0372OooOO0o oooOO0o3 = oooOO0O.HISPj7KHQ7;
                        View view2 = oooOO0o3 == null ? null : oooOO0o3.itemView;
                        C0372OooOO0o oooOO0o4 = oooOO0O.Wja3o2vx62;
                        View view3 = oooOO0o4 != null ? oooOO0o4.itemView : null;
                        ArrayList arrayList3 = oooOOO02.SJowARcXwM;
                        if (view2 != null) {
                            ViewPropertyAnimator duration = view2.animate().setDuration(oooOOO02.OooO00o());
                            arrayList3.add(oooOO0O.HISPj7KHQ7);
                            duration.translationX((float) (oooOO0O.BsUTWEAMAI - oooOO0O.eyd3OXAZgV));
                            duration.translationY((float) (oooOO0O.R7N8DF4OVS - oooOO0O.DxDJysLV5r));
                            duration.alpha(0.0f).setListener(new C2387OooOO0(oooOOO02, oooOO0O, duration, view2, 0)).start();
                        }
                        if (view3 != null) {
                            ViewPropertyAnimator animate2 = view3.animate();
                            arrayList3.add(oooOO0O.Wja3o2vx62);
                            animate2.translationX(0.0f).translationY(0.0f).setDuration(oooOOO02.OooO00o()).alpha(1.0f).setListener(new C2387OooOO0(oooOOO02, oooOO0O, animate2, view3, 1)).start();
                        }
                    } else {
                        arrayList2.clear();
                        oooOOO02.DxDJysLV5r.remove(arrayList2);
                        return;
                    }
                }
            default:
                ArrayList arrayList4 = this.o0000OO;
                Iterator it4 = arrayList4.iterator();
                while (true) {
                    boolean hasNext3 = it4.hasNext();
                    C2391OooOOO0 oooOOO03 = this.o0000OOO;
                    if (hasNext3) {
                        C0372OooOO0o oooOO0o5 = (C0372OooOO0o) it4.next();
                        oooOOO03.getClass();
                        View view4 = oooOO0o5.itemView;
                        ViewPropertyAnimator animate3 = view4.animate();
                        oooOOO03.BsUTWEAMAI.add(oooOO0o5);
                        animate3.alpha(1.0f).setDuration(oooOOO03.OyIbF7L6XB()).setListener(new C2386OooO0oo(oooOOO03, oooOO0o5, view4, animate3)).start();
                    } else {
                        arrayList4.clear();
                        oooOOO03.Wja3o2vx62.remove(arrayList4);
                        return;
                    }
                }
        }
    }
}
