package oOOO0O0O.o000Oooo;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;

/* renamed from: oOOO0O0O.o000Oooo.OoooO00  reason: case insensitive filesystem */
public abstract class C1545OoooO00 {
    public static float BsUTWEAMAI(View view) {
        return view.getElevation();
    }

    public static PorterDuff.Mode DxDJysLV5r(View view) {
        return view.getBackgroundTintMode();
    }

    public static void HISPj7KHQ7(WindowInsets windowInsets, View view) {
        View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback);
        if (onApplyWindowInsetsListener != null) {
            onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
        }
    }

    public static void OooO00o(View view, ColorStateList colorStateList) {
        view.setBackgroundTintList(colorStateList);
    }

    public static void OooO0O0(View view, PorterDuff.Mode mode) {
        view.setBackgroundTintMode(mode);
    }

    public static void OooO0OO(View view, float f) {
        view.setElevation(f);
    }

    public static void OooO0Oo(View view, C1526OooOo0o oooOo0o) {
        if (Build.VERSION.SDK_INT < 30) {
            view.setTag(R.id.tag_on_apply_window_listener, oooOo0o);
        }
        if (oooOo0o == null) {
            view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(R.id.tag_window_insets_animation_callback));
        } else {
            view.setOnApplyWindowInsetsListener(new C1534Oooo(view, oooOo0o));
        }
    }

    public static void OooO0o(View view, float f) {
        view.setTranslationZ(f);
    }

    public static void OooO0o0(View view, String str) {
        view.setTransitionName(str);
    }

    public static void OooO0oO(View view) {
        view.stopNestedScroll();
    }

    public static boolean OyIbF7L6XB(View view) {
        return view.isNestedScrollingEnabled();
    }

    public static String R7N8DF4OVS(View view) {
        return view.getTransitionName();
    }

    public static float SJowARcXwM(View view) {
        return view.getZ();
    }

    public static oo0o0Oo Wja3o2vx62(View view, oo0o0Oo oo0o0oo, Rect rect) {
        WindowInsets OooOOO0 = oo0o0oo.OooOOO0();
        if (OooOOO0 != null) {
            return oo0o0Oo.OooOOO(view, view.computeSystemWindowInsets(OooOOO0, rect));
        }
        rect.setEmpty();
        return oo0o0oo;
    }

    public static float cWbN6pumKk(View view) {
        return view.getTranslationZ();
    }

    public static ColorStateList eyd3OXAZgV(View view) {
        return view.getBackgroundTintList();
    }
}
