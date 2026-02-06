package oOOO0O0O.o0oOO0Oo;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.tabs.TabLayout;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

/* renamed from: oOOO0O0O.o0oOO0Oo.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C5596OyIbF7L6XB extends LinearLayout {
    public static final /* synthetic */ int o0000OOO = 0;
    private int layoutDirection = -1;
    public final /* synthetic */ TabLayout o0000OO;
    public ValueAnimator o0000OO0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C5596OyIbF7L6XB(TabLayout tabLayout, Context context) {
        super(context);
        this.o0000OO = tabLayout;
        setWillNotDraw(false);
    }

    public final void DxDJysLV5r(int i, int i2, boolean z) {
        TabLayout tabLayout = this.o0000OO;
        if (tabLayout.o0000OO0 != i) {
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i);
            if (childAt2 == null) {
                HISPj7KHQ7(tabLayout.getSelectedTabPosition());
                return;
            }
            tabLayout.o0000OO0 = i;
            C5598SJowARcXwM sJowARcXwM = new C5598SJowARcXwM(this, childAt, childAt2);
            if (z) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.o0000OO0 = valueAnimator;
                valueAnimator.setInterpolator(tabLayout.tabIndicatorTimeInterpolator);
                valueAnimator.setDuration((long) i2);
                valueAnimator.setFloatValues(new float[]{0.0f, 1.0f});
                valueAnimator.addUpdateListener(sJowARcXwM);
                valueAnimator.start();
                return;
            }
            this.o0000OO0.removeAllUpdateListeners();
            this.o0000OO0.addUpdateListener(sJowARcXwM);
        }
    }

    public final void HISPj7KHQ7(int i) {
        TabLayout tabLayout = this.o0000OO;
        if (tabLayout.viewPagerScrollState == 0 || (tabLayout.getTabSelectedIndicator().getBounds().left == -1 && tabLayout.getTabSelectedIndicator().getBounds().right == -1)) {
            View childAt = getChildAt(i);
            C5601eyd3OXAZgV BsUTWEAMAI = tabLayout.tabIndicatorInterpolator;
            Drawable drawable = tabLayout.o0000o0o;
            BsUTWEAMAI.getClass();
            RectF HISPj7KHQ7 = C5601eyd3OXAZgV.HISPj7KHQ7(tabLayout, childAt);
            drawable.setBounds((int) HISPj7KHQ7.left, drawable.getBounds().top, (int) HISPj7KHQ7.right, drawable.getBounds().bottom);
            tabLayout.o0000OO0 = i;
        }
    }

    public final void Wja3o2vx62(int i) {
        TabLayout tabLayout = this.o0000OO;
        Rect bounds = tabLayout.o0000o0o.getBounds();
        tabLayout.o0000o0o.setBounds(bounds.left, 0, bounds.right, i);
        requestLayout();
    }

    public final void draw(Canvas canvas) {
        int i;
        TabLayout tabLayout = this.o0000OO;
        int height = tabLayout.o0000o0o.getBounds().height();
        if (height < 0) {
            height = tabLayout.o0000o0o.getIntrinsicHeight();
        }
        int i2 = tabLayout.o000O000;
        if (i2 == 0) {
            i = getHeight() - height;
            height = getHeight();
        } else if (i2 != 1) {
            i = 0;
            if (i2 != 2) {
                height = i2 != 3 ? 0 : getHeight();
            }
        } else {
            i = (getHeight() - height) / 2;
            height = (getHeight() + height) / 2;
        }
        if (tabLayout.o0000o0o.getBounds().width() > 0) {
            Rect bounds = tabLayout.o0000o0o.getBounds();
            tabLayout.o0000o0o.setBounds(bounds.left, i, bounds.right, height);
            tabLayout.o0000o0o.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void eyd3OXAZgV(View view, View view2, float f) {
        TabLayout tabLayout = this.o0000OO;
        if (view == null || view.getWidth() <= 0) {
            Drawable drawable = tabLayout.o0000o0o;
            drawable.setBounds(-1, drawable.getBounds().top, -1, tabLayout.o0000o0o.getBounds().bottom);
        } else {
            tabLayout.tabIndicatorInterpolator.Wja3o2vx62(tabLayout, view, view2, f, tabLayout.o0000o0o);
        }
        int i = C1550OoooOo0.HISPj7KHQ7;
        postInvalidateOnAnimation();
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        ValueAnimator valueAnimator = this.o0000OO0;
        TabLayout tabLayout = this.o0000OO;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            if (tabLayout.o0000OO0 == -1) {
                tabLayout.o0000OO0 = tabLayout.getSelectedTabPosition();
            }
            HISPj7KHQ7(tabLayout.o0000OO0);
            return;
        }
        DxDJysLV5r(tabLayout.getSelectedTabPosition(), -1, false);
    }

    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (View.MeasureSpec.getMode(i) == 1073741824) {
            TabLayout tabLayout = this.o0000OO;
            boolean z = true;
            if (tabLayout.o0000ooO == 1 || tabLayout.o000OoO == 2) {
                int childCount = getChildCount();
                int i3 = 0;
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = getChildAt(i4);
                    if (childAt.getVisibility() == 0) {
                        i3 = Math.max(i3, childAt.getMeasuredWidth());
                    }
                }
                if (i3 > 0) {
                    if (i3 * childCount <= getMeasuredWidth() - (((int) C8252OooO0OO.OooO0oo(16, getContext())) * 2)) {
                        boolean z2 = false;
                        for (int i5 = 0; i5 < childCount; i5++) {
                            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i5).getLayoutParams();
                            if (layoutParams.width != i3 || layoutParams.weight != 0.0f) {
                                layoutParams.width = i3;
                                layoutParams.weight = 0.0f;
                                z2 = true;
                            }
                        }
                        z = z2;
                    } else {
                        tabLayout.o0000ooO = 0;
                        tabLayout.OooOOO(false);
                    }
                    if (z) {
                        super.onMeasure(i, i2);
                    }
                }
            }
        }
    }
}
