package oOOO0O0O.o0OoOo00;

import android.animation.Animator;
import android.animation.ValueAnimator;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import oOOO0O0O.OooO.C0385OooOo0O;

/* renamed from: oOOO0O0O.o0OoOo00.OooOO0  reason: case insensitive filesystem */
public final class C5111OooOO0 {
    public ValueAnimator HISPj7KHQ7 = null;
    private final Animator.AnimatorListener animationListener = new C0385OooOo0O(this, 7);
    @Nullable
    private C5102OooO lastMatch = null;
    private final ArrayList<C5102OooO> tuples = new ArrayList<>();

    public final void HISPj7KHQ7(int[] iArr, ValueAnimator valueAnimator) {
        Object obj = new Object();
        valueAnimator.addListener(this.animationListener);
        this.tuples.add(obj);
    }
}
