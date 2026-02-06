package oOOO0O0O.o0000Oo0;

import android.view.View;
import androidx.compose.runtime.C0347OooO0o0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class o0OO00O implements View.OnAttachStateChangeListener {
    public final /* synthetic */ C0347OooO0o0 o0000OO;
    public final /* synthetic */ View o0000OO0;

    public o0OO00O(View view, C0347OooO0o0 oooO0o0) {
        this.o0000OO0 = view;
        this.o0000OO = oooO0o0;
    }

    public final void onViewAttachedToWindow(View view) {
        C8255OooO0o0.OooOOO0(view, "v");
    }

    public final void onViewDetachedFromWindow(View view) {
        C8255OooO0o0.OooOOO0(view, "v");
        this.o0000OO0.removeOnAttachStateChangeListener(this);
        this.o0000OO.Oooo0oO();
    }
}
