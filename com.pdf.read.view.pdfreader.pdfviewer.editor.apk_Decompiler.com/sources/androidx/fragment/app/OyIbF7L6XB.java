package androidx.fragment.app;

import android.view.View;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.C1834OooO0oO;

public final class OyIbF7L6XB extends C1834OooO0oO {
    public final /* synthetic */ Fragment o0000OO0;

    public OyIbF7L6XB(Fragment fragment) {
        this.o0000OO0 = fragment;
    }

    public final View Wja3o2vx62(int i) {
        Fragment fragment = this.o0000OO0;
        View view = fragment.mView;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException(C0810OooO0o.OooO0o0("Fragment ", fragment, " does not have a view"));
    }

    public final boolean eyd3OXAZgV() {
        return this.o0000OO0.mView != null;
    }
}
