package oOOO0O0O.OoooO0;

import android.view.ViewParent;

/* renamed from: oOOO0O0O.OoooO0.Ooooooo  reason: case insensitive filesystem */
public final class C0721Ooooooo implements Runnable {
    public final /* synthetic */ o0OoOo0 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C0721Ooooooo(o0OoOo0 o0oooo0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = o0oooo0;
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
