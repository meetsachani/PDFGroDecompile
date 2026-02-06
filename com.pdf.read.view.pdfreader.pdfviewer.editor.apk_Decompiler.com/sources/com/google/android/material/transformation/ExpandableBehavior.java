package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o0OoO0o.C3464Wja3o2vx62;
import oOOO0O0O.o0OoOOOo.C5044HISPj7KHQ7;
import oOOO0O0O.o0Ooo0O0.C5349HISPj7KHQ7;

@Deprecated
public abstract class ExpandableBehavior extends C3464Wja3o2vx62 {
    private static final int STATE_COLLAPSED = 2;
    private static final int STATE_EXPANDED = 1;
    private static final int STATE_UNINITIALIZED = 0;
    /* access modifiers changed from: private */
    public int currentState = 0;

    public ExpandableBehavior() {
    }

    public final boolean OooO0O0(CoordinatorLayout coordinatorLayout, View view, int i) {
        C5044HISPj7KHQ7 hISPj7KHQ7;
        int i2;
        int i3 = 1;
        int i4 = C1550OoooOo0.HISPj7KHQ7;
        if (!view.isLaidOut()) {
            List OooO0O0 = coordinatorLayout.OooO0O0(view);
            int size = OooO0O0.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    hISPj7KHQ7 = null;
                    break;
                }
                View view2 = (View) OooO0O0.get(i5);
                if (R7N8DF4OVS(view, view2)) {
                    hISPj7KHQ7 = (C5044HISPj7KHQ7) view2;
                    break;
                }
                i5++;
            }
            if (hISPj7KHQ7 != null) {
                FloatingActionButton floatingActionButton = (FloatingActionButton) hISPj7KHQ7;
                if (!floatingActionButton.R7N8DF4OVS() ? this.currentState == 1 : (i2 = this.currentState) == 0 || i2 == 2) {
                    if (!floatingActionButton.R7N8DF4OVS()) {
                        i3 = 2;
                    }
                    this.currentState = i3;
                    view.getViewTreeObserver().addOnPreDrawListener(new C5349HISPj7KHQ7(this, view, i3, hISPj7KHQ7));
                }
            }
        }
        return false;
    }

    public abstract void OooOOO(View view, View view2, boolean z, boolean z2);

    public abstract boolean R7N8DF4OVS(View view, View view2);

    public final boolean SJowARcXwM(CoordinatorLayout coordinatorLayout, View view, View view2) {
        FloatingActionButton floatingActionButton = (FloatingActionButton) ((C5044HISPj7KHQ7) view2);
        int i = 2;
        if (floatingActionButton.R7N8DF4OVS()) {
            int i2 = this.currentState;
            if (!(i2 == 0 || i2 == 2)) {
                return false;
            }
        } else if (this.currentState != 1) {
            return false;
        }
        if (floatingActionButton.R7N8DF4OVS()) {
            i = 1;
        }
        this.currentState = i;
        OooOOO(floatingActionButton, view, floatingActionButton.R7N8DF4OVS(), true);
        return true;
    }

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
    }
}
