package com.artifex.sonui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ListView;

public class ExplorerListView extends ListView {
    private float a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    private float f3762b = 0.0f;

    public ExplorerListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a(context);
    }

    private void a(Context context) {
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.a = motionEvent.getX();
            this.f3762b = motionEvent.getY();
        } else if (action == 2) {
            if (Math.abs(motionEvent.getY() - this.f3762b) < Math.abs(motionEvent.getX() - this.a)) {
                return false;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }
}
