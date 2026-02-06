package oOOO0O0O.OooOooo;

import android.view.ViewParent;

/* renamed from: oOOO0O0O.OooOooo.Oooo0OO  reason: case insensitive filesystem */
public final class C0535Oooo0OO implements Runnable {
    public final /* synthetic */ C0537Oooo0o0 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0535Oooo0OO(C0537Oooo0o0 oooo0o0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = oooo0o0;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                ViewParent parent = this.o0000OO.o0000OO0.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                    return;
                }
                return;
            default:
                this.o0000OO.BsUTWEAMAI();
                return;
        }
    }
}
