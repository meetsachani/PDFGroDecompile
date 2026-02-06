package oOOO0O0O.o000Oooo;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: oOOO0O0O.o000Oooo.OooOooo  reason: case insensitive filesystem */
public final class C1533OooOooo extends C1530OooOoo {
    private View mView;
    private WindowInsetsController mWindowInsetsController;

    public C1533OooOooo(View view) {
        super(view);
        this.mView = view;
    }

    public final void HISPj7KHQ7() {
        View view;
        WindowInsetsController windowInsetsController = this.mWindowInsetsController;
        if (windowInsetsController == null) {
            View view2 = this.mView;
            windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
        }
        if (windowInsetsController != null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            C1532OooOooO oooOooO = new C1532OooOooO(atomicBoolean);
            windowInsetsController.addOnControllableInsetsChangedListener(oooOooO);
            if (!atomicBoolean.get() && (view = this.mView) != null) {
                ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
            }
            windowInsetsController.removeOnControllableInsetsChangedListener(oooOooO);
            windowInsetsController.hide(WindowInsets.Type.ime());
            return;
        }
        super.HISPj7KHQ7();
    }

    public final void Wja3o2vx62() {
        View view = this.mView;
        if (view != null && Build.VERSION.SDK_INT < 33) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).isActive();
        }
        WindowInsetsController windowInsetsController = this.mWindowInsetsController;
        if (windowInsetsController == null) {
            View view2 = this.mView;
            windowInsetsController = view2 != null ? view2.getWindowInsetsController() : null;
        }
        if (windowInsetsController != null) {
            windowInsetsController.show(WindowInsets.Type.ime());
        }
        super.Wja3o2vx62();
    }

    public C1533OooOooo(WindowInsetsController windowInsetsController) {
        super((View) null);
        this.mWindowInsetsController = windowInsetsController;
    }
}
