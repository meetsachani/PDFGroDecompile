package oOOO0O0O.o0OoOOOo;

import android.os.Bundle;
import android.view.View;
import android.view.ViewParent;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: oOOO0O0O.o0OoOOOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5045Wja3o2vx62 {
    private boolean expanded = false;
    private int expandedComponentIdHint = 0;
    @NonNull
    private final View widget;

    public C5045Wja3o2vx62(C5044HISPj7KHQ7 hISPj7KHQ7) {
        this.widget = (View) hISPj7KHQ7;
    }

    public final void BsUTWEAMAI(int i) {
        this.expandedComponentIdHint = i;
    }

    public final Bundle DxDJysLV5r() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("expanded", this.expanded);
        bundle.putInt("expandedComponentIdHint", this.expandedComponentIdHint);
        return bundle;
    }

    public final int HISPj7KHQ7() {
        return this.expandedComponentIdHint;
    }

    public final boolean Wja3o2vx62() {
        return this.expanded;
    }

    public final void eyd3OXAZgV(Bundle bundle) {
        this.expanded = bundle.getBoolean("expanded", false);
        this.expandedComponentIdHint = bundle.getInt("expandedComponentIdHint", 0);
        if (this.expanded) {
            ViewParent parent = this.widget.getParent();
            if (parent instanceof CoordinatorLayout) {
                ((CoordinatorLayout) parent).OyIbF7L6XB(this.widget);
            }
        }
    }
}
