package oOOO0O0O.o0000Oo0;

import android.view.PointerIcon;
import android.view.View;
import oOOO0O0O.o000OO.C1413OooO0Oo;
import oOOO0O0O.o000OO.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.OooOOo0  reason: case insensitive filesystem */
public final class C1227OooOOo0 {
    public static final C1227OooOOo0 HISPj7KHQ7 = new Object();

    public final void HISPj7KHQ7(View view, C1413OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(view, "view");
        PointerIcon systemIcon = oooO0Oo instanceof HISPj7KHQ7 ? PointerIcon.getSystemIcon(view.getContext(), ((HISPj7KHQ7) oooO0Oo).HISPj7KHQ7()) : PointerIcon.getSystemIcon(view.getContext(), 1000);
        if (!C8255OooO0o0.OooO0o(view.getPointerIcon(), systemIcon)) {
            view.setPointerIcon(systemIcon);
        }
    }
}
