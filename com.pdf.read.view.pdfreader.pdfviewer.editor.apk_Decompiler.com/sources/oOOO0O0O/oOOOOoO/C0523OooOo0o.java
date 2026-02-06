package oOOO0O0O.OooOooo;

import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import oOOO0O0O.OoooO0.C0695Oooo00O;

/* renamed from: oOOO0O0O.OooOooo.OooOo0o  reason: case insensitive filesystem */
public final class C0523OooOo0o implements PopupWindow.OnDismissListener {
    public final /* synthetic */ ViewTreeObserver.OnGlobalLayoutListener o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C0523OooOo0o(Object obj, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener, int i) {
        this.o0000OO0 = i;
        this.o0000OOO = obj;
        this.o0000OO = onGlobalLayoutListener;
    }

    public final void onDismiss() {
        switch (this.o0000OO0) {
            case 0:
                ViewTreeObserver viewTreeObserver = ((OooOo) this.o0000OOO).cWbN6pumKk.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeGlobalOnLayoutListener(this.o0000OO);
                    return;
                }
                return;
            default:
                ViewTreeObserver viewTreeObserver2 = ((C0695Oooo00O) this.o0000OOO).o0000OoO.getViewTreeObserver();
                if (viewTreeObserver2 != null) {
                    viewTreeObserver2.removeGlobalOnLayoutListener(this.o0000OO);
                    return;
                }
                return;
        }
    }
}
