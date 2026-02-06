package oOOO0O0O.o0Oo0Oo0;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public abstract class SJowARcXwM implements C4656OooO0Oo {
    @Nullable
    private C4658OooO0oO dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<C4676Oooo00o> listeners = new ArrayList<>(1);

    public SJowARcXwM(boolean z) {
        this.isNetwork = z;
    }

    public final void BsUTWEAMAI() {
        C4658OooO0oO oooO0oO = this.dataSpec;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            ((OooOO0O) this.listeners.get(i2)).cWbN6pumKk(oooO0oO, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void DxDJysLV5r(int i) {
        C4658OooO0oO oooO0oO = this.dataSpec;
        int i2 = C4650Oooo0o0.HISPj7KHQ7;
        for (int i3 = 0; i3 < this.listenerCount; i3++) {
            ((OooOO0O) this.listeners.get(i3)).R7N8DF4OVS(oooO0oO, this.isNetwork, i);
        }
    }

    public final void R7N8DF4OVS() {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void Wja3o2vx62(C4676Oooo00o oooo00o) {
        oooo00o.getClass();
        if (!this.listeners.contains(oooo00o)) {
            this.listeners.add(oooo00o);
            this.listenerCount++;
        }
    }

    public final void cWbN6pumKk(C4658OooO0oO oooO0oO) {
        this.dataSpec = oooO0oO;
        for (int i = 0; i < this.listenerCount; i++) {
            ((OooOO0O) this.listeners.get(i)).SJowARcXwM(oooO0oO, this.isNetwork);
        }
    }
}
