package oOOO0O0O.OooOO0;

import android.supportv1.v4.app.FragmentActivity;
import android.view.View;
import android.view.Window;

public final class OyIbF7L6XB extends OooO0OO {
    public final /* synthetic */ FragmentActivity o0000OOO;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OyIbF7L6XB(FragmentActivity fragmentActivity) {
        super(fragmentActivity);
        this.o0000OOO = fragmentActivity;
    }

    public final View Wja3o2vx62(int i) {
        return this.o0000OOO.findViewById(i);
    }

    public final boolean eyd3OXAZgV() {
        Window window = this.o0000OOO.getWindow();
        return (window == null || window.peekDecorView() == null) ? false : true;
    }
}
