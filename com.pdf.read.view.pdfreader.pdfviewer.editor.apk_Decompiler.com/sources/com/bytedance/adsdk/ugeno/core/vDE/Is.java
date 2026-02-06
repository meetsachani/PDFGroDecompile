package com.bytedance.adsdk.ugeno.core.vDE;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.vDE.Eq;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Is {
    /* access modifiers changed from: private */
    public Set<String> Eq = Collections.synchronizedSet(new HashSet());
    public String Is = "GesThrough_";
    /* access modifiers changed from: private */
    public List<MotionEvent> vDE = new ArrayList();

    public void Is(Eq eq, MotionEvent motionEvent) {
        if (eq != null && motionEvent != null && this.vDE != null) {
            this.Is = "GesThrough_" + eq.Tf();
            int[] iArr = new int[2];
            eq.PLq().getLocationInWindow(iArr);
            int i = iArr[0];
            int i2 = iArr[1];
            if (motionEvent.getAction() == 0) {
                this.vDE.clear();
            }
            MotionEvent obtain = MotionEvent.obtain(motionEvent);
            obtain.offsetLocation((float) i, (float) i2);
            this.vDE.add(obtain);
        }
    }

    public boolean Is(MotionEvent motionEvent) {
        if (motionEvent == null || this.Eq == null) {
            return false;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        long downTime = motionEvent.getDownTime();
        return this.Eq.contains(downTime + "_" + pointerId);
    }

    public void Is(Eq eq) {
        if (!this.vDE.isEmpty() && this.Eq != null && eq != null && eq.PLq() != null && eq.PLq().getRootView() != null) {
            final View rootView = eq.PLq().getRootView();
            String str = this.Is;
            Log.d(str, "Re-dispatch motionEvents.size(): " + this.vDE.size());
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
                public void run() {
                    for (MotionEvent motionEvent : Is.this.vDE) {
                        if (motionEvent != null) {
                            int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                            long downTime = motionEvent.getDownTime();
                            Is.this.Eq.add(downTime + "_" + pointerId);
                            rootView.dispatchTouchEvent(motionEvent);
                            motionEvent.recycle();
                        }
                    }
                    Is.this.vDE.clear();
                }
            }, 300);
        }
    }
}
