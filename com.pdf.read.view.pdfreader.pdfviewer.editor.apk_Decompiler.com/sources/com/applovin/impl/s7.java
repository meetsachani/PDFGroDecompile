package com.applovin.impl;

import android.app.Activity;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;
import android.view.animation.Animation;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinSdkUtils;

public class s7 {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final o f3471b;
    private final View c;

    public s7(View view, k kVar) {
        this.a = kVar;
        this.f3471b = kVar.O();
        this.c = view;
    }

    public long a(y2 y2Var) {
        long j;
        if (o.a()) {
            this.f3471b.a("ViewabilityTracker", "Checking visibility...");
        }
        Point b2 = k0.b(this.c.getContext());
        if (!this.c.isShown()) {
            if (o.a()) {
                this.f3471b.b("ViewabilityTracker", "View is hidden");
            }
            j = 2;
        } else {
            j = 0;
        }
        if (this.c.getAlpha() < y2Var.c0()) {
            if (o.a()) {
                this.f3471b.b("ViewabilityTracker", "View is transparent");
            }
            j |= 4;
        }
        Animation animation = this.c.getAnimation();
        if (animation != null && animation.hasStarted() && !animation.hasEnded()) {
            if (o.a()) {
                this.f3471b.b("ViewabilityTracker", "View is animating");
            }
            j |= 8;
        }
        if (this.c.getParent() == null) {
            if (o.a()) {
                this.f3471b.b("ViewabilityTracker", "No parent view found");
            }
            j |= 16;
        }
        int pxToDp = AppLovinSdkUtils.pxToDp(this.c.getContext(), this.c.getWidth());
        if (pxToDp < Math.min(y2Var.i0(), b2.x)) {
            if (o.a()) {
                o oVar = this.f3471b;
                oVar.b("ViewabilityTracker", "View has width (" + pxToDp + ") below threshold");
            }
            j |= 32;
        }
        int pxToDp2 = AppLovinSdkUtils.pxToDp(this.c.getContext(), this.c.getHeight());
        if (pxToDp2 < y2Var.e0()) {
            if (o.a()) {
                o oVar2 = this.f3471b;
                oVar2.b("ViewabilityTracker", "View has height (" + pxToDp2 + ") below threshold");
            }
            j |= 64;
        }
        Rect rect = new Rect(0, 0, b2.x, b2.y);
        int[] iArr = {-1, -1};
        this.c.getLocationOnScreen(iArr);
        int i = iArr[0];
        Rect rect2 = new Rect(i, iArr[1], this.c.getWidth() + i, this.c.getHeight() + iArr[1]);
        if (!Rect.intersects(rect, rect2)) {
            if (o.a()) {
                o oVar3 = this.f3471b;
                oVar3.b("ViewabilityTracker", "Rect (" + rect2 + ") outside of screen's bounds (" + rect + ")");
            }
            j |= 128;
        }
        Activity b3 = this.a.e().b();
        if (b3 != null && !r7.a(this.c, b3)) {
            if (o.a()) {
                this.f3471b.b("ViewabilityTracker", "View is not in top activity's view hierarchy");
            }
            j |= 256;
        }
        if (o.a()) {
            o oVar4 = this.f3471b;
            oVar4.a("ViewabilityTracker", "Returning flags: " + Long.toBinaryString(j));
        }
        return j;
    }
}
