package oOOO0O0O.Oooo000;

import android.window.BackEvent;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Wja3o2vx62 {
    private final float progress;
    private final int swipeEdge;
    private final float touchX;
    private final float touchY;

    public Wja3o2vx62(BackEvent backEvent) {
        C8255OooO0o0.OooOOO0(backEvent, "backEvent");
        float OooO0O0 = HISPj7KHQ7.OooO0O0(backEvent);
        float OooO0OO = HISPj7KHQ7.OooO0OO(backEvent);
        float SJowARcXwM = HISPj7KHQ7.SJowARcXwM(backEvent);
        int OooO00o = HISPj7KHQ7.OooO00o(backEvent);
        this.touchX = OooO0O0;
        this.touchY = OooO0OO;
        this.progress = SJowARcXwM;
        this.swipeEdge = OooO00o;
    }

    public final float HISPj7KHQ7() {
        return this.progress;
    }

    public final int Wja3o2vx62() {
        return this.swipeEdge;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.touchX);
        sb.append(", touchY=");
        sb.append(this.touchY);
        sb.append(", progress=");
        sb.append(this.progress);
        sb.append(", swipeEdge=");
        return C2371HISPj7KHQ7.OooO0Oo(sb, this.swipeEdge, '}');
    }
}
