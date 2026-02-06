package oOOO0O0O.Oooo000;

import android.graphics.Rect;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import android.window.BackEvent;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class HISPj7KHQ7 {
    public static int BsUTWEAMAI(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMaximumFlingVelocity(i, i2, i3);
    }

    public static CharSequence DxDJysLV5r(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getContainerTitle();
    }

    public static AccessibilityNodeInfo.AccessibilityAction HISPj7KHQ7() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static int OooO00o(BackEvent backEvent) {
        C8255OooO0o0.OooOOO0(backEvent, "backEvent");
        return backEvent.getSwipeEdge();
    }

    public static float OooO0O0(BackEvent backEvent) {
        C8255OooO0o0.OooOOO0(backEvent, "backEvent");
        return backEvent.getTouchX();
    }

    public static float OooO0OO(BackEvent backEvent) {
        C8255OooO0o0.OooOOO0(backEvent, "backEvent");
        return backEvent.getTouchY();
    }

    public static void OyIbF7L6XB(TextView textView, int i, float f) {
        textView.setLineHeight(i, f);
    }

    public static int R7N8DF4OVS(ViewConfiguration viewConfiguration, int i, int i2, int i3) {
        return viewConfiguration.getScaledMinimumFlingVelocity(i, i2, i3);
    }

    public static float SJowARcXwM(BackEvent backEvent) {
        C8255OooO0o0.OooOOO0(backEvent, "backEvent");
        return backEvent.getProgress();
    }

    public static float Wja3o2vx62(VelocityTracker velocityTracker, int i) {
        return velocityTracker.getAxisVelocity(i);
    }

    public static boolean cWbN6pumKk(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isAccessibilityDataSensitive();
    }

    public static void eyd3OXAZgV(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
        accessibilityNodeInfo.getBoundsInWindow(rect);
    }
}
