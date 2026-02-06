package com.applovin.impl.adview;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PointF;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import com.applovin.impl.k0;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.k;
import com.applovin.sdk.AppLovinSdkUtils;

public class AppLovinTouchToClickListener implements View.OnTouchListener {
    private final long a;

    /* renamed from: b  reason: collision with root package name */
    private final int f3263b;
    private final int c;
    private final ClickRecognitionState d;
    private long e;
    private PointF f;
    private boolean g;
    private final Context h;
    private final OnClickListener i;

    public enum ClickRecognitionState {
        DISABLED,
        ACTION_DOWN,
        ACTION_POINTER_UP,
        ACTION_UP
    }

    public interface OnClickListener {
        void onClick(View view, MotionEvent motionEvent);
    }

    public AppLovinTouchToClickListener(k kVar, l4 l4Var, Context context, OnClickListener onClickListener) {
        this.a = ((Long) kVar.a(l4.g0)).longValue();
        this.f3263b = ((Integer) kVar.a(l4.h0)).intValue();
        this.c = AppLovinSdkUtils.dpToPx(context, ((Integer) kVar.a(l4.l0)).intValue());
        this.d = ClickRecognitionState.values()[((Integer) kVar.a(l4Var)).intValue()];
        this.h = context;
        this.i = onClickListener;
    }

    private void a(View view, MotionEvent motionEvent) {
        this.i.onClick(view, motionEvent);
        this.g = true;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int i2;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked == 6 && !this.g && this.d == ClickRecognitionState.ACTION_POINTER_UP) {
                    a(view, motionEvent);
                }
            } else if (!this.g && this.d == ClickRecognitionState.ACTION_UP) {
                a(view, motionEvent);
            } else if (this.d == ClickRecognitionState.DISABLED) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - this.e;
                float a2 = a(this.f, new PointF(motionEvent.getX(), motionEvent.getY()));
                if (!this.g) {
                    long j = this.a;
                    if ((j < 0 || elapsedRealtime < j) && ((i2 = this.f3263b) < 0 || a2 < ((float) i2))) {
                        a(view, motionEvent);
                    }
                }
            }
        } else if (this.d != ClickRecognitionState.ACTION_DOWN) {
            this.e = SystemClock.elapsedRealtime();
            this.f = new PointF(motionEvent.getX(), motionEvent.getY());
            this.g = false;
        } else if (a(motionEvent)) {
            a(view, motionEvent);
        }
        return true;
    }

    private float a(PointF pointF, PointF pointF2) {
        float f2 = pointF.x - pointF2.x;
        float f3 = pointF.y - pointF2.y;
        return a((float) Math.sqrt((double) ((f3 * f3) + (f2 * f2))));
    }

    private float a(float f2) {
        return f2 / this.h.getResources().getDisplayMetrics().density;
    }

    private boolean a(MotionEvent motionEvent) {
        if (this.c <= 0) {
            return true;
        }
        Point b2 = k0.b(this.h);
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        int i2 = this.c;
        float f2 = (float) i2;
        if (rawX < f2 || rawY < f2 || rawX > ((float) (b2.x - i2)) || rawY > ((float) (b2.y - i2))) {
            return false;
        }
        return true;
    }
}
