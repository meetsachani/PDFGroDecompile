package oOOO0O0O.OoooO0;

import android.os.Handler;
import android.widget.AbsListView;

/* renamed from: oOOO0O0O.OoooO0.o00ooo  reason: case insensitive filesystem */
public final class C0739o00ooo implements AbsListView.OnScrollListener {
    public final /* synthetic */ C0738o00oO0o HISPj7KHQ7;

    public C0739o00ooo(C0738o00oO0o o00oo0o) {
        this.HISPj7KHQ7 = o00oo0o;
    }

    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }

    public final void onScrollStateChanged(AbsListView absListView, int i) {
        if (i == 1) {
            C0738o00oO0o o00oo0o = this.HISPj7KHQ7;
            if (o00oo0o.o0000Oo0.getInputMethodMode() != 2 && o00oo0o.o0000Oo0.getContentView() != null) {
                Handler handler = o00oo0o.o0000OOo;
                o00O0O o00o0o = o00oo0o.o0000OOO;
                handler.removeCallbacks(o00o0o);
                o00o0o.run();
            }
        }
    }
}
