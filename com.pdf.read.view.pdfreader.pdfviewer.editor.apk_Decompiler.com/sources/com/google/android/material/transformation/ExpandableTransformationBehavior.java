package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.Nullable;
import oOOO0O0O.OooO.C0385OooOo0O;

@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {
    /* access modifiers changed from: private */
    @Nullable
    public AnimatorSet currentAnimation;

    public ExpandableTransformationBehavior() {
    }

    public void OooOOO(View view, View view2, boolean z, boolean z2) {
        AnimatorSet animatorSet = this.currentAnimation;
        boolean z3 = animatorSet != null;
        if (z3) {
            animatorSet.cancel();
        }
        AnimatorSet OooOOOo = OooOOOo(view, view2, z, z3);
        this.currentAnimation = OooOOOo;
        OooOOOo.addListener(new C0385OooOo0O(this, 9));
        this.currentAnimation.start();
        if (!z2) {
            this.currentAnimation.end();
        }
    }

    public abstract AnimatorSet OooOOOo(View view, View view2, boolean z, boolean z2);

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
