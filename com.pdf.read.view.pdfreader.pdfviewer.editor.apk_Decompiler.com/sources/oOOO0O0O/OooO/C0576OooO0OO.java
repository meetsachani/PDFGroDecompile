package oOOO0O0O.Oooo;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o000Oooo.C1552OoooOoo;
import oOOO0O0O.o000Oooo.C1553Ooooo00;
import oOOO0O0O.o000Oooo.C1554Ooooo0o;

/* renamed from: oOOO0O0O.Oooo.OooO0OO  reason: case insensitive filesystem */
public final class C0576OooO0OO {
    public final ArrayList HISPj7KHQ7 = new ArrayList();
    public C1553Ooooo00 Wja3o2vx62;
    private long mDuration = -1;
    private Interpolator mInterpolator;
    private boolean mIsStarted;
    private final C1554Ooooo0o mProxyListener = new C0575OooO0O0(this);

    public final void BsUTWEAMAI(Interpolator interpolator) {
        if (!this.mIsStarted) {
            this.mInterpolator = interpolator;
        }
    }

    public final void DxDJysLV5r() {
        if (!this.mIsStarted) {
            this.mDuration = 250;
        }
    }

    public final void HISPj7KHQ7() {
        if (this.mIsStarted) {
            Iterator it2 = this.HISPj7KHQ7.iterator();
            while (it2.hasNext()) {
                ((C1552OoooOoo) it2.next()).Wja3o2vx62();
            }
            this.mIsStarted = false;
        }
    }

    public final void R7N8DF4OVS(C1553Ooooo00 ooooo00) {
        if (!this.mIsStarted) {
            this.Wja3o2vx62 = ooooo00;
        }
    }

    public final void Wja3o2vx62() {
        this.mIsStarted = false;
    }

    public final void cWbN6pumKk() {
        if (!this.mIsStarted) {
            Iterator it2 = this.HISPj7KHQ7.iterator();
            while (it2.hasNext()) {
                C1552OoooOoo ooooOoo = (C1552OoooOoo) it2.next();
                long j = this.mDuration;
                if (j >= 0) {
                    ooooOoo.cWbN6pumKk(j);
                }
                Interpolator interpolator = this.mInterpolator;
                if (interpolator != null) {
                    ooooOoo.SJowARcXwM(interpolator);
                }
                if (this.Wja3o2vx62 != null) {
                    ooooOoo.OyIbF7L6XB(this.mProxyListener);
                }
                ooooOoo.OooO0OO();
            }
            this.mIsStarted = true;
        }
    }

    public final void eyd3OXAZgV(C1552OoooOoo ooooOoo) {
        if (!this.mIsStarted) {
            this.HISPj7KHQ7.add(ooooOoo);
        }
    }
}
