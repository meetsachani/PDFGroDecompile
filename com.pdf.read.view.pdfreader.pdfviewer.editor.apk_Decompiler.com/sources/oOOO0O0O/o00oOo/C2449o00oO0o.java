package oOOO0O0O.o00OoO;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import java.util.WeakHashMap;
import oOOO0O0O.o000Oooo.C1509HISPj7KHQ7;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o000o000.cWbN6pumKk;

/* renamed from: oOOO0O0O.o00OoO.o00oO0o  reason: case insensitive filesystem */
public final class C2449o00oO0o extends C1565Wja3o2vx62 {
    public final o00oO0O HISPj7KHQ7;
    private Map<View, C1565Wja3o2vx62> mOriginalItemDelegates = new WeakHashMap();

    public C2449o00oO0o(o00oO0O o00oo0o) {
        this.HISPj7KHQ7 = o00oo0o;
    }

    public final C1565Wja3o2vx62 HISPj7KHQ7(View view) {
        return this.mOriginalItemDelegates.remove(view);
    }

    public final void Wja3o2vx62(View view) {
        View.AccessibilityDelegate DxDJysLV5r = C1550OoooOo0.DxDJysLV5r(view);
        C1565Wja3o2vx62 wja3o2vx62 = DxDJysLV5r == null ? null : DxDJysLV5r instanceof C1509HISPj7KHQ7 ? ((C1509HISPj7KHQ7) DxDJysLV5r).HISPj7KHQ7 : new C1565Wja3o2vx62(DxDJysLV5r);
        if (wja3o2vx62 != null && wja3o2vx62 != this) {
            this.mOriginalItemDelegates.put(view, wja3o2vx62);
        }
    }

    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C1565Wja3o2vx62 wja3o2vx62 = this.mOriginalItemDelegates.get(view);
        return wja3o2vx62 != null ? wja3o2vx62.dispatchPopulateAccessibilityEvent(view, accessibilityEvent) : super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public final cWbN6pumKk getAccessibilityNodeProvider(View view) {
        C1565Wja3o2vx62 wja3o2vx62 = this.mOriginalItemDelegates.get(view);
        return wja3o2vx62 != null ? wja3o2vx62.getAccessibilityNodeProvider(view) : super.getAccessibilityNodeProvider(view);
    }

    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C1565Wja3o2vx62 wja3o2vx62 = this.mOriginalItemDelegates.get(view);
        if (wja3o2vx62 != null) {
            wja3o2vx62.onInitializeAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final void onInitializeAccessibilityNodeInfo(View view, R7N8DF4OVS r7n8df4ovs) {
        o00oO0O o00oo0o = this.HISPj7KHQ7;
        if (!o00oo0o.HISPj7KHQ7.hasPendingAdapterUpdates()) {
            RecyclerView recyclerView = o00oo0o.HISPj7KHQ7;
            if (recyclerView.getLayoutManager() != null) {
                recyclerView.getLayoutManager().onInitializeAccessibilityNodeInfoForItem(view, r7n8df4ovs);
                C1565Wja3o2vx62 wja3o2vx62 = this.mOriginalItemDelegates.get(view);
                if (wja3o2vx62 != null) {
                    wja3o2vx62.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
                    return;
                } else {
                    super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
                    return;
                }
            }
        }
        super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
    }

    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        C1565Wja3o2vx62 wja3o2vx62 = this.mOriginalItemDelegates.get(view);
        if (wja3o2vx62 != null) {
            wja3o2vx62.onPopulateAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        C1565Wja3o2vx62 wja3o2vx62 = this.mOriginalItemDelegates.get(viewGroup);
        return wja3o2vx62 != null ? wja3o2vx62.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent) : super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        o00oO0O o00oo0o = this.HISPj7KHQ7;
        if (o00oo0o.HISPj7KHQ7.hasPendingAdapterUpdates() || o00oo0o.HISPj7KHQ7.getLayoutManager() == null) {
            return super.performAccessibilityAction(view, i, bundle);
        }
        C1565Wja3o2vx62 wja3o2vx62 = this.mOriginalItemDelegates.get(view);
        if (wja3o2vx62 != null) {
            if (wja3o2vx62.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
        } else if (super.performAccessibilityAction(view, i, bundle)) {
            return true;
        }
        return o00oo0o.HISPj7KHQ7.getLayoutManager().performAccessibilityActionForItem(view, i, bundle);
    }

    public final void sendAccessibilityEvent(View view, int i) {
        C1565Wja3o2vx62 wja3o2vx62 = this.mOriginalItemDelegates.get(view);
        if (wja3o2vx62 != null) {
            wja3o2vx62.sendAccessibilityEvent(view, i);
        } else {
            super.sendAccessibilityEvent(view, i);
        }
    }

    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        C1565Wja3o2vx62 wja3o2vx62 = this.mOriginalItemDelegates.get(view);
        if (wja3o2vx62 != null) {
            wja3o2vx62.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        } else {
            super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        }
    }
}
