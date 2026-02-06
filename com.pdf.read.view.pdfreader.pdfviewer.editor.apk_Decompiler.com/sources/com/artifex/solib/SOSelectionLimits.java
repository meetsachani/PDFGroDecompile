package com.artifex.solib;

import android.graphics.PointF;
import android.graphics.RectF;

public class SOSelectionLimits {
    private long internal;

    public SOSelectionLimits() {
    }

    private native void destroy();

    public native void combineWith(SOSelectionLimits sOSelectionLimits);

    public void finalize() throws Throwable {
        try {
            destroy();
        } finally {
            super.finalize();
        }
    }

    public native RectF getBox();

    public native PointF getEnd();

    public native boolean getHasSelectionEnd();

    public native boolean getHasSelectionStart();

    public native boolean getIsActive();

    public native boolean getIsCaret();

    public native PointF getStart();

    public SOSelectionLimits(long j) {
        this.internal = j;
    }
}
