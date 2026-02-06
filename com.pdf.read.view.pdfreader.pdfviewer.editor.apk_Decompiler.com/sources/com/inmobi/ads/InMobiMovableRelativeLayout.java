package com.inmobi.ads;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.inmobi.media.C5885k5;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InMobiMovableRelativeLayout extends RelativeLayout {
    @NotNull
    public static final C5885k5 Companion = new C5885k5();
    public WeakReference a = new WeakReference((Object) null);

    /* renamed from: b  reason: collision with root package name */
    public ViewGroup.LayoutParams f4319b;
    public boolean c = true;
    public float d;
    public float e;

    public InMobiMovableRelativeLayout(@Nullable Context context) {
        super(context);
        setBackgroundColor(Color.parseColor("#00000000"));
    }

    private final void setParentView(ViewGroup viewGroup) {
        this.a = new WeakReference(viewGroup);
    }

    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        C8255OooO0o0.OooOO0O(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        setParentView((ViewGroup) parent);
        if (this.f4319b == null) {
            this.f4319b = getLayoutParams();
        }
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setParentView((ViewGroup) null);
    }

    public boolean onInterceptTouchEvent(@NotNull MotionEvent motionEvent) {
        ViewGroup viewGroup;
        C8255OooO0o0.OooOOO0(motionEvent, "ev");
        if (this.c) {
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            int action = motionEvent.getAction();
            if (action == 0) {
                this.d = rawX;
                this.e = rawY;
            } else if (action == 2 && (viewGroup = (ViewGroup) this.a.get()) != null) {
                int left = (int) (((float) getLeft()) + (rawX - this.d));
                int top = (int) (((float) getTop()) + (rawY - this.e));
                int paddingLeft = viewGroup.getPaddingLeft();
                int paddingTop = viewGroup.getPaddingTop();
                int width = viewGroup.getWidth() - viewGroup.getPaddingRight();
                int height = viewGroup.getHeight() - viewGroup.getPaddingBottom();
                int max = Math.max(paddingLeft, Math.min(left, width - getWidth()));
                int max2 = Math.max(paddingTop, Math.min(top, height - getHeight()));
                layout(max, max2, getWidth() + max, getHeight() + max2);
                this.d = rawX;
                this.e = rawY;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public final void resetPosition() {
        setLayoutParams(this.f4319b);
    }

    public final void setIsMovable(boolean z) {
        this.c = z;
    }

    public InMobiMovableRelativeLayout(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setBackgroundColor(Color.parseColor("#00000000"));
    }

    public InMobiMovableRelativeLayout(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        setBackgroundColor(Color.parseColor("#00000000"));
    }
}
