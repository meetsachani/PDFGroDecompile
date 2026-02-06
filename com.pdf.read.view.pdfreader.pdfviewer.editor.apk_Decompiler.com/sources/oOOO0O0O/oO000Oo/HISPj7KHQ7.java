package oOOO0O0O.oO000Oo;

import android.content.res.Resources;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.webkit.WebView;
import android.widget.AbsListView;
import android.widget.ScrollView;
import androidx.viewpager.widget.ViewPager;
import oOOO0O0O.o000Oooo.C1522OooOOo0;
import oOOO0O0O.o000Oooo.C1524OooOo0;
import oOOO0O0O.o000Oooo.C1529OooOoOO;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class HISPj7KHQ7 implements Interpolator {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final float VISCOUS_FLUID_NORMALIZE;
    private static final float VISCOUS_FLUID_OFFSET;
    private static final float VISCOUS_FLUID_SCALE = 8.0f;
    private static final float density = Resources.getSystem().getDisplayMetrics().density;
    private final int type;

    static {
        float OyIbF7L6XB = 1.0f / OyIbF7L6XB(1.0f);
        VISCOUS_FLUID_NORMALIZE = OyIbF7L6XB;
        VISCOUS_FLUID_OFFSET = 1.0f - (OyIbF7L6XB(1.0f) * OyIbF7L6XB);
    }

    public HISPj7KHQ7(int i) {
        this.type = i;
    }

    public static boolean BsUTWEAMAI(View view) {
        return (view instanceof AbsListView) || (view instanceof ScrollView) || (view instanceof C1529OooOoOO) || (view instanceof WebView) || (view instanceof C1522OooOOo0);
    }

    public static boolean DxDJysLV5r(View view) {
        return BsUTWEAMAI(view) || (view instanceof ViewPager) || (view instanceof C1524OooOo0);
    }

    public static boolean HISPj7KHQ7(View view, PointF pointF, boolean z) {
        if (view.canScrollVertically(1) && view.getVisibility() == 0) {
            return false;
        }
        if ((view instanceof ViewGroup) && pointF != null && !BsUTWEAMAI(view)) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            PointF pointF2 = new PointF();
            while (childCount > 0) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (!R7N8DF4OVS(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    childCount--;
                } else if ("fixed".equals(childAt.getTag()) || "fixed-top".equals(childAt.getTag())) {
                    return false;
                } else {
                    pointF.offset(pointF2.x, pointF2.y);
                    boolean HISPj7KHQ72 = HISPj7KHQ7(childAt, pointF, z);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return HISPj7KHQ72;
                }
            }
        }
        return z || view.canScrollVertically(-1);
    }

    public static float OyIbF7L6XB(float f) {
        float f2 = f * 8.0f;
        return f2 < 1.0f ? f2 - (1.0f - ((float) Math.exp((double) (-f2)))) : C2371HISPj7KHQ7.Wja3o2vx62(1.0f, (float) Math.exp((double) (1.0f - f2)), 0.63212055f, 0.36787945f);
    }

    public static boolean R7N8DF4OVS(View view, View view2, float f, float f2, PointF pointF) {
        if (view2.getVisibility() != 0) {
            return false;
        }
        float[] fArr = {f, f2};
        fArr[0] = ((float) (view.getScrollX() - view2.getLeft())) + f;
        float scrollY = fArr[1] + ((float) (view.getScrollY() - view2.getTop()));
        fArr[1] = scrollY;
        float f3 = fArr[0];
        boolean z = f3 >= 0.0f && scrollY >= 0.0f && f3 < ((float) view2.getWidth()) && fArr[1] < ((float) view2.getHeight());
        if (z) {
            pointF.set(fArr[0] - f, fArr[1] - f2);
        }
        return z;
    }

    public static float SJowARcXwM(int i) {
        return ((float) i) / density;
    }

    public static boolean Wja3o2vx62(View view, PointF pointF) {
        if (view.canScrollVertically(-1) && view.getVisibility() == 0) {
            return false;
        }
        if (!(view instanceof ViewGroup) || pointF == null) {
            return true;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        PointF pointF2 = new PointF();
        while (childCount > 0) {
            View childAt = viewGroup.getChildAt(childCount - 1);
            if (!R7N8DF4OVS(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                childCount--;
            } else if ("fixed".equals(childAt.getTag()) || "fixed-bottom".equals(childAt.getTag())) {
                return false;
            } else {
                pointF.offset(pointF2.x, pointF2.y);
                boolean Wja3o2vx62 = Wja3o2vx62(childAt, pointF);
                pointF.offset(-pointF2.x, -pointF2.y);
                return Wja3o2vx62;
            }
        }
        return true;
    }

    public static int cWbN6pumKk(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(0, 0, layoutParams.width);
        int i = layoutParams.height;
        view.measure(childMeasureSpec, i > 0 ? View.MeasureSpec.makeMeasureSpec(i, 1073741824) : View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    public static int eyd3OXAZgV(float f) {
        return (int) ((f * density) + 0.5f);
    }

    public final float getInterpolation(float f) {
        if (this.type == 1) {
            float f2 = 1.0f - f;
            return 1.0f - (f2 * f2);
        }
        float OyIbF7L6XB = OyIbF7L6XB(f) * VISCOUS_FLUID_NORMALIZE;
        return OyIbF7L6XB > 0.0f ? OyIbF7L6XB + VISCOUS_FLUID_OFFSET : OyIbF7L6XB;
    }
}
