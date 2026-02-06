package oOOO0O0O.o0OOo0OO;

import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Oooo000;
import oOOO0O0O.o0OOo0O.C4159OooOo0o;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.C4209o0ooOO0;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public final class cWbN6pumKk {
    @Nullable
    private OooOo00 currentPlayerMediaPeriod;
    /* access modifiers changed from: private */
    public ImmutableList<OooOo00> mediaPeriodQueue = ImmutableList.of();
    private ImmutableMap<OooOo00, C4204o00000oO> mediaPeriodTimelines = ImmutableMap.of();
    private final C4203o00000o0 period;
    private OooOo00 playingMediaPeriod;
    private OooOo00 readingMediaPeriod;

    public cWbN6pumKk(C4203o00000o0 o00000o0) {
        this.period = o00000o0;
    }

    public static boolean OyIbF7L6XB(OooOo00 oooOo00, Object obj, boolean z, int i, int i2, int i3) {
        if (!oooOo00.HISPj7KHQ7.equals(obj)) {
            return false;
        }
        int i4 = oooOo00.Wja3o2vx62;
        return (z && i4 == i && oooOo00.eyd3OXAZgV == i2) || (!z && i4 == -1 && oooOo00.BsUTWEAMAI == i3);
    }

    public static OooOo00 eyd3OXAZgV(C4209o0ooOO0 o0oooo0, ImmutableList immutableList, OooOo00 oooOo00, C4203o00000o0 o00000o0) {
        C4159OooOo0o oooOo0o = (C4159OooOo0o) o0oooo0;
        C4204o00000oO Oooooo = oooOo0o.Oooooo();
        int OooooOO = oooOo0o.OooooOO();
        Object OooO0Oo = Oooooo.OooO0oo() ? null : Oooooo.OooO0Oo(OooooOO);
        int DxDJysLV5r = (oooOo0o.oo0o0Oo() || Oooooo.OooO0oo()) ? -1 : Oooooo.R7N8DF4OVS(OooooOO, o00000o0).DxDJysLV5r(C4650Oooo0o0.OooOo00(oooOo0o.OooooOo()) - o00000o0.OooO0OO());
        for (int i = 0; i < immutableList.size(); i++) {
            OooOo00 oooOo002 = (OooOo00) immutableList.get(i);
            if (OyIbF7L6XB(oooOo002, OooO0Oo, oooOo0o.oo0o0Oo(), oooOo0o.OoooOoo(), oooOo0o.Ooooo00(), DxDJysLV5r)) {
                return oooOo002;
            }
        }
        if (immutableList.isEmpty() && oooOo00 != null) {
            if (OyIbF7L6XB(oooOo00, OooO0Oo, oooOo0o.oo0o0Oo(), oooOo0o.OoooOoo(), oooOo0o.Ooooo00(), DxDJysLV5r)) {
                return oooOo00;
            }
        }
        return null;
    }

    public final OooOo00 BsUTWEAMAI() {
        if (this.mediaPeriodQueue.isEmpty()) {
            return null;
        }
        return (OooOo00) C9591OooOO0o.OooOOOo(this.mediaPeriodQueue);
    }

    public final OooOo00 DxDJysLV5r() {
        return this.currentPlayerMediaPeriod;
    }

    public final void OooO00o(C4209o0ooOO0 o0oooo0) {
        this.currentPlayerMediaPeriod = eyd3OXAZgV(o0oooo0, this.mediaPeriodQueue, this.playingMediaPeriod, this.period);
    }

    public final void OooO0O0(ImmutableList immutableList, OooOo00 oooOo00, C4209o0ooOO0 o0oooo0) {
        this.mediaPeriodQueue = ImmutableList.copyOf(immutableList);
        if (!immutableList.isEmpty()) {
            this.playingMediaPeriod = (OooOo00) immutableList.get(0);
            oooOo00.getClass();
            this.readingMediaPeriod = oooOo00;
        }
        if (this.currentPlayerMediaPeriod == null) {
            this.currentPlayerMediaPeriod = eyd3OXAZgV(o0oooo0, this.mediaPeriodQueue, this.playingMediaPeriod, this.period);
        }
        OooO0Oo(((C4159OooOo0o) o0oooo0).Oooooo());
    }

    public final void OooO0OO(C4209o0ooOO0 o0oooo0) {
        this.currentPlayerMediaPeriod = eyd3OXAZgV(o0oooo0, this.mediaPeriodQueue, this.playingMediaPeriod, this.period);
        OooO0Oo(((C4159OooOo0o) o0oooo0).Oooooo());
    }

    public final void OooO0Oo(C4204o00000oO o00000oo) {
        Oooo000 builder = ImmutableMap.builder();
        if (this.mediaPeriodQueue.isEmpty()) {
            Wja3o2vx62(builder, this.playingMediaPeriod, o00000oo);
            if (!C4651Wja3o2vx62.OooOo00(this.readingMediaPeriod, this.playingMediaPeriod)) {
                Wja3o2vx62(builder, this.readingMediaPeriod, o00000oo);
            }
            if (!C4651Wja3o2vx62.OooOo00(this.currentPlayerMediaPeriod, this.playingMediaPeriod) && !C4651Wja3o2vx62.OooOo00(this.currentPlayerMediaPeriod, this.readingMediaPeriod)) {
                Wja3o2vx62(builder, this.currentPlayerMediaPeriod, o00000oo);
            }
        } else {
            for (int i = 0; i < this.mediaPeriodQueue.size(); i++) {
                Wja3o2vx62(builder, this.mediaPeriodQueue.get(i), o00000oo);
            }
            if (!this.mediaPeriodQueue.contains(this.currentPlayerMediaPeriod)) {
                Wja3o2vx62(builder, this.currentPlayerMediaPeriod, o00000oo);
            }
        }
        this.mediaPeriodTimelines = builder.eyd3OXAZgV();
    }

    public final C4204o00000oO R7N8DF4OVS(OooOo00 oooOo00) {
        return this.mediaPeriodTimelines.get(oooOo00);
    }

    public final OooOo00 SJowARcXwM() {
        return this.readingMediaPeriod;
    }

    public final void Wja3o2vx62(Oooo000 oooo000, OooOo00 oooOo00, C4204o00000oO o00000oo) {
        if (oooOo00 != null) {
            if (o00000oo.Wja3o2vx62(oooOo00.HISPj7KHQ7) != -1) {
                oooo000.R7N8DF4OVS(oooOo00, o00000oo);
                return;
            }
            C4204o00000oO o00000oo2 = this.mediaPeriodTimelines.get(oooOo00);
            if (o00000oo2 != null) {
                oooo000.R7N8DF4OVS(oooOo00, o00000oo2);
            }
        }
    }

    public final OooOo00 cWbN6pumKk() {
        return this.playingMediaPeriod;
    }
}
