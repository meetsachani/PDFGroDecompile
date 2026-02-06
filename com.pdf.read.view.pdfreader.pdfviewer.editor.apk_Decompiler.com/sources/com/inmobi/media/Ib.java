package com.inmobi.media;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.viewpager.widget.ViewPager;
import java.util.HashMap;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oo00oO.R7N8DF4OVS;

public final class Ib extends C5888k8 implements R7N8DF4OVS {

    /* renamed from: b  reason: collision with root package name */
    public final String f4367b = "Ib";
    public final ViewPager c;
    public final Point d = new Point();
    public final Point e = new Point();
    public boolean f;
    public C5783d8 g;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Ib(Context context) {
        super(context, (byte) 0);
        C8255OooO0o0.OooOOO0(context, "context");
        setClipChildren(false);
        setLayerType(1, (Paint) null);
        ViewPager viewPager = new ViewPager(getContext());
        this.c = viewPager;
        viewPager.addOnPageChangeListener(this);
        addView(viewPager);
    }

    public final void a(H7 h7, C5903l8 l8Var, int i, int i2, C5783d8 d8Var) {
        FrameLayout.LayoutParams layoutParams;
        C8255OooO0o0.OooOOO0(h7, "scrollableContainerAsset");
        C8255OooO0o0.OooOOO0(l8Var, "dataSource");
        Q7 q7 = null;
        D7 d7 = h7.B > 0 ? (D7) h7.A.get(0) : null;
        if (d7 != null) {
            HashMap hashMap = C5784d9.c;
            ViewGroup.LayoutParams a = N8.a(d7, (ViewGroup) this);
            C8255OooO0o0.OooOO0O(a, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            layoutParams = (FrameLayout.LayoutParams) a;
            layoutParams.setMarginStart(20);
            layoutParams.setMarginEnd(20);
            layoutParams.gravity = i2;
        } else {
            layoutParams = null;
        }
        ViewPager viewPager = this.c;
        if (viewPager != null) {
            viewPager.setLayoutParams(layoutParams);
            if (l8Var instanceof Q7) {
                q7 = (Q7) l8Var;
            }
            viewPager.setAdapter(q7);
            viewPager.setOffscreenPageLimit(2);
            viewPager.setPageMargin(16);
            viewPager.setCurrentItem(i);
        }
        this.g = d8Var;
    }

    public final void onPageScrollStateChanged(int i) {
        this.f = i != 0;
    }

    public final void onPageScrolled(int i, float f2, int i2) {
        if (this.f) {
            invalidate();
        }
    }

    public final void onPageSelected(int i) {
        C8255OooO0o0.OooOO0o(this.f4367b, "TAG");
        ViewPager viewPager = this.c;
        ViewGroup.LayoutParams layoutParams = viewPager != null ? viewPager.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        C5783d8 d8Var = this.g;
        if (d8Var != null) {
            if (layoutParams2 != null) {
                d8Var.k = i;
                H7 b2 = d8Var.c.b(i);
                if (b2 != null) {
                    X7 x7 = d8Var.d.a;
                    if (!x7.a) {
                        C6018t7 t7Var = x7.f4440b;
                        t7Var.getClass();
                        if (!t7Var.n.contains(Integer.valueOf(i)) && !t7Var.t) {
                            t7Var.m();
                            if (!t7Var.t) {
                                t7Var.n.add(Integer.valueOf(i));
                                b2.y = System.currentTimeMillis();
                                if (t7Var.r) {
                                    HashMap a = t7Var.a((D7) b2);
                                    C5810f5 f5Var = t7Var.j;
                                    if (f5Var != null) {
                                        String str = t7Var.m;
                                        C8255OooO0o0.OooOO0o(str, "TAG");
                                        ((C5825g5) f5Var).a(str, "Page-view impression record request");
                                    }
                                    b2.a("page_view", a, (C5902l7) null, t7Var.j);
                                } else {
                                    t7Var.o.add(b2);
                                }
                            }
                        }
                    }
                }
                int i2 = d8Var.k;
                layoutParams2.gravity = i2 == 0 ? 8388611 : i2 == d8Var.c.d() - 1 ? 8388613 : 1;
            }
            ViewPager viewPager2 = this.c;
            if (viewPager2 != null) {
                viewPager2.requestLayout();
            }
        }
    }

    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        Point point = this.d;
        point.x = i / 2;
        point.y = i2 / 2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00aa  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            java.lang.String r0 = "ev"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            int r0 = r9.getAction()
            r1 = 0
            if (r0 == 0) goto L_0x00ce
            r2 = 1
            if (r0 == r2) goto L_0x0024
            android.graphics.Point r0 = r8.d
            int r2 = r0.x
            android.graphics.Point r3 = r8.e
            int r4 = r3.x
            int r2 = r2 - r4
            float r2 = (float) r2
            int r0 = r0.y
            int r3 = r3.y
            int r0 = r0 - r3
            float r0 = (float) r0
            r9.offsetLocation(r2, r0)
            goto L_0x00f3
        L_0x0024:
            android.graphics.Point r0 = r8.e
            int r0 = r0.x
            float r0 = (float) r0
            float r3 = r9.getX()
            androidx.viewpager.widget.ViewPager r4 = r8.c
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)
            int r4 = r4.getCurrentItem()
            androidx.viewpager.widget.ViewPager r5 = r8.c
            androidx.viewpager.widget.PagerAdapter r5 = r5.getAdapter()
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r5)
            int r5 = r5.getCount()
            androidx.viewpager.widget.ViewPager r6 = r8.c
            int r6 = r6.getWidth()
            int r7 = r8.getWidth()
            if (r4 == 0) goto L_0x0080
            int r5 = r5 - r2
            if (r5 != r4) goto L_0x0053
            goto L_0x0080
        L_0x0053:
            int r2 = r7 - r6
            int r2 = r2 / 2
            float r2 = (float) r2
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x006b
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x006b
            float r2 = r2 - r3
            float r0 = (float) r6
            float r2 = r2 / r0
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
        L_0x0068:
            double r2 = -r2
        L_0x0069:
            int r0 = (int) r2
            goto L_0x00a8
        L_0x006b:
            int r7 = r7 + r6
            int r7 = r7 / 2
            float r2 = (float) r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x00a7
            int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x00a7
            float r3 = r3 - r2
            float r0 = (float) r6
            float r3 = r3 / r0
            double r2 = (double) r3
            double r2 = java.lang.Math.ceil(r2)
            goto L_0x0069
        L_0x0080:
            int r7 = r7 - r6
            if (r4 != 0) goto L_0x0095
            float r2 = (float) r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x00a7
            int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r0 <= 0) goto L_0x00a7
            float r3 = r3 - r2
            float r0 = (float) r6
            float r3 = r3 / r0
            double r2 = (double) r3
            double r2 = java.lang.Math.ceil(r2)
            goto L_0x0069
        L_0x0095:
            float r2 = (float) r7
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x00a7
            int r0 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r0 >= 0) goto L_0x00a7
            float r2 = r2 - r3
            float r0 = (float) r6
            float r2 = r2 / r0
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            goto L_0x0068
        L_0x00a7:
            r0 = r1
        L_0x00a8:
            if (r0 == 0) goto L_0x00ba
            r2 = 3
            r9.setAction(r2)
            androidx.viewpager.widget.ViewPager r2 = r8.c
            if (r2 == 0) goto L_0x00ba
            int r3 = r2.getCurrentItem()
            int r3 = r3 + r0
            r2.setCurrentItem(r3)
        L_0x00ba:
            android.graphics.Point r0 = r8.d
            int r2 = r0.x
            android.graphics.Point r3 = r8.e
            int r4 = r3.x
            int r2 = r2 - r4
            float r2 = (float) r2
            int r0 = r0.y
            int r3 = r3.y
            int r0 = r0 - r3
            float r0 = (float) r0
            r9.offsetLocation(r2, r0)
            goto L_0x00f3
        L_0x00ce:
            android.graphics.Point r0 = r8.e
            float r2 = r9.getX()
            int r2 = (int) r2
            r0.x = r2
            android.graphics.Point r0 = r8.e
            float r2 = r9.getY()
            int r2 = (int) r2
            r0.y = r2
            android.graphics.Point r0 = r8.d
            int r2 = r0.x
            android.graphics.Point r3 = r8.e
            int r4 = r3.x
            int r2 = r2 - r4
            float r2 = (float) r2
            int r0 = r0.y
            int r3 = r3.y
            int r0 = r0 - r3
            float r0 = (float) r0
            r9.offsetLocation(r2, r0)
        L_0x00f3:
            androidx.viewpager.widget.ViewPager r0 = r8.c
            if (r0 == 0) goto L_0x00fb
            boolean r1 = r0.dispatchTouchEvent(r9)
        L_0x00fb:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Ib.onTouchEvent(android.view.MotionEvent):boolean");
    }
}
