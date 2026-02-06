package oOOO0O0O.o000ooo0;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OooOO0.C0412OooOOoo;
import oOOO0O0O.OooOO0.C0413OooOo0;
import oOOO0O0O.OooOO0.OooOo00;
import oOOO0O0O.o000OoOO.C1464eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000ooo0.OooOoo0  reason: case insensitive filesystem */
public final class C1848OooOoo0 extends C1847OooOoo {
    public static boolean OooOO0(Transition transition) {
        return !C1847OooOoo.SJowARcXwM(transition.getTargetIds()) || !C1847OooOoo.SJowARcXwM(transition.getTargetNames()) || !C1847OooOoo.SJowARcXwM(transition.getTargetTypes());
    }

    public final boolean BsUTWEAMAI(Object obj) {
        return obj instanceof Transition;
    }

    public final void HISPj7KHQ7(View view, Object obj) {
        ((Transition) obj).addTarget(view);
    }

    public final Object OooO(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
    }

    public final Object OooO00o(Object obj, Object obj2) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        transitionSet.addTransition((Transition) obj2);
        return transitionSet;
    }

    public final void OooO0O0(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).addListener(new OooOo00(view, arrayList, 1));
    }

    public final void OooO0OO(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2) {
        ((Transition) obj).addListener(new C0413OooOo0(this, obj2, arrayList, obj3, arrayList2));
    }

    public final void OooO0Oo(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            C1847OooOoo.cWbN6pumKk(rect, view);
            ((Transition) obj).setEpicenterCallback(new C0412OooOOoo(2, rect));
        }
    }

    public final void OooO0o(Object obj, C1464eyd3OXAZgV eyd3oxazgv, HISPj7KHQ7 hISPj7KHQ7) {
        ((Transition) obj).addListener(new C1846OooOoOO(hISPj7KHQ7));
    }

    public final void OooO0o0(Object obj, Rect rect) {
        ((Transition) obj).setEpicenterCallback(new C0412OooOOoo(3, rect));
    }

    public final void OooO0oO(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C1847OooOoo.DxDJysLV5r((View) arrayList.get(i), targets);
        }
        targets.add(view);
        arrayList.add(view);
        Wja3o2vx62(transitionSet, arrayList);
    }

    public final void OooO0oo(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            OooOO0O(transitionSet, arrayList, arrayList2);
        }
    }

    public final void OooOO0O(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                OooOO0O(transitionSet.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
        } else if (!OooOO0(transition) && (targets = transition.getTargets()) != null && targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                transition.addTarget((View) arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                transition.removeTarget((View) arrayList.get(size2));
            }
        }
    }

    public final Object OyIbF7L6XB(Object obj, Object obj2, Object obj3) {
        Transition transition = (Transition) obj;
        Transition transition2 = (Transition) obj2;
        Transition transition3 = (Transition) obj3;
        if (transition != null && transition2 != null) {
            transition = new TransitionSet().addTransition(transition).addTransition(transition2).setOrdering(1);
        } else if (transition == null) {
            transition = transition2 != null ? transition2 : null;
        }
        if (transition3 == null) {
            return transition;
        }
        TransitionSet transitionSet = new TransitionSet();
        if (transition != null) {
            transitionSet.addTransition(transition);
        }
        transitionSet.addTransition(transition3);
        return transitionSet;
    }

    public final Object R7N8DF4OVS(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    public final void Wja3o2vx62(Object obj, ArrayList arrayList) {
        Transition transition = (Transition) obj;
        if (transition != null) {
            int i = 0;
            if (transition instanceof TransitionSet) {
                TransitionSet transitionSet = (TransitionSet) transition;
                int transitionCount = transitionSet.getTransitionCount();
                while (i < transitionCount) {
                    Wja3o2vx62(transitionSet.getTransitionAt(i), arrayList);
                    i++;
                }
            } else if (!OooOO0(transition) && C1847OooOoo.SJowARcXwM(transition.getTargets())) {
                int size = arrayList.size();
                while (i < size) {
                    transition.addTarget((View) arrayList.get(i));
                    i++;
                }
            }
        }
    }

    public final void eyd3OXAZgV(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }
}
