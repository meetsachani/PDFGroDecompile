package oOOO0O0O.o0000Oo0;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.node.BsUTWEAMAI;
import androidx.compose.ui.viewinterop.eyd3OXAZgV;
import java.util.HashMap;
import java.util.Set;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000Oo0.OooOoO  reason: case insensitive filesystem */
public final class C1232OooOoO extends ViewGroup {
    private final HashMap<eyd3OXAZgV, BsUTWEAMAI> holderToLayoutNode = new HashMap<>();
    private final HashMap<BsUTWEAMAI, eyd3OXAZgV> layoutNodeToHolder = new HashMap<>();

    public C1232OooOoO(Context context) {
        super(context);
        setClipChildren(false);
    }

    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    public final HashMap<eyd3OXAZgV, BsUTWEAMAI> getHolderToLayoutNode() {
        return this.holderToLayoutNode;
    }

    public final HashMap<BsUTWEAMAI, eyd3OXAZgV> getLayoutNodeToHolder() {
        return this.layoutNodeToHolder;
    }

    public final /* bridge */ /* synthetic */ ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        return null;
    }

    public final void onDescendantInvalidated(View view, View view2) {
        C8255OooO0o0.OooOOO0(view, "child");
        C8255OooO0o0.OooOOO0(view2, "target");
    }

    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Set<eyd3OXAZgV> keySet = this.holderToLayoutNode.keySet();
        C8255OooO0o0.OooOO0o(keySet, "holderToLayoutNode.keys");
        for (eyd3OXAZgV eyd3oxazgv : keySet) {
            eyd3oxazgv.layout(eyd3oxazgv.getLeft(), eyd3oxazgv.getTop(), eyd3oxazgv.getRight(), eyd3oxazgv.getBottom());
        }
    }

    public final void onMeasure(int i, int i2) {
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (View.MeasureSpec.getMode(i2) == 1073741824) {
            setMeasuredDimension(View.MeasureSpec.getSize(i), View.MeasureSpec.getSize(i2));
            Set<eyd3OXAZgV> keySet = this.holderToLayoutNode.keySet();
            C8255OooO0o0.OooOO0o(keySet, "holderToLayoutNode.keys");
            for (eyd3OXAZgV OooO0Oo : keySet) {
                OooO0Oo.OooO0Oo();
            }
        } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
    }

    public final void requestLayout() {
        cleanupLayoutState(this);
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            BsUTWEAMAI bsUTWEAMAI = this.holderToLayoutNode.get(childAt);
            if (childAt.isLayoutRequested() && bsUTWEAMAI != null) {
                int i2 = BsUTWEAMAI.o0000OO0;
                bsUTWEAMAI.o0Oo0oo(false);
            }
        }
    }

    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}
