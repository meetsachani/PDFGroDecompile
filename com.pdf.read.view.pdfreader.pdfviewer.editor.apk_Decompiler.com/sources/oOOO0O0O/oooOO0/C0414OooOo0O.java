package oOOO0O0O.OooOO0;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* renamed from: oOOO0O0O.OooOO0.OooOo0O  reason: case insensitive filesystem */
public final class C0414OooOo0O extends C0417OooOoO0 {
    public static boolean OooOO0o(Transition transition) {
        return !C0417OooOoO0.OooO00o(transition.getTargetIds()) || !C0417OooOoO0.OooO00o(transition.getTargetNames()) || !C0417OooOoO0.OooO00o(transition.getTargetTypes());
    }

    public final boolean BsUTWEAMAI(Object obj) {
        return obj instanceof Transition;
    }

    public final void HISPj7KHQ7(View view, Object obj) {
        if (obj != null) {
            ((Transition) obj).addTarget(view);
        }
    }

    public final void OooO(Object obj, View view, ArrayList arrayList) {
        TransitionSet transitionSet = (TransitionSet) obj;
        List<View> targets = transitionSet.getTargets();
        targets.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            C0417OooOoO0.DxDJysLV5r((View) arrayList.get(i), targets);
        }
        targets.add(view);
        arrayList.add(view);
        Wja3o2vx62(transitionSet, arrayList);
    }

    public final Object OooO0O0(Object obj, Object obj2, Object obj3) {
        TransitionSet transitionSet = new TransitionSet();
        if (obj != null) {
            transitionSet.addTransition((Transition) obj);
        }
        if (obj2 != null) {
            transitionSet.addTransition((Transition) obj2);
        }
        if (obj3 != null) {
            transitionSet.addTransition((Transition) obj3);
        }
        return transitionSet;
    }

    public final void OooO0OO(View view, Object obj) {
        if (obj != null) {
            ((Transition) obj).removeTarget(view);
        }
    }

    public final void OooO0Oo(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        List<View> targets;
        Transition transition = (Transition) obj;
        int i = 0;
        if (transition instanceof TransitionSet) {
            TransitionSet transitionSet = (TransitionSet) transition;
            int transitionCount = transitionSet.getTransitionCount();
            while (i < transitionCount) {
                OooO0Oo(transitionSet.getTransitionAt(i), arrayList, arrayList2);
                i++;
            }
        } else if (!OooOO0o(transition) && (targets = transition.getTargets()) != null && targets.size() == arrayList.size() && targets.containsAll(arrayList)) {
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

    public final void OooO0o(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((Transition) obj).addListener(new C0413OooOo0(this, obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    public final void OooO0o0(Object obj, View view, ArrayList arrayList) {
        ((Transition) obj).addListener(new OooOo00(view, arrayList, 0));
    }

    public final void OooO0oO(View view, Object obj) {
        if (view != null) {
            Rect rect = new Rect();
            C0417OooOoO0.OyIbF7L6XB(rect, view);
            ((Transition) obj).setEpicenterCallback(new C0412OooOOoo(0, rect));
        }
    }

    public final void OooO0oo(Object obj, Rect rect) {
        if (obj != null) {
            ((Transition) obj).setEpicenterCallback(new C0412OooOOoo(1, rect));
        }
    }

    public final void OooOO0(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        TransitionSet transitionSet = (TransitionSet) obj;
        if (transitionSet != null) {
            transitionSet.getTargets().clear();
            transitionSet.getTargets().addAll(arrayList2);
            OooO0Oo(transitionSet, arrayList, arrayList2);
        }
    }

    public final Object OooOO0O(Object obj) {
        if (obj == null) {
            return null;
        }
        TransitionSet transitionSet = new TransitionSet();
        transitionSet.addTransition((Transition) obj);
        return transitionSet;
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
            } else if (!OooOO0o(transition) && C0417OooOoO0.OooO00o(transition.getTargets())) {
                int size = arrayList.size();
                while (i < size) {
                    transition.addTarget((View) arrayList.get(i));
                    i++;
                }
            }
        }
    }

    public final Object cWbN6pumKk(Object obj) {
        if (obj != null) {
            return ((Transition) obj).clone();
        }
        return null;
    }

    public final void eyd3OXAZgV(ViewGroup viewGroup, Object obj) {
        TransitionManager.beginDelayedTransition(viewGroup, (Transition) obj);
    }
}
