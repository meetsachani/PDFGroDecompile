package oOOO0O0O.o0OoO0;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.annotation.Nullable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class R7N8DF4OVS {
    private long delay;
    private long duration;
    @Nullable
    private TimeInterpolator interpolator = null;
    private int repeatCount = 0;
    private int repeatMode = 1;

    public R7N8DF4OVS(long j) {
        this.delay = j;
        this.duration = 150;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0OoO0.R7N8DF4OVS, java.lang.Object] */
    public static R7N8DF4OVS Wja3o2vx62(ObjectAnimator objectAnimator) {
        long startDelay = objectAnimator.getStartDelay();
        long duration2 = objectAnimator.getDuration();
        TimeInterpolator interpolator2 = objectAnimator.getInterpolator();
        if ((interpolator2 instanceof AccelerateDecelerateInterpolator) || interpolator2 == null) {
            interpolator2 = C5010HISPj7KHQ7.Wja3o2vx62;
        } else if (interpolator2 instanceof AccelerateInterpolator) {
            interpolator2 = C5010HISPj7KHQ7.eyd3OXAZgV;
        } else if (interpolator2 instanceof DecelerateInterpolator) {
            interpolator2 = C5010HISPj7KHQ7.DxDJysLV5r;
        }
        ? obj = new Object();
        obj.repeatCount = 0;
        obj.repeatMode = 1;
        obj.delay = startDelay;
        obj.duration = duration2;
        obj.interpolator = interpolator2;
        obj.repeatCount = objectAnimator.getRepeatCount();
        obj.repeatMode = objectAnimator.getRepeatMode();
        return obj;
    }

    public final TimeInterpolator BsUTWEAMAI() {
        TimeInterpolator timeInterpolator = this.interpolator;
        return timeInterpolator != null ? timeInterpolator : C5010HISPj7KHQ7.Wja3o2vx62;
    }

    public final long DxDJysLV5r() {
        return this.duration;
    }

    public final void HISPj7KHQ7(ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay(this.delay);
        objectAnimator.setDuration(this.duration);
        objectAnimator.setInterpolator(BsUTWEAMAI());
        objectAnimator.setRepeatCount(this.repeatCount);
        objectAnimator.setRepeatMode(this.repeatMode);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof R7N8DF4OVS)) {
            return false;
        }
        R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) obj;
        if (this.delay == r7n8df4ovs.delay && this.duration == r7n8df4ovs.duration && this.repeatCount == r7n8df4ovs.repeatCount && this.repeatMode == r7n8df4ovs.repeatMode) {
            return BsUTWEAMAI().getClass().equals(r7n8df4ovs.BsUTWEAMAI().getClass());
        }
        return false;
    }

    public final long eyd3OXAZgV() {
        return this.delay;
    }

    public final int hashCode() {
        long j = this.delay;
        long j2 = this.duration;
        return ((((BsUTWEAMAI().getClass().hashCode() + (((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31)) * 31) + this.repeatCount) * 31) + this.repeatMode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("\n");
        sb.append(R7N8DF4OVS.class.getName());
        sb.append('{');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" delay: ");
        sb.append(this.delay);
        sb.append(" duration: ");
        sb.append(this.duration);
        sb.append(" interpolator: ");
        sb.append(BsUTWEAMAI().getClass());
        sb.append(" repeatCount: ");
        sb.append(this.repeatCount);
        sb.append(" repeatMode: ");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.repeatMode, "}\n");
    }
}
