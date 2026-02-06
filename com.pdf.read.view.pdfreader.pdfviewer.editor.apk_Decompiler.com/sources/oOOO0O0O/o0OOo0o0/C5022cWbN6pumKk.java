package oOOO0O0O.o0OoO0o0;

import android.content.res.ColorStateList;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import oOOO0O0O.o000Oooo.C1545OoooO00;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.o00000;
import oOOO0O0O.o000Oooo.oo0o0Oo;
import oOOO0O0O.o0OoOO.C5032HISPj7KHQ7;
import oOOO0O0O.o0OoOOO.C5041eyd3OXAZgV;
import oOOO0O0O.o0OoOooO.C5165SJowARcXwM;

/* renamed from: oOOO0O0O.o0OoO0o0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C5022cWbN6pumKk extends C5021Wja3o2vx62 {
    @NonNull
    private final oo0o0Oo insetsCompat;
    @Nullable
    private final Boolean lightBottomSheet;
    private boolean lightStatusBar;
    @Nullable
    private Window window;

    public C5022cWbN6pumKk(FrameLayout frameLayout, oo0o0Oo oo0o0oo) {
        ColorStateList colorStateList;
        this.insetsCompat = oo0o0oo;
        C5165SJowARcXwM Oooo0o0 = BottomSheetBehavior.Oooo0(frameLayout).Oooo0o0();
        if (Oooo0o0 != null) {
            colorStateList = Oooo0o0.OooO();
        } else {
            int i = C1550OoooOo0.HISPj7KHQ7;
            colorStateList = C1545OoooO00.eyd3OXAZgV(frameLayout);
        }
        if (colorStateList != null) {
            this.lightBottomSheet = Boolean.valueOf(C5032HISPj7KHQ7.DxDJysLV5r(colorStateList.getDefaultColor()));
            return;
        }
        ColorStateList HISPj7KHQ7 = C5041eyd3OXAZgV.HISPj7KHQ7(frameLayout.getBackground());
        Integer valueOf = HISPj7KHQ7 != null ? Integer.valueOf(HISPj7KHQ7.getDefaultColor()) : null;
        if (valueOf != null) {
            this.lightBottomSheet = Boolean.valueOf(C5032HISPj7KHQ7.DxDJysLV5r(valueOf.intValue()));
        } else {
            this.lightBottomSheet = null;
        }
    }

    public final void BsUTWEAMAI(Window window2) {
        if (this.window != window2) {
            this.window = window2;
            if (window2 != null) {
                this.lightStatusBar = new o00000(window2.getDecorView(), window2).Wja3o2vx62();
            }
        }
    }

    public final void DxDJysLV5r(View view) {
        if (view.getTop() < this.insetsCompat.OooO0Oo()) {
            Window window2 = this.window;
            if (window2 != null) {
                Boolean bool = this.lightBottomSheet;
                new o00000(window2.getDecorView(), window2).DxDJysLV5r(bool == null ? this.lightStatusBar : bool.booleanValue());
            }
            view.setPadding(view.getPaddingLeft(), this.insetsCompat.OooO0Oo() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
        } else if (view.getTop() != 0) {
            Window window3 = this.window;
            if (window3 != null) {
                new o00000(window3.getDecorView(), window3).DxDJysLV5r(this.lightStatusBar);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void HISPj7KHQ7(View view) {
        DxDJysLV5r(view);
    }

    public final void Wja3o2vx62(View view) {
        DxDJysLV5r(view);
    }

    public final void eyd3OXAZgV(int i, View view) {
        DxDJysLV5r(view);
    }
}
