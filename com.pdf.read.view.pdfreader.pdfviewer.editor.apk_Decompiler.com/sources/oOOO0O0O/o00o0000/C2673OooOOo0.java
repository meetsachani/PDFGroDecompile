package oOOO0O0O.o00o0000;

import android.view.ViewGroup;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.OooO.C0390OooOoo;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00o0000.OooOOo0  reason: case insensitive filesystem */
public abstract class C2673OooOOo0 {
    public static final ArrayList HISPj7KHQ7 = new ArrayList();
    private static final String LOG_TAG = "TransitionManager";
    private static OooOOO sDefaultTransition;
    private static ThreadLocal<WeakReference<C0798eyd3OXAZgV>> sRunningTransitions = new ThreadLocal<>();

    static {
        C2674OooOOoo oooOOoo = new C2674OooOOoo();
        oooOOoo.Oooo0OO();
        oooOOoo.Oooo0O0(new SJowARcXwM(2));
        oooOOoo.Oooo0O0(new R7N8DF4OVS());
        oooOOoo.Oooo0O0(new SJowARcXwM(1));
        sDefaultTransition = oooOOoo;
    }

    public static void HISPj7KHQ7(ViewGroup viewGroup, OooOOO oooOOO) {
        ArrayList arrayList = HISPj7KHQ7;
        if (!arrayList.contains(viewGroup) && viewGroup.isLaidOut()) {
            arrayList.add(viewGroup);
            if (oooOOO == null) {
                oooOOO = sDefaultTransition;
            }
            OooOOO OooO00o = oooOOO.clone();
            ArrayList arrayList2 = (ArrayList) Wja3o2vx62().get(viewGroup);
            if (arrayList2 != null && arrayList2.size() > 0) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((OooOOO) it2.next()).OooOo00(viewGroup);
                }
            }
            OooO00o.SJowARcXwM(viewGroup, true);
            C2371HISPj7KHQ7.OooOo00(viewGroup.getTag(R.id.transition_current_scene));
            viewGroup.setTag(R.id.transition_current_scene, (Object) null);
            C0390OooOoo oooOoo = new C0390OooOoo(1);
            oooOoo.o0000OOO = OooO00o;
            oooOoo.o0000OO = viewGroup;
            viewGroup.addOnAttachStateChangeListener(oooOoo);
            viewGroup.getViewTreeObserver().addOnPreDrawListener(oooOoo);
        }
    }

    /* JADX WARNING: type inference failed for: r0v3, types: [oOOO0O0O.OoooOo0.OooOOo, java.lang.Object, oOOO0O0O.OoooOo0.eyd3OXAZgV] */
    public static C0798eyd3OXAZgV Wja3o2vx62() {
        C0798eyd3OXAZgV eyd3oxazgv;
        WeakReference weakReference = sRunningTransitions.get();
        if (weakReference != null && (eyd3oxazgv = (C0798eyd3OXAZgV) weakReference.get()) != null) {
            return eyd3oxazgv;
        }
        ? oooOOo = new C0787OooOOo();
        sRunningTransitions.set(new WeakReference(oooOOo));
        return oooOOo;
    }
}
