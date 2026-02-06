package oOOO0O0O.o00O00OO;

import java.util.ArrayList;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0Oo0.C2150OooO0O0;

public abstract class Wja3o2vx62 implements R7N8DF4OVS {
    private OyIbF7L6XB dataSpec;
    private final boolean isNetwork;
    private int listenerCount;
    private final ArrayList<OooOOO0> listeners = new ArrayList<>(1);

    public Wja3o2vx62(boolean z) {
        this.isNetwork = z;
    }

    public final void BsUTWEAMAI() {
        OyIbF7L6XB oyIbF7L6XB = this.dataSpec;
        int i = C1919OooOo0o.HISPj7KHQ7;
        for (int i2 = 0; i2 < this.listenerCount; i2++) {
            ((C2150OooO0O0) this.listeners.get(i2)).cWbN6pumKk(oyIbF7L6XB, this.isNetwork);
        }
        this.dataSpec = null;
    }

    public final void DxDJysLV5r(int i) {
        OyIbF7L6XB oyIbF7L6XB = this.dataSpec;
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        for (int i3 = 0; i3 < this.listenerCount; i3++) {
            ((C2150OooO0O0) this.listeners.get(i3)).R7N8DF4OVS(oyIbF7L6XB, this.isNetwork, i);
        }
    }

    public final void R7N8DF4OVS() {
        for (int i = 0; i < this.listenerCount; i++) {
            this.listeners.get(i).getClass();
        }
    }

    public final void Wja3o2vx62(OooOOO0 oooOOO0) {
        oooOOO0.getClass();
        if (!this.listeners.contains(oooOOO0)) {
            this.listeners.add(oooOOO0);
            this.listenerCount++;
        }
    }

    public final void cWbN6pumKk(OyIbF7L6XB oyIbF7L6XB) {
        this.dataSpec = oyIbF7L6XB;
        for (int i = 0; i < this.listenerCount; i++) {
            ((C2150OooO0O0) this.listeners.get(i)).SJowARcXwM(oyIbF7L6XB, this.isNetwork);
        }
    }
}
