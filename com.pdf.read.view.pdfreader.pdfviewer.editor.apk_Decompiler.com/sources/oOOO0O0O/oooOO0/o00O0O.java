package oOOO0O0O.OoooO0;

import android.view.View;

public final class o00O0O implements Runnable {
    public final /* synthetic */ C0738o00oO0o o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ o00O0O(C0738o00oO0o o00oo0o, int i) {
        this.o0000OO0 = i;
        this.o0000OO = o00oo0o;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                C0738o00oO0o o00oo0o = this.o0000OO;
                View OooO0oo = o00oo0o.OooO0oo();
                if (OooO0oo != null && OooO0oo.getWindowToken() != null) {
                    o00oo0o.show();
                    return;
                }
                return;
            default:
                C0738o00oO0o o00oo0o2 = this.o0000OO;
                C0718Oooooo oooooo = o00oo0o2.o0000OO0;
                if (oooooo != null && oooooo.isAttachedToWindow() && o00oo0o2.o0000OO0.getCount() > o00oo0o2.o0000OO0.getChildCount() && o00oo0o2.o0000OO0.getChildCount() <= o00oo0o2.o0000OO) {
                    o00oo0o2.o0000Oo0.setInputMethodMode(2);
                    o00oo0o2.show();
                    return;
                }
                return;
        }
    }
}
