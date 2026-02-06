package com.google.android.material.snackbar;

import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import oOOO0O0O.o0Ooo00.C5306OooO00o;
import oOOO0O0O.o0Ooo00.C5307OooO0O0;
import oOOO0O0O.o0Ooo00.C5308OooO0OO;

public class BaseTransientBottomBar$Behavior extends SwipeDismissBehavior<View> {
    @NonNull
    private final C5306OooO00o delegate;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Ooo00.OooO00o, java.lang.Object] */
    public BaseTransientBottomBar$Behavior() {
        ? obj = new Object();
        this.o0000Oo0 = Math.min(Math.max(0.0f, 0.1f), 1.0f);
        this.o0000Oo = Math.min(Math.max(0.0f, 0.6f), 1.0f);
        this.o0000OOO = 0;
        this.delegate = obj;
    }

    public static void OooOOOO(BaseTransientBottomBar$Behavior baseTransientBottomBar$Behavior, C5308OooO0OO oooO0OO) {
        baseTransientBottomBar$Behavior.delegate.Wja3o2vx62(oooO0OO);
    }

    public final boolean OooO00o(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        this.delegate.HISPj7KHQ7(coordinatorLayout, view, motionEvent);
        return super.OooO00o(coordinatorLayout, view, motionEvent);
    }

    public final boolean OooOOO(View view) {
        this.delegate.getClass();
        return view instanceof C5307OooO0O0;
    }
}
