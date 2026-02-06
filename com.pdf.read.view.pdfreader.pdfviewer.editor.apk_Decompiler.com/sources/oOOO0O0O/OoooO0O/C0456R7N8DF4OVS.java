package oOOO0O0O.OooOo0O;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.OooOoO0.OooO0O0;

/* renamed from: oOOO0O0O.OooOo0O.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C0456R7N8DF4OVS {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final String TAG = "ViewCompat";
    private static boolean sAccessibilityDelegateCheckFailed = false;
    private static Field sAccessibilityDelegateField;
    private static Method sChildrenDrawingOrderMethod;
    private static Method sDispatchFinishTemporaryDetach;
    private static Method sDispatchStartTemporaryDetach;
    private static Field sMinHeightField;
    private static boolean sMinHeightFieldFetched;
    private static Field sMinWidthField;
    private static boolean sMinWidthFieldFetched;
    private static final AtomicInteger sNextGeneratedId = new AtomicInteger(1);
    private static boolean sTempDetachBound;
    private static ThreadLocal<Rect> sThreadLocalRect;
    private static WeakHashMap<View, String> sTransitionNameMap;
    private static WeakHashMap<View, cWbN6pumKk> sViewPropertyAnimatorMap = null;

    public static void BsUTWEAMAI(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void DxDJysLV5r(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static cWbN6pumKk HISPj7KHQ7(View view) {
        if (sViewPropertyAnimatorMap == null) {
            sViewPropertyAnimatorMap = new WeakHashMap<>();
        }
        cWbN6pumKk cwbn6pumkk = sViewPropertyAnimatorMap.get(view);
        if (cwbn6pumkk != null) {
            return cwbn6pumkk;
        }
        cWbN6pumKk cwbn6pumkk2 = new cWbN6pumKk(view);
        sViewPropertyAnimatorMap.put(view, cwbn6pumkk2);
        return cwbn6pumkk2;
    }

    public static void R7N8DF4OVS(View view, boolean z) {
        view.setHasTransientState(z);
    }

    public static String Wja3o2vx62(View view) {
        return view.getTransitionName();
    }

    public static void cWbN6pumKk(ViewGroup viewGroup, OooO0O0 oooO0O0) {
        viewGroup.setOnApplyWindowInsetsListener(new C0453BsUTWEAMAI(oooO0O0));
    }

    public static void eyd3OXAZgV(View view, Drawable drawable) {
        view.setBackground(drawable);
    }
}
