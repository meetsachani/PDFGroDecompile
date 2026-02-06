package oOOO0O0O.o0OoOOoO;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o00OoO.C2448o00o0O;

/* renamed from: oOOO0O0O.o0OoOOoO.OooO  reason: case insensitive filesystem */
public abstract class C5065OooO extends LinearLayoutManager {
    private static final float MILLISECONDS_PER_INCH = 100.0f;

    public final void smoothScrollToPosition(RecyclerView recyclerView, C2448o00o0O o00o0o, int i) {
        C5073OooO0oo oooO0oo = new C5073OooO0oo(recyclerView.getContext(), 0);
        oooO0oo.setTargetPosition(i);
        startSmoothScroll(oooO0oo);
    }
}
