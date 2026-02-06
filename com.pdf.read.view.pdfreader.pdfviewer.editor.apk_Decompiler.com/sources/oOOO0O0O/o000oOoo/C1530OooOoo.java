package oOOO0O0O.o000Oooo;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* renamed from: oOOO0O0O.o000Oooo.OooOoo  reason: case insensitive filesystem */
public class C1530OooOoo extends Oooo000 {
    private final View mView;

    public C1530OooOoo(View view) {
        this.mView = view;
    }

    public void HISPj7KHQ7() {
        View view = this.mView;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(this.mView.getWindowToken(), 0);
        }
    }

    public void Wja3o2vx62() {
        View view = this.mView;
        if (view != null) {
            if (view.isInEditMode() || view.onCheckIsTextEditor()) {
                view.requestFocus();
            } else {
                view = view.getRootView().findFocus();
            }
            if (view == null) {
                view = this.mView.getRootView().findViewById(16908290);
            }
            if (view != null && view.hasWindowFocus()) {
                view.post(new C1531OooOoo0(0, view));
            }
        }
    }
}
