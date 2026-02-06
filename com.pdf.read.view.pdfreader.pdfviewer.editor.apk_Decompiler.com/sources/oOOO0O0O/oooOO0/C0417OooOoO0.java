package oOOO0O0O.OooOO0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.OooOo0.C0450Wja3o2vx62;
import oOOO0O0O.OooOo0O.C0456R7N8DF4OVS;

/* renamed from: oOOO0O0O.OooOO0.OooOoO0  reason: case insensitive filesystem */
public abstract class C0417OooOoO0 {
    public static void DxDJysLV5r(View view, List list) {
        int size = list.size();
        int i = 0;
        while (i < size) {
            if (list.get(i) != view) {
                i++;
            } else {
                return;
            }
        }
        list.add(view);
        for (int i2 = size; i2 < list.size(); i2++) {
            View view2 = (View) list.get(i2);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = viewGroup.getChildAt(i3);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= size) {
                            list.add(childAt);
                            break;
                        } else if (list.get(i4) == childAt) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
    }

    public static boolean OooO00o(List list) {
        return list == null || list.isEmpty();
    }

    public static void OyIbF7L6XB(Rect rect, View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        rect.set(i, iArr[1], view.getWidth() + i, view.getHeight() + iArr[1]);
    }

    public static void R7N8DF4OVS(View view, ArrayList arrayList) {
        if (view.getVisibility() == 0) {
            boolean z = view instanceof ViewGroup;
            ViewGroup viewGroup = view;
            if (z) {
                ViewGroup viewGroup2 = (ViewGroup) view;
                boolean isTransitionGroup = viewGroup2.isTransitionGroup();
                viewGroup = viewGroup2;
                if (!isTransitionGroup) {
                    int childCount = viewGroup2.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        R7N8DF4OVS(viewGroup2.getChildAt(i), arrayList);
                    }
                    return;
                }
            }
            arrayList.add(viewGroup);
        }
    }

    public static void SJowARcXwM(C0450Wja3o2vx62 wja3o2vx62, View view) {
        if (view.getVisibility() == 0) {
            int i = C0456R7N8DF4OVS.HISPj7KHQ7;
            String transitionName = view.getTransitionName();
            if (transitionName != null) {
                wja3o2vx62.put(transitionName, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    SJowARcXwM(wja3o2vx62, viewGroup.getChildAt(i2));
                }
            }
        }
    }

    public abstract boolean BsUTWEAMAI(Object obj);

    public abstract void HISPj7KHQ7(View view, Object obj);

    public abstract void OooO(Object obj, View view, ArrayList arrayList);

    public abstract Object OooO0O0(Object obj, Object obj2, Object obj3);

    public abstract void OooO0OO(View view, Object obj);

    public abstract void OooO0Oo(Object obj, ArrayList arrayList, ArrayList arrayList2);

    public abstract void OooO0o(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3);

    public abstract void OooO0o0(Object obj, View view, ArrayList arrayList);

    public abstract void OooO0oO(View view, Object obj);

    public abstract void OooO0oo(Object obj, Rect rect);

    public abstract void OooOO0(Object obj, ArrayList arrayList, ArrayList arrayList2);

    public abstract Object OooOO0O(Object obj);

    public abstract void Wja3o2vx62(Object obj, ArrayList arrayList);

    public abstract Object cWbN6pumKk(Object obj);

    public abstract void eyd3OXAZgV(ViewGroup viewGroup, Object obj);
}
