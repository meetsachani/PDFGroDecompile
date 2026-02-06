package oOOO0O0O.o000ooo0;

import androidx.fragment.app.Fragment;

/* renamed from: oOOO0O0O.o000ooo0.OooO00o  reason: case insensitive filesystem */
public final class C1828OooO00o implements Runnable {
    public final /* synthetic */ Fragment o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C1828OooO00o(Fragment fragment, int i) {
        this.o0000OO0 = i;
        this.o0000OO = fragment;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.startPostponedEnterTransition();
                return;
            default:
                this.o0000OO.callStartTransitionListener(false);
                return;
        }
    }
}
