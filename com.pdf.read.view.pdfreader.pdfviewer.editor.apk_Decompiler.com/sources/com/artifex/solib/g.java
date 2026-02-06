package com.artifex.solib;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;

public class g extends SOSelectionLimits {
    private Rect a = null;

    /* renamed from: b  reason: collision with root package name */
    private boolean f3676b;

    public g(PointF pointF, PointF pointF2, boolean z) {
        this.a = new Rect((int) pointF.x, (int) pointF.y, (int) pointF2.x, (int) pointF2.y);
        this.f3676b = z;
    }

    public void combineWith(SOSelectionLimits sOSelectionLimits) {
    }

    public void finalize() throws Throwable {
    }

    public RectF getBox() {
        Rect rect = this.a;
        return new RectF((float) rect.left, (float) rect.top, (float) rect.right, (float) rect.bottom);
    }

    public PointF getEnd() {
        Rect rect = this.a;
        return new PointF((float) rect.right, (float) rect.bottom);
    }

    public boolean getHasSelectionEnd() {
        return this.f3676b && this.a != null;
    }

    public boolean getHasSelectionStart() {
        return this.f3676b && this.a != null;
    }

    public boolean getIsActive() {
        return this.f3676b;
    }

    public boolean getIsCaret() {
        return false;
    }

    public PointF getStart() {
        Rect rect = this.a;
        return new PointF((float) rect.left, (float) rect.top);
    }

    public g(Rect rect, boolean z) {
        this.a = new Rect(rect);
        this.f3676b = z;
    }
}
