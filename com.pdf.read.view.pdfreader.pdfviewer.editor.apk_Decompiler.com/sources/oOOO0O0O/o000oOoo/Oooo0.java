package oOOO0O0O.o000Oooo;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

public abstract class Oooo0 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    private static Map<VelocityTracker, C1537Oooo0O0> sFallbackTrackers = Collections.synchronizedMap(new WeakHashMap());

    public static void HISPj7KHQ7(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!sFallbackTrackers.containsKey(velocityTracker)) {
                sFallbackTrackers.put(velocityTracker, new C1537Oooo0O0());
            }
            sFallbackTrackers.get(velocityTracker).HISPj7KHQ7(motionEvent);
        }
    }

    public static C1537Oooo0O0 Wja3o2vx62(VelocityTracker velocityTracker) {
        return sFallbackTrackers.get(velocityTracker);
    }
}
