package oOOO0O0O.o0oo0O0o;

import androidx.recyclerview.widget.RecyclerView;
import java.lang.ref.WeakReference;
import oOOO0O0O.o000Oooo.C1550OoooOo0;

public final class OooO implements Runnable {
    private final WeakReference<OooOO0O> mHolderRef;
    private boolean mStarted;

    public OooO(OooOO0O oooOO0O) {
        this.mHolderRef = new WeakReference<>(oooOO0O);
    }

    public final void HISPj7KHQ7() {
        this.mHolderRef.clear();
        this.mStarted = false;
    }

    public final void Wja3o2vx62() {
        OooOO0O oooOO0O;
        RecyclerView OooO0OO;
        if (!this.mStarted && (oooOO0O = this.mHolderRef.get()) != null && (OooO0OO = oooOO0O.OooO0OO()) != null) {
            int i = C1550OoooOo0.HISPj7KHQ7;
            OooO0OO.postOnAnimation(this);
            this.mStarted = true;
        }
    }

    public final void eyd3OXAZgV() {
        if (this.mStarted) {
            this.mStarted = false;
        }
    }

    public final void run() {
        OooOO0O oooOO0O = this.mHolderRef.get();
        if (oooOO0O != null && this.mStarted) {
            oooOO0O.OooO();
            RecyclerView OooO0OO = oooOO0O.OooO0OO();
            if (OooO0OO == null || !this.mStarted) {
                this.mStarted = false;
                return;
            }
            int i = C1550OoooOo0.HISPj7KHQ7;
            OooO0OO.postOnAnimation(this);
        }
    }
}
