package oOOO0O0O.o0oOoo00;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.HISPj7KHQ7;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0Oo.C4263OyIbF7L6XB;
import oOOO0O0O.o0Oo0Oo0.cWbN6pumKk;

/* renamed from: oOOO0O0O.o0oOoo00.OooOOo0  reason: case insensitive filesystem */
public abstract class C4855OooOOo0 {
    @Nullable
    private cWbN6pumKk bandwidthMeter;
    @Nullable
    private C4853OooOOOo listener;

    public void BsUTWEAMAI() {
        this.listener = null;
        this.bandwidthMeter = null;
    }

    public abstract void DxDJysLV5r(OooOO0O oooOO0O);

    public final cWbN6pumKk HISPj7KHQ7() {
        cWbN6pumKk cwbn6pumkk = this.bandwidthMeter;
        C3607eyd3OXAZgV.OooO0o0(cwbn6pumkk);
        return cwbn6pumkk;
    }

    public abstract void R7N8DF4OVS(C4263OyIbF7L6XB oyIbF7L6XB);

    public final void Wja3o2vx62(C4853OooOOOo oooOOOo, cWbN6pumKk cwbn6pumkk) {
        this.listener = oooOOOo;
        this.bandwidthMeter = cwbn6pumkk;
    }

    public final void eyd3OXAZgV() {
        C4853OooOOOo oooOOOo = this.listener;
        if (oooOOOo != null) {
            ((HISPj7KHQ7) oooOOOo).OooOo0O();
        }
    }
}
