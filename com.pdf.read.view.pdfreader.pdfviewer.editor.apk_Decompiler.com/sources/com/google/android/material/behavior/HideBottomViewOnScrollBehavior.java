package com.google.android.material.behavior;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import java.util.Iterator;
import java.util.LinkedHashSet;
import oOOO0O0O.OooO.C0385OooOo0O;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OoO0.C5010HISPj7KHQ7;
import oOOO0O0O.o0OoO0o.C3464Wja3o2vx62;
import oOOO0O0O.o0ooOOoo.C5654OooO0O0;

public class HideBottomViewOnScrollBehavior<V extends View> extends C3464Wja3o2vx62 {
    private static final int DEFAULT_ENTER_ANIMATION_DURATION_MS = 225;
    private static final int DEFAULT_EXIT_ANIMATION_DURATION_MS = 175;
    private static final int ENTER_ANIM_DURATION_ATTR = 2130969570;
    private static final int ENTER_EXIT_ANIM_EASING_ATTR = 2130969586;
    private static final int EXIT_ANIM_DURATION_ATTR = 2130969576;
    private int additionalHiddenOffsetY = 0;
    /* access modifiers changed from: private */
    @Nullable
    public ViewPropertyAnimator currentAnimator;
    private int currentState = 2;
    private int enterAnimDuration;
    private TimeInterpolator enterAnimInterpolator;
    private int exitAnimDuration;
    private TimeInterpolator exitAnimInterpolator;
    private int height = 0;
    @NonNull
    private final LinkedHashSet<Object> onScrollStateChangedListeners = new LinkedHashSet<>();

    public HideBottomViewOnScrollBehavior() {
    }

    public boolean OooO0O0(CoordinatorLayout coordinatorLayout, View view, int i) {
        this.height = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.enterAnimDuration = C5654OooO0O0.eyd3OXAZgV(view.getContext(), ENTER_ANIM_DURATION_ATTR, DEFAULT_ENTER_ANIMATION_DURATION_MS);
        this.exitAnimDuration = C5654OooO0O0.eyd3OXAZgV(view.getContext(), EXIT_ANIM_DURATION_ATTR, DEFAULT_EXIT_ANIMATION_DURATION_MS);
        Context context = view.getContext();
        int i2 = ENTER_EXIT_ANIM_EASING_ATTR;
        this.enterAnimInterpolator = C5654OooO0O0.DxDJysLV5r(context, i2, C5010HISPj7KHQ7.DxDJysLV5r);
        this.exitAnimInterpolator = C5654OooO0O0.DxDJysLV5r(view.getContext(), i2, C5010HISPj7KHQ7.eyd3OXAZgV);
        return false;
    }

    public final void OooO0o(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int[] iArr) {
        if (i > 0) {
            if (this.currentState != 1) {
                ViewPropertyAnimator viewPropertyAnimator = this.currentAnimator;
                if (viewPropertyAnimator != null) {
                    viewPropertyAnimator.cancel();
                    view.clearAnimation();
                }
                this.currentState = 1;
                Iterator<Object> it2 = this.onScrollStateChangedListeners.iterator();
                if (!it2.hasNext()) {
                    int i4 = this.height + this.additionalHiddenOffsetY;
                    this.currentAnimator = view.animate().translationY((float) i4).setInterpolator(this.exitAnimInterpolator).setDuration((long) this.exitAnimDuration).setListener(new C0385OooOo0O(this, 12));
                    return;
                }
                C2371HISPj7KHQ7.OooOo00(it2.next());
                throw null;
            }
        } else if (i < 0 && this.currentState != 2) {
            ViewPropertyAnimator viewPropertyAnimator2 = this.currentAnimator;
            if (viewPropertyAnimator2 != null) {
                viewPropertyAnimator2.cancel();
                view.clearAnimation();
            }
            this.currentState = 2;
            Iterator<Object> it3 = this.onScrollStateChangedListeners.iterator();
            if (!it3.hasNext()) {
                this.currentAnimator = view.animate().translationY((float) 0).setInterpolator(this.enterAnimInterpolator).setDuration((long) this.enterAnimDuration).setListener(new C0385OooOo0O(this, 12));
                return;
            }
            C2371HISPj7KHQ7.OooOo00(it3.next());
            throw null;
        }
    }

    public boolean OooOO0(int i, View view, int i2) {
        return i == 2;
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
    }
}
