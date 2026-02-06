package oOOO0O0O.ooOOOOoo;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.viewpager.widget.ViewPager;
import oOOO0O0O.o0OOOOOo.C4023Wja3o2vx62;
import oOOO0O0O.oO000Oo.HISPj7KHQ7;

/* renamed from: oOOO0O0O.ooOOOOoo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C9951HISPj7KHQ7 implements ValueAnimator.AnimatorUpdateListener {
    public final View o0000OO;
    public View o0000OO0;
    public View o0000OOO;
    public View o0000OOo;
    public int o0000Oo = 0;
    public View o0000Oo0;
    public final C4023Wja3o2vx62 o0000OoO;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.o0OOOOOo.Wja3o2vx62] */
    public C9951HISPj7KHQ7(View view) {
        ? obj = new Object();
        obj.o0000OO0 = true;
        this.o0000OoO = obj;
        this.o0000OOO = view;
        this.o0000OO = view;
        this.o0000OO0 = view;
    }

    public static View HISPj7KHQ7(View view, PointF pointF, View view2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            PointF pointF2 = new PointF();
            while (childCount > 0) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (!HISPj7KHQ7.R7N8DF4OVS(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    childCount--;
                } else if (!(childAt instanceof ViewPager) && HISPj7KHQ7.DxDJysLV5r(childAt)) {
                    return childAt;
                } else {
                    pointF.offset(pointF2.x, pointF2.y);
                    View HISPj7KHQ7 = HISPj7KHQ7(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return HISPj7KHQ7;
                }
            }
        }
        return view2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x002c  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x004b  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(int r7, int r8, int r9) {
        /*
            r6 = this;
            r0 = 1
            android.view.View r1 = r6.o0000OO
            r2 = 0
            r3 = 0
            r4 = -1
            if (r8 == r4) goto L_0x0021
            android.view.View r8 = r1.findViewById(r8)
            if (r8 == 0) goto L_0x0021
            if (r7 <= 0) goto L_0x0016
            float r5 = (float) r7
            r8.setTranslationY(r5)
            r8 = r0
            goto L_0x0022
        L_0x0016:
            float r5 = r8.getTranslationY()
            int r5 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r5 <= 0) goto L_0x0021
            r8.setTranslationY(r2)
        L_0x0021:
            r8 = r3
        L_0x0022:
            if (r9 == r4) goto L_0x003c
            android.view.View r9 = r1.findViewById(r9)
            if (r9 == 0) goto L_0x003c
            if (r7 >= 0) goto L_0x0031
            float r8 = (float) r7
            r9.setTranslationY(r8)
            goto L_0x003d
        L_0x0031:
            float r0 = r9.getTranslationY()
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x003c
            r9.setTranslationY(r2)
        L_0x003c:
            r0 = r8
        L_0x003d:
            if (r0 != 0) goto L_0x0044
            float r8 = (float) r7
            r1.setTranslationY(r8)
            goto L_0x0047
        L_0x0044:
            r1.setTranslationY(r2)
        L_0x0047:
            android.view.View r8 = r6.o0000OOo
            if (r8 == 0) goto L_0x0053
            int r9 = java.lang.Math.max(r3, r7)
            float r9 = (float) r9
            r8.setTranslationY(r9)
        L_0x0053:
            android.view.View r8 = r6.o0000Oo0
            if (r8 == 0) goto L_0x005f
            int r7 = java.lang.Math.min(r3, r7)
            float r7 = (float) r7
            r8.setTranslationY(r7)
        L_0x005f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooOOOOoo.C9951HISPj7KHQ7.Wja3o2vx62(int, int, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x000f, code lost:
        if (r0.canScrollVertically(1) == false) goto L_0x0011;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.ooOOOOoo.C9951HISPj7KHQ7 eyd3OXAZgV(int r3) {
        /*
            r2 = this;
            android.view.View r0 = r2.o0000OOO
            if (r0 == 0) goto L_0x0021
            if (r3 == 0) goto L_0x0021
            if (r3 >= 0) goto L_0x0011
            int r1 = oOOO0O0O.oO000Oo.HISPj7KHQ7.HISPj7KHQ7
            r1 = 1
            boolean r0 = r0.canScrollVertically(r1)
            if (r0 != 0) goto L_0x001e
        L_0x0011:
            if (r3 <= 0) goto L_0x0021
            android.view.View r0 = r2.o0000OOO
            int r1 = oOOO0O0O.oO000Oo.HISPj7KHQ7.HISPj7KHQ7
            r1 = -1
            boolean r0 = r0.canScrollVertically(r1)
            if (r0 == 0) goto L_0x0021
        L_0x001e:
            r2.o0000Oo = r3
            return r2
        L_0x0021:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.ooOOOOoo.C9951HISPj7KHQ7.eyd3OXAZgV(int):oOOO0O0O.ooOOOOoo.HISPj7KHQ7");
    }

    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int intValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = ((float) (intValue - this.o0000Oo)) * this.o0000OOO.getScaleY();
            View view = this.o0000OOO;
            if (view instanceof AbsListView) {
                int i = HISPj7KHQ7.HISPj7KHQ7;
                ((AbsListView) view).scrollListBy((int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.o0000Oo = intValue;
    }
}
