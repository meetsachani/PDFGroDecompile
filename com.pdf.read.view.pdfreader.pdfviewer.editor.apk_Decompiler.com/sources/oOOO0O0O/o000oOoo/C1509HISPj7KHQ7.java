package oOOO0O0O.o000Oooo;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.List;
import oOOO0O0O.o000o000.BsUTWEAMAI;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.o000o000.cWbN6pumKk;

/* renamed from: oOOO0O0O.o000Oooo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1509HISPj7KHQ7 extends View.AccessibilityDelegate {
    public final C1565Wja3o2vx62 HISPj7KHQ7;

    public C1509HISPj7KHQ7(C1565Wja3o2vx62 wja3o2vx62) {
        this.HISPj7KHQ7 = wja3o2vx62;
    }

    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        return this.HISPj7KHQ7.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        cWbN6pumKk accessibilityNodeProvider = this.HISPj7KHQ7.getAccessibilityNodeProvider(view);
        if (accessibilityNodeProvider != null) {
            return (AccessibilityNodeProvider) accessibilityNodeProvider.eyd3OXAZgV();
        }
        return null;
    }

    public final void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.HISPj7KHQ7.onInitializeAccessibilityEvent(view, accessibilityEvent);
    }

    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(accessibilityNodeInfo);
        int i = C1550OoooOo0.HISPj7KHQ7;
        Class<Boolean> cls = Boolean.class;
        Boolean bool = (Boolean) new C1540Oooo0o0(R.id.tag_screen_reader_focusable, cls, 0, 28, 0).eyd3OXAZgV(view);
        r7n8df4ovs.OoooOoo(bool != null && bool.booleanValue());
        Boolean bool2 = (Boolean) new C1540Oooo0o0(R.id.tag_accessibility_heading, cls, 0, 28, 3).eyd3OXAZgV(view);
        r7n8df4ovs.Oooo0o(bool2 != null && bool2.booleanValue());
        r7n8df4ovs.OoooOO0(C1550OoooOo0.BsUTWEAMAI(view));
        r7n8df4ovs.Oooooo0((CharSequence) new C1540Oooo0o0(R.id.tag_state_description, CharSequence.class, 64, 30, 2).eyd3OXAZgV(view));
        this.HISPj7KHQ7.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
        accessibilityNodeInfo.getText();
        List<BsUTWEAMAI> actionList = C1565Wja3o2vx62.getActionList(view);
        for (int i2 = 0; i2 < actionList.size(); i2++) {
            r7n8df4ovs.Wja3o2vx62(actionList.get(i2));
        }
    }

    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        this.HISPj7KHQ7.onPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        return this.HISPj7KHQ7.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        return this.HISPj7KHQ7.performAccessibilityAction(view, i, bundle);
    }

    public final void sendAccessibilityEvent(View view, int i) {
        this.HISPj7KHQ7.sendAccessibilityEvent(view, i);
    }

    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        this.HISPj7KHQ7.sendAccessibilityEventUnchecked(view, accessibilityEvent);
    }
}
