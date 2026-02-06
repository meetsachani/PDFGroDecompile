package com.google.android.material.transformation;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import oOOO0O0O.o0OoO0.R7N8DF4OVS;
import oOOO0O0O.o0OoOOo0.C5060cWbN6pumKk;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {
    private final R7N8DF4OVS collapseTiming = new R7N8DF4OVS(0);
    private final R7N8DF4OVS expandTiming = new R7N8DF4OVS(75);

    public FabTransformationScrimBehavior() {
    }

    public final boolean OooOO0o(View view, MotionEvent motionEvent) {
        return false;
    }

    public final AnimatorSet OooOOOo(View view, View view2, boolean z, boolean z2) {
        ObjectAnimator objectAnimator;
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        R7N8DF4OVS r7n8df4ovs = z ? this.expandTiming : this.collapseTiming;
        if (z) {
            if (!z2) {
                view2.setAlpha(0.0f);
            }
            objectAnimator = ObjectAnimator.ofFloat(view2, View.ALPHA, new float[]{1.0f});
        } else {
            objectAnimator = ObjectAnimator.ofFloat(view2, View.ALPHA, new float[]{0.0f});
        }
        r7n8df4ovs.HISPj7KHQ7(objectAnimator);
        arrayList.add(objectAnimator);
        AnimatorSet animatorSet = new AnimatorSet();
        C5505OooOOO0.o00000O(animatorSet, arrayList);
        animatorSet.addListener(new C5060cWbN6pumKk(view2, z));
        return animatorSet;
    }

    public final boolean R7N8DF4OVS(View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
