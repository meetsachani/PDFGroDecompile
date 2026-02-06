package com.google.android.material.bottomappbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.behavior.HideBottomViewOnScrollBehavior;
import java.lang.ref.WeakReference;
import oOOO0O0O.o0OoO0Oo.C5014HISPj7KHQ7;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public class BottomAppBar$Behavior extends HideBottomViewOnScrollBehavior<Object> {
    @NonNull
    private final Rect fabContentRect = new Rect();
    private final View.OnLayoutChangeListener fabLayoutListener = new C5014HISPj7KHQ7(this);
    private int originalBottomMargin;
    /* access modifiers changed from: private */
    public WeakReference<Object> viewRef;

    public BottomAppBar$Behavior() {
    }

    public final boolean OooO0O0(CoordinatorLayout coordinatorLayout, View view, int i) {
        C8900eyd3OXAZgV.OooO0O0(view);
        throw null;
    }

    public final boolean OooOO0(int i, View view, int i2) {
        C8900eyd3OXAZgV.OooO0O0(view);
        throw null;
    }

    public BottomAppBar$Behavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
