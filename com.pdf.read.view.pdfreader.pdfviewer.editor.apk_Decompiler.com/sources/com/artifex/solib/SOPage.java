package com.artifex.solib;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import com.artifex.solib.animation.SOAnimationCommand;

public class SOPage {
    private long internal;

    public SOPage(long j) {
        this.internal = j;
    }

    private native String getSlideTransitionInternal();

    private native SORender nativeRenderAtZoom(int i, double d, double d2, double d3, Bitmap bitmap, int i2, Bitmap bitmap2, int i3, int i4, int i5, int i6, SORenderListenerInternal sORenderListenerInternal);

    public SORender a(double d, PointF pointF, SOBitmap sOBitmap, o oVar) {
        PointF pointF2 = pointF;
        return a(-2, d, (double) pointF2.x, (double) pointF2.y, sOBitmap, (SOBitmap) null, oVar, true);
    }

    public native void discard();

    public void finalize() throws Throwable {
        try {
            discard();
        } finally {
            super.finalize();
        }
    }

    public native SOAnimationCommand[] getAnimations();

    public native float[] getHorizontalRuler();

    public native String getPageTitle();

    public native float[] getVerticalRuler();

    public void m() {
        discard();
    }

    public void n() {
    }

    public native SOHyperlink objectAtPoint(float f, float f2);

    public q p() {
        return new q(getSlideTransitionInternal());
    }

    public native void select(int i, double d, double d2);

    public native SOSelectionLimits selectionLimits();

    public native void setSelectionLimitsBox(float f, float f2, float f3, float f4);

    public native Point sizeAtZoom(double d);

    public native PointF zoomToFitRect(int i, int i2);

    public SORender a(double d, PointF pointF, SOBitmap sOBitmap, o oVar, boolean z) {
        PointF pointF2 = pointF;
        return a(-2, d, (double) pointF2.x, (double) pointF2.y, sOBitmap, (SOBitmap) null, oVar, z);
    }

    public SORender a(int i, double d, double d2, double d3, SOBitmap sOBitmap, SOBitmap sOBitmap2, o oVar, boolean z) {
        int i2;
        int i3;
        int i4;
        Rect b2 = sOBitmap.b();
        Bitmap a = sOBitmap.a();
        int width = a.getWidth();
        int height = a.getHeight();
        Bitmap a2 = sOBitmap2 != null ? sOBitmap2.a() : null;
        int i5 = b2.left;
        if (i5 < 0 || (i2 = b2.top) < 0 || (i3 = b2.right) > width || (i4 = b2.bottom) > height) {
            throw new IllegalArgumentException("Render rectangle out of range");
        }
        int i6 = i3 - i5;
        final o oVar2 = oVar;
        final boolean z2 = z;
        return nativeRenderAtZoom(i, d, d2, d3, a, width, a2, i5, i2, i6, i4 - i2, new SORenderListenerInternal() {
            public void progress(final int i) {
                if (z2) {
                    SOLib.a((Runnable) new Runnable() {
                        public void run() {
                            oVar2.a(i);
                        }
                    });
                } else {
                    oVar2.a(i);
                }
            }
        });
    }

    public void a(int i, PointF pointF) {
        select(i, (double) pointF.x, (double) pointF.y);
    }

    public void a(RectF rectF) {
        setSelectionLimitsBox(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }
}
