package oOOO0O0O.o000Oooo;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.List;
import oOOO0O0O.o000oooO.C1862HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000Oooo.Oooooo  reason: case insensitive filesystem */
public final class C1558Oooooo extends o0OoOo0 {
    private static final Interpolator DEFAULT_INSET_INTERPOLATOR = new DecelerateInterpolator();
    private static final Interpolator HIDE_IME_INTERPOLATOR = new C1862HISPj7KHQ7();
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static final Interpolator SHOW_IME_INTERPOLATOR = new PathInterpolator(0.0f, 1.1f, 0.0f, 1.0f);

    public static Interpolator BsUTWEAMAI(int i, oo0o0Oo oo0o0oo, oo0o0Oo oo0o0oo2) {
        return (i & 8) != 0 ? oo0o0oo.R7N8DF4OVS(8).DxDJysLV5r > oo0o0oo2.R7N8DF4OVS(8).DxDJysLV5r ? SHOW_IME_INTERPOLATOR : HIDE_IME_INTERPOLATOR : DEFAULT_INSET_INTERPOLATOR;
    }

    public static WindowInsets OooO00o(View view, WindowInsets windowInsets) {
        return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
    }

    public static C1556OooooOO OooO0O0(View view) {
        Object tag = view.getTag(R.id.tag_window_insets_animation_callback);
        if (tag instanceof C1559Oooooo0) {
            return ((C1559Oooooo0) tag).HISPj7KHQ7;
        }
        return null;
    }

    public static void OyIbF7L6XB(View view, C1574ooOO oooo, C1555OooooO0 oooooO0) {
        C1556OooooOO OooO0O0 = OooO0O0(view);
        if (OooO0O0 != null) {
            OooO0O0.BsUTWEAMAI(oooo, oooooO0);
            if (OooO0O0.HISPj7KHQ7() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                OyIbF7L6XB(viewGroup.getChildAt(i), oooo, oooooO0);
            }
        }
    }

    public static void R7N8DF4OVS(View view, C1574ooOO oooo) {
        C1556OooooOO OooO0O0 = OooO0O0(view);
        if (OooO0O0 != null) {
            OooO0O0.Wja3o2vx62(oooo);
            if (OooO0O0.HISPj7KHQ7() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                R7N8DF4OVS(viewGroup.getChildAt(i), oooo);
            }
        }
    }

    public static void SJowARcXwM(View view, oo0o0Oo oo0o0oo, List list) {
        C1556OooooOO OooO0O0 = OooO0O0(view);
        if (OooO0O0 != null) {
            oo0o0oo = OooO0O0.DxDJysLV5r(oo0o0oo, list);
            if (OooO0O0.HISPj7KHQ7() == 0) {
                return;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                SJowARcXwM(viewGroup.getChildAt(i), oo0o0oo, list);
            }
        }
    }

    public static void cWbN6pumKk(View view, C1574ooOO oooo, WindowInsets windowInsets, boolean z) {
        C1556OooooOO OooO0O0 = OooO0O0(view);
        if (OooO0O0 != null) {
            OooO0O0.o0000OO0 = windowInsets;
            if (!z) {
                OooO0O0.eyd3OXAZgV(oooo);
                z = OooO0O0.HISPj7KHQ7() == 0;
            }
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                cWbN6pumKk(viewGroup.getChildAt(i), oooo, windowInsets, z);
            }
        }
    }
}
