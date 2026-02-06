package oOOO0O0O.Ooooo00;

import androidx.compose.animation.core.AnimationEndReason;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Ooooo00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C0883Wja3o2vx62 {
    private final AnimationEndReason endReason;
    private final C0831BsUTWEAMAI endState;

    public C0883Wja3o2vx62(C0831BsUTWEAMAI bsUTWEAMAI, AnimationEndReason animationEndReason) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "endState");
        C8255OooO0o0.OooOOO0(animationEndReason, "endReason");
        this.endState = bsUTWEAMAI;
        this.endReason = animationEndReason;
    }

    public final AnimationEndReason HISPj7KHQ7() {
        return this.endReason;
    }

    public final C0831BsUTWEAMAI Wja3o2vx62() {
        return this.endState;
    }

    public final String toString() {
        return "AnimationResult(endReason=" + this.endReason + ", endState=" + this.endState + ')';
    }
}
