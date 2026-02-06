package oOOO0O0O.o0Ooo0O0;

import android.view.View;
import android.view.ViewTreeObserver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.transformation.ExpandableBehavior;
import oOOO0O0O.o0OoOOOo.C5044HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0Ooo0O0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5349HISPj7KHQ7 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ View o0000OO0;
    public final /* synthetic */ C5044HISPj7KHQ7 o0000OOO;
    public final /* synthetic */ ExpandableBehavior o0000OOo;

    public C5349HISPj7KHQ7(ExpandableBehavior expandableBehavior, View view, int i, C5044HISPj7KHQ7 hISPj7KHQ7) {
        this.o0000OOo = expandableBehavior;
        this.o0000OO0 = view;
        this.o0000OO = i;
        this.o0000OOO = hISPj7KHQ7;
    }

    public final boolean onPreDraw() {
        View view = this.o0000OO0;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        ExpandableBehavior expandableBehavior = this.o0000OOo;
        if (expandableBehavior.currentState == this.o0000OO) {
            C5044HISPj7KHQ7 hISPj7KHQ7 = this.o0000OOO;
            expandableBehavior.OooOOO((View) hISPj7KHQ7, view, ((FloatingActionButton) hISPj7KHQ7).R7N8DF4OVS(), false);
        }
        return false;
    }
}
