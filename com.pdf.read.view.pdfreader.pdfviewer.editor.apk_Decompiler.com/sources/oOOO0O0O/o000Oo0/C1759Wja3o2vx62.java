package oOOO0O0O.o000oo0;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.List;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000o000.BsUTWEAMAI;
import oOOO0O0O.o000o000.R7N8DF4OVS;

/* renamed from: oOOO0O0O.o000oo0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C1759Wja3o2vx62 extends C1565Wja3o2vx62 {
    public final /* synthetic */ DrawerLayout HISPj7KHQ7;
    private final Rect mTmpRect = new Rect();

    public C1759Wja3o2vx62(DrawerLayout drawerLayout) {
        this.HISPj7KHQ7 = drawerLayout;
    }

    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        CharSequence OooO00o;
        if (accessibilityEvent.getEventType() != 32) {
            return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
        List<CharSequence> text = accessibilityEvent.getText();
        DrawerLayout drawerLayout = this.HISPj7KHQ7;
        View SJowARcXwM = drawerLayout.SJowARcXwM();
        if (SJowARcXwM == null || (OooO00o = drawerLayout.OooO00o(drawerLayout.OooO0O0(SJowARcXwM))) == null) {
            return true;
        }
        text.add(OooO00o);
        return true;
    }

    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
    }

    public final void onInitializeAccessibilityNodeInfo(View view, R7N8DF4OVS r7n8df4ovs) {
        if (DrawerLayout.o0000OO) {
            super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
        } else {
            R7N8DF4OVS OooOOoo = R7N8DF4OVS.OooOOoo(r7n8df4ovs);
            super.onInitializeAccessibilityNodeInfo(view, OooOOoo);
            r7n8df4ovs.OooooOo(view);
            int i = C1550OoooOo0.HISPj7KHQ7;
            ViewParent parentForAccessibility = view.getParentForAccessibility();
            if (parentForAccessibility instanceof View) {
                r7n8df4ovs.OoooOOO((View) parentForAccessibility);
            }
            Rect rect = this.mTmpRect;
            OooOOoo.OooO00o(rect);
            r7n8df4ovs.OooOo(rect);
            r7n8df4ovs.ooOO(OooOOoo.OooOOo());
            r7n8df4ovs.OoooO(OooOOoo.OooO0o());
            r7n8df4ovs.OooOoOO(OooOOoo.OooO0OO());
            r7n8df4ovs.OooOooo(OooOOoo.OooO0Oo());
            r7n8df4ovs.Oooo0(OooOOoo.OooOO0O());
            r7n8df4ovs.Oooo0o0(OooOOoo.OooOOO0());
            r7n8df4ovs.OooOo0O(OooOOoo.OooO());
            r7n8df4ovs.Ooooo0o(OooOOoo.OooOOOo());
            r7n8df4ovs.HISPj7KHQ7(OooOOoo.cWbN6pumKk());
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (DrawerLayout.OooO0OO(childAt)) {
                    r7n8df4ovs.DxDJysLV5r(childAt);
                }
            }
        }
        r7n8df4ovs.OooOoOO("androidx.drawerlayout.widget.DrawerLayout");
        r7n8df4ovs.Oooo0OO(false);
        r7n8df4ovs.Oooo0o0(false);
        r7n8df4ovs.OooOo0(BsUTWEAMAI.eyd3OXAZgV);
        r7n8df4ovs.OooOo0(BsUTWEAMAI.DxDJysLV5r);
    }

    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        if (DrawerLayout.o0000OO || DrawerLayout.OooO0OO(view)) {
            return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
        return false;
    }
}
