package oOOO0O0O.o0OoO0o;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* renamed from: oOOO0O0O.o0OoO0o.DxDJysLV5r  reason: case insensitive filesystem */
public final class C3460DxDJysLV5r implements ViewGroup.OnHierarchyChangeListener {
    public final /* synthetic */ CoordinatorLayout o0000OO0;

    public C3460DxDJysLV5r(CoordinatorLayout coordinatorLayout) {
        this.o0000OO0 = coordinatorLayout;
    }

    public final void onChildViewAdded(View view, View view2) {
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = this.o0000OO0.o0000OO0;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewAdded(view, view2);
        }
    }

    public final void onChildViewRemoved(View view, View view2) {
        CoordinatorLayout coordinatorLayout = this.o0000OO0;
        coordinatorLayout.OooO0oO(2);
        ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener = coordinatorLayout.o0000OO0;
        if (onHierarchyChangeListener != null) {
            onHierarchyChangeListener.onChildViewRemoved(view, view2);
        }
    }
}
