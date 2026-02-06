package androidx.compose.animation;

import androidx.compose.runtime.BsUTWEAMAI;
import oOOO0O0O.OoooOoo.C0806OooO00o;
import oOOO0O0O.OoooOoo.C0807OooO0O0;
import oOOO0O0O.OoooOoo.C0808OooO0OO;
import oOOO0O0O.OoooOoo.C0817OooOOO;
import oOOO0O0O.OoooOoo.C0819OooOOOO;
import oOOO0O0O.OoooOoo.C0825OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class R7N8DF4OVS {
    private final C0807OooO0O0 initialContentExit;
    private C0817OooOOO sizeTransform;
    private final C0825OyIbF7L6XB targetContentEnter;
    private final C3036Oooo0oO targetContentZIndex$delegate = BsUTWEAMAI.cWbN6pumKk(Float.valueOf(0.0f), C3031Oooo00o.o0000Oo);

    public R7N8DF4OVS(C0806OooO00o oooO00o, C0808OooO0OO oooO0OO) {
        AnimatedContentKt$SizeTransform$1 animatedContentKt$SizeTransform$1 = AnimatedContentKt$SizeTransform$1.INSTANCE;
        C8255OooO0o0.OooOOO0(animatedContentKt$SizeTransform$1, "sizeAnimationSpec");
        C0819OooOOOO oooOOOO = new C0819OooOOOO(true, animatedContentKt$SizeTransform$1);
        this.targetContentEnter = oooO00o;
        this.initialContentExit = oooO0OO;
        this.sizeTransform = oooOOOO;
    }

    public final float DxDJysLV5r() {
        return ((Number) this.targetContentZIndex$delegate.getValue()).floatValue();
    }

    public final C0807OooO0O0 HISPj7KHQ7() {
        return this.initialContentExit;
    }

    public final C0817OooOOO Wja3o2vx62() {
        return this.sizeTransform;
    }

    public final C0825OyIbF7L6XB eyd3OXAZgV() {
        return this.targetContentEnter;
    }
}
