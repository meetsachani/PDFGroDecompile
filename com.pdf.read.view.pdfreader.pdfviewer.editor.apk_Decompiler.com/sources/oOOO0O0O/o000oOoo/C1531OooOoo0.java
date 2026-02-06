package oOOO0O0O.o000Oooo;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.ironsource.w6;
import oOOO0O0O.o00O00oO.C2023OooOO0O;

/* renamed from: oOOO0O0O.o000Oooo.OooOoo0  reason: case insensitive filesystem */
public final /* synthetic */ class C1531OooOoo0 implements Runnable {
    public final /* synthetic */ View o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C1531OooOoo0(int i, View view) {
        this.o0000OO0 = i;
        this.o0000OO = view;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                View view = this.o0000OO;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                return;
            case 1:
                View view2 = this.o0000OO;
                view2.requestFocus();
                view2.post(new C2023OooOO0O(view2));
                return;
            case 2:
                w6.a.a(this.o0000OO);
                return;
            default:
                View view3 = this.o0000OO;
                view3.setBackground(view3.getBackground());
                return;
        }
    }
}
