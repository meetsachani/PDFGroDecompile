package oOOO0O0O.o000ooo0;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.HISPj7KHQ7;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o000OoOO.C1464eyd3OXAZgV;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

/* renamed from: oOOO0O0O.o000ooo0.OooOoo  reason: case insensitive filesystem */
public abstract class C1847OooOoo {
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
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        if (C1545OoooO00.R7N8DF4OVS(view) != null) {
            list.add(view);
        }
        for (int i3 = size; i3 < list.size(); i3++) {
            View view2 = (View) list.get(i3);
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                int childCount = viewGroup.getChildCount();
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = viewGroup.getChildAt(i4);
                    int i5 = 0;
                    while (true) {
                        if (i5 < size) {
                            if (list.get(i5) == childAt) {
                                break;
                            }
                            i5++;
                        } else if (C1545OoooO00.R7N8DF4OVS(childAt) != null) {
                            list.add(childAt);
                        }
                    }
                }
            }
        }
    }

    public static boolean SJowARcXwM(List list) {
        return list == null || list.isEmpty();
    }

    public static void cWbN6pumKk(Rect rect, View view) {
        int i = C1550OoooOo0.HISPj7KHQ7;
        if (view.isAttachedToWindow()) {
            RectF rectF = new RectF();
            rectF.set(0.0f, 0.0f, (float) view.getWidth(), (float) view.getHeight());
            view.getMatrix().mapRect(rectF);
            rectF.offset((float) view.getLeft(), (float) view.getTop());
            ViewParent parent = view.getParent();
            while (parent instanceof View) {
                View view2 = (View) parent;
                rectF.offset((float) (-view2.getScrollX()), (float) (-view2.getScrollY()));
                view2.getMatrix().mapRect(rectF);
                rectF.offset((float) view2.getLeft(), (float) view2.getTop());
                parent = view2.getParent();
            }
            int[] iArr = new int[2];
            view.getRootView().getLocationOnScreen(iArr);
            rectF.offset((float) iArr[0], (float) iArr[1]);
            rect.set(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        }
    }

    public abstract boolean BsUTWEAMAI(Object obj);

    public abstract void HISPj7KHQ7(View view, Object obj);

    public abstract Object OooO(Object obj);

    public abstract Object OooO00o(Object obj, Object obj2);

    public abstract void OooO0O0(Object obj, View view, ArrayList arrayList);

    public abstract void OooO0OO(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2);

    public abstract void OooO0Oo(View view, Object obj);

    public abstract void OooO0o(Object obj, C1464eyd3OXAZgV eyd3oxazgv, HISPj7KHQ7 hISPj7KHQ7);

    public abstract void OooO0o0(Object obj, Rect rect);

    public abstract void OooO0oO(Object obj, View view, ArrayList arrayList);

    public abstract void OooO0oo(Object obj, ArrayList arrayList, ArrayList arrayList2);

    public abstract Object OyIbF7L6XB(Object obj, Object obj2, Object obj3);

    public abstract Object R7N8DF4OVS(Object obj);

    public abstract void Wja3o2vx62(Object obj, ArrayList arrayList);

    public abstract void eyd3OXAZgV(ViewGroup viewGroup, Object obj);
}
