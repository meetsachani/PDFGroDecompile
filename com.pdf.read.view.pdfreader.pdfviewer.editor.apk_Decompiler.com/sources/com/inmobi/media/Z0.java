package com.inmobi.media;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o0oo0OOO.C6552Oooo00O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Z0 {
    public final String a = "Z0";

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f4449b = new ArrayList();
    public boolean c;

    public static Y0 a(ValueAnimator valueAnimator, D7 d7) {
        valueAnimator.setDuration(0);
        valueAnimator.setStartDelay(0);
        C5963p8 p8Var = d7.d.k;
        if (p8Var != null) {
            C5948o8 o8Var = p8Var.a;
            C5948o8 o8Var2 = p8Var.f4554b;
            if (o8Var2 != null) {
                valueAnimator.setDuration(o8Var2.a() * ((long) 1000));
            }
            if (o8Var != null) {
                valueAnimator.setStartDelay(o8Var.a() * ((long) 1000));
            }
        }
        return new Y0(valueAnimator);
    }

    public static ValueAnimator b(View view, float f, float f2) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{f, f2});
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ofFloat.addUpdateListener(new C6552Oooo00O(view, 1, layoutParams instanceof I7 ? (I7) layoutParams : null));
        return ofFloat;
    }

    public static final void b(I7 i7, View view, ValueAnimator valueAnimator) {
        C8255OooO0o0.OooOOO0(view, "$view");
        C8255OooO0o0.OooOOO0(valueAnimator, "valueAnimator");
        if (i7 != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            C8255OooO0o0.OooOO0O(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            i7.f4365b = (int) ((Float) animatedValue).floatValue();
        }
        view.setLayoutParams(i7);
        view.requestLayout();
    }

    public static ValueAnimator a(View view, float f, float f2) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(new float[]{f, f2});
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ofFloat.addUpdateListener(new C6552Oooo00O(view, 0, layoutParams instanceof I7 ? (I7) layoutParams : null));
        return ofFloat;
    }

    public static final void a(I7 i7, View view, ValueAnimator valueAnimator) {
        C8255OooO0o0.OooOOO0(view, "$view");
        C8255OooO0o0.OooOOO0(valueAnimator, "valueAnimator");
        if (i7 != null) {
            Object animatedValue = valueAnimator.getAnimatedValue();
            C8255OooO0o0.OooOO0O(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            i7.a = (int) ((Float) animatedValue).floatValue();
        }
        view.setLayoutParams(i7);
        view.requestLayout();
    }

    public final void a(ArrayList arrayList) {
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Y0 y0 = (Y0) it2.next();
                if (!y0.c) {
                    ValueAnimator valueAnimator = y0.a;
                    C8255OooO0o0.OooOO0O(valueAnimator, "null cannot be cast to non-null type android.animation.ValueAnimator");
                    valueAnimator.setCurrentPlayTime(y0.f4442b);
                    valueAnimator.start();
                }
                if (!this.f4449b.contains(y0)) {
                    this.f4449b.add(y0);
                }
            }
        }
    }

    public final void a() {
        if (this.c) {
            this.c = false;
            Iterator it2 = this.f4449b.iterator();
            while (it2.hasNext()) {
                Y0 y0 = (Y0) it2.next();
                ValueAnimator valueAnimator = y0.a;
                C8255OooO0o0.OooOO0O(valueAnimator, "null cannot be cast to non-null type android.animation.ValueAnimator");
                y0.f4442b = valueAnimator.getCurrentPlayTime();
                if (((double) valueAnimator.getAnimatedFraction()) == 1.0d) {
                    y0.c = true;
                }
                valueAnimator.cancel();
            }
        }
    }
}
