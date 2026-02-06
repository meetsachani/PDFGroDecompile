package oOOO0O0O.o00OoO;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000o000.R7N8DF4OVS;

public class o00oO0O extends C1565Wja3o2vx62 {
    public final RecyclerView HISPj7KHQ7;
    private final C2449o00oO0o mItemDelegate;

    public o00oO0O(RecyclerView recyclerView) {
        this.HISPj7KHQ7 = recyclerView;
        C2449o00oO0o o00oo0o = this.mItemDelegate;
        if (o00oo0o != null) {
            this.mItemDelegate = o00oo0o;
        } else {
            this.mItemDelegate = new C2449o00oO0o(this);
        }
    }

    public final C2449o00oO0o HISPj7KHQ7() {
        return this.mItemDelegate;
    }

    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        if ((view instanceof RecyclerView) && !this.HISPj7KHQ7.hasPendingAdapterUpdates()) {
            RecyclerView recyclerView = (RecyclerView) view;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().onInitializeAccessibilityEvent(accessibilityEvent);
            }
        }
    }

    public void onInitializeAccessibilityNodeInfo(View view, R7N8DF4OVS r7n8df4ovs) {
        super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
        RecyclerView recyclerView = this.HISPj7KHQ7;
        if (!recyclerView.hasPendingAdapterUpdates() && recyclerView.getLayoutManager() != null) {
            recyclerView.getLayoutManager().onInitializeAccessibilityNodeInfo(r7n8df4ovs);
        }
    }

    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        if (super.performAccessibilityAction(view, i, bundle)) {
            return true;
        }
        RecyclerView recyclerView = this.HISPj7KHQ7;
        if (recyclerView.hasPendingAdapterUpdates() || recyclerView.getLayoutManager() == null) {
            return false;
        }
        return recyclerView.getLayoutManager().performAccessibilityAction(i, bundle);
    }
}
