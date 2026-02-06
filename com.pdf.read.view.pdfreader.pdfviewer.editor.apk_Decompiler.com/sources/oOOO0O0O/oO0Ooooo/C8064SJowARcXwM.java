package oOOO0O0O.oO0Ooooo;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.airbnb.lottie.LottieAnimationView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.DeviceExtKt;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0Ooooo.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C8064SJowARcXwM {
    @Nullable
    private static C8395OoooOoO animationJob;
    private static long mLastClickTimeBottomNavigation;

    public static final void DxDJysLV5r(View view, Window window) {
        ViewTreeObserver viewTreeObserver;
        if (view != null && (viewTreeObserver = view.getViewTreeObserver()) != null) {
            viewTreeObserver.addOnGlobalLayoutListener(new C8066cWbN6pumKk(view, window));
        }
    }

    public static final int HISPj7KHQ7(Context context, int i, String str) {
        C8255OooO0o0.OooOOO0(context, "<this>");
        return str != null ? Color.parseColor(str) : Wja3o2vx62.getColor(context, i);
    }

    public static final void Wja3o2vx62(LottieAnimationView lottieAnimationView, Context context, String str, int i, boolean z) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "dotLottie");
        int i2 = DeviceExtKt.HISPj7KHQ7;
        if (C3595DxDJysLV5r.OooOOO0(str)) {
            String str2 = C8337OooOOo0.o00O0O(str, ".lottie", false) ? str : null;
            if (str2 == null) {
                str2 = str.concat(".lottie");
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.setAnimation("lottie_animations/" + str2);
            }
            if (z && lottieAnimationView != null) {
                lottieAnimationView.setRepeatCount(-1);
            }
            if (lottieAnimationView != null) {
                lottieAnimationView.OooO0O0();
            }
        } else if (lottieAnimationView != null) {
            OooO0O0.OooOoOO(lottieAnimationView, i);
        }
    }

    public static final void eyd3OXAZgV(View view, Context context) {
        Resources resources;
        Configuration configuration;
        Float valueOf = Float.valueOf(-1.0f);
        int i = DeviceExtKt.HISPj7KHQ7;
        if (context == null || (resources = context.getResources()) == null || (configuration = resources.getConfiguration()) == null || configuration.getLayoutDirection() != 1) {
            valueOf = null;
        }
        view.setScaleX(valueOf != null ? valueOf.floatValue() : 1.0f);
    }
}
