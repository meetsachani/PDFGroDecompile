package com.google.android.material.behavior;

import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000o000.BsUTWEAMAI;
import oOOO0O0O.o000o0O0.C1602SJowARcXwM;
import oOOO0O0O.o000o0O0.C1604cWbN6pumKk;
import oOOO0O0O.o0OoO0o.C3464Wja3o2vx62;
import oOOO0O0O.o0Ooo00.C5314R7N8DF4OVS;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.o0ooOOO0.C5648HISPj7KHQ7;

public class SwipeDismissBehavior<V extends View> extends C3464Wja3o2vx62 {
    private static final float DEFAULT_ALPHA_END_DISTANCE = 0.5f;
    private static final float DEFAULT_ALPHA_START_DISTANCE = 0.0f;
    private static final float DEFAULT_DRAG_DISMISS_THRESHOLD = 0.5f;
    private final C1604cWbN6pumKk dragCallback = new C5648HISPj7KHQ7(this);
    private boolean interceptingEvents;
    public C5314R7N8DF4OVS o0000OO;
    public C1602SJowARcXwM o0000OO0;
    public int o0000OOO = 2;
    public final float o0000OOo = 0.5f;
    public float o0000Oo = 0.5f;
    public float o0000Oo0 = DEFAULT_ALPHA_START_DISTANCE;
    /* access modifiers changed from: private */
    public boolean requestingDisallowInterceptTouchEvent;
    private float sensitivity = DEFAULT_ALPHA_START_DISTANCE;
    private boolean sensitivitySet;

    public boolean OooO00o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        boolean z = this.interceptingEvents;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            z = coordinatorLayout.OooO0o((int) motionEvent.getX(), view, (int) motionEvent.getY());
            this.interceptingEvents = z;
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.interceptingEvents = false;
        }
        if (!z) {
            return false;
        }
        if (this.o0000OO0 == null) {
            this.o0000OO0 = this.sensitivitySet ? C1602SJowARcXwM.OyIbF7L6XB(coordinatorLayout, this.sensitivity, this.dragCallback) : new C1602SJowARcXwM(coordinatorLayout.getContext(), coordinatorLayout, this.dragCallback);
        }
        return !this.requestingDisallowInterceptTouchEvent && this.o0000OO0.OooOOoo(motionEvent);
    }

    public final boolean OooO0O0(CoordinatorLayout coordinatorLayout, View view, int i) {
        int i2 = C1550OoooOo0.HISPj7KHQ7;
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
            C1550OoooOo0.OooO0O0(1048576, view);
            C1550OoooOo0.SJowARcXwM(0, view);
            if (OooOOO(view)) {
                C1550OoooOo0.OooO0OO(view, BsUTWEAMAI.OooO0OO, new C3471R7N8DF4OVS(this, 1));
            }
        }
        return false;
    }

    public final boolean OooOO0o(View view, MotionEvent motionEvent) {
        if (this.o0000OO0 == null) {
            return false;
        }
        if (this.requestingDisallowInterceptTouchEvent && motionEvent.getActionMasked() == 3) {
            return true;
        }
        this.o0000OO0.OooO(motionEvent);
        return true;
    }

    public boolean OooOOO(View view) {
        return true;
    }
}
