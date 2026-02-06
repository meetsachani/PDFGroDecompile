package oOOO0O0O.o00O00o;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Oooo000;
import oOOO0O0O.o00O000.C1890Oooo0o;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o0.C1974OooOoOO;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

/* renamed from: oOOO0O0O.o00O00o.OooO0OO  reason: case insensitive filesystem */
public final class C1941OooO0OO {
    private C2091OooOoO0 currentPlayerMediaPeriod;
    /* access modifiers changed from: private */
    public ImmutableList<C2091OooOoO0> mediaPeriodQueue = ImmutableList.of();
    private ImmutableMap<C2091OooOoO0, C1898OoooOO0> mediaPeriodTimelines = ImmutableMap.of();
    private final C1897OoooO0O period;
    private C2091OooOoO0 playingMediaPeriod;
    private C2091OooOoO0 readingMediaPeriod;

    public C1941OooO0OO(C1897OoooO0O ooooO0O) {
        this.period = ooooO0O;
    }

    public static boolean OyIbF7L6XB(C2091OooOoO0 oooOoO0, Object obj, boolean z, int i, int i2, int i3) {
        if (!oooOoO0.HISPj7KHQ7.equals(obj)) {
            return false;
        }
        int i4 = oooOoO0.Wja3o2vx62;
        return (z && i4 == i && oooOoO0.eyd3OXAZgV == i2) || (!z && i4 == -1 && oooOoO0.BsUTWEAMAI == i3);
    }

    public static C2091OooOoO0 eyd3OXAZgV(C1890Oooo0o oooo0o, ImmutableList immutableList, C2091OooOoO0 oooOoO0, C1897OoooO0O ooooO0O) {
        C1974OooOoOO oooOoOO = (C1974OooOoOO) oooo0o;
        C1898OoooOO0 OoooOOo = oooOoOO.OoooOOo();
        int OoooOO0 = oooOoOO.OoooOO0();
        Object OooO0Oo = OoooOOo.OooO0oo() ? null : OoooOOo.OooO0Oo(OoooOO0);
        int DxDJysLV5r = (oooOoOO.OoooooO() || OoooOOo.OooO0oo()) ? -1 : OoooOOo.R7N8DF4OVS(OoooOO0, ooooO0O).DxDJysLV5r(C1919OooOo0o.OooOo0O(oooOoOO.o000oOoO()) - ooooO0O.OooO0OO());
        for (int i = 0; i < immutableList.size(); i++) {
            C2091OooOoO0 oooOoO02 = (C2091OooOoO0) immutableList.get(i);
            if (OyIbF7L6XB(oooOoO02, OooO0Oo, oooOoOO.OoooooO(), oooOoOO.OoooO0(), oooOoOO.OoooO0O(), DxDJysLV5r)) {
                return oooOoO02;
            }
        }
        if (immutableList.isEmpty() && oooOoO0 != null) {
            if (OyIbF7L6XB(oooOoO0, OooO0Oo, oooOoOO.OoooooO(), oooOoOO.OoooO0(), oooOoOO.OoooO0O(), DxDJysLV5r)) {
                return oooOoO0;
            }
        }
        return null;
    }

    public final C2091OooOoO0 BsUTWEAMAI() {
        if (this.mediaPeriodQueue.isEmpty()) {
            return null;
        }
        return (C2091OooOoO0) C9591OooOO0o.OooOOOo(this.mediaPeriodQueue);
    }

    public final C2091OooOoO0 DxDJysLV5r() {
        return this.currentPlayerMediaPeriod;
    }

    public final void OooO00o(C1890Oooo0o oooo0o) {
        this.currentPlayerMediaPeriod = eyd3OXAZgV(oooo0o, this.mediaPeriodQueue, this.playingMediaPeriod, this.period);
    }

    public final void OooO0O0(ImmutableList immutableList, C2091OooOoO0 oooOoO0, C1890Oooo0o oooo0o) {
        this.mediaPeriodQueue = ImmutableList.copyOf(immutableList);
        if (!immutableList.isEmpty()) {
            this.playingMediaPeriod = (C2091OooOoO0) immutableList.get(0);
            oooOoO0.getClass();
            this.readingMediaPeriod = oooOoO0;
        }
        if (this.currentPlayerMediaPeriod == null) {
            this.currentPlayerMediaPeriod = eyd3OXAZgV(oooo0o, this.mediaPeriodQueue, this.playingMediaPeriod, this.period);
        }
        OooO0Oo(((C1974OooOoOO) oooo0o).OoooOOo());
    }

    public final void OooO0OO(C1890Oooo0o oooo0o) {
        this.currentPlayerMediaPeriod = eyd3OXAZgV(oooo0o, this.mediaPeriodQueue, this.playingMediaPeriod, this.period);
        OooO0Oo(((C1974OooOoOO) oooo0o).OoooOOo());
    }

    public final void OooO0Oo(C1898OoooOO0 ooooOO0) {
        Oooo000 builder = ImmutableMap.builder();
        if (this.mediaPeriodQueue.isEmpty()) {
            Wja3o2vx62(builder, this.playingMediaPeriod, ooooOO0);
            if (!C4651Wja3o2vx62.OooOo00(this.readingMediaPeriod, this.playingMediaPeriod)) {
                Wja3o2vx62(builder, this.readingMediaPeriod, ooooOO0);
            }
            if (!C4651Wja3o2vx62.OooOo00(this.currentPlayerMediaPeriod, this.playingMediaPeriod) && !C4651Wja3o2vx62.OooOo00(this.currentPlayerMediaPeriod, this.readingMediaPeriod)) {
                Wja3o2vx62(builder, this.currentPlayerMediaPeriod, ooooOO0);
            }
        } else {
            for (int i = 0; i < this.mediaPeriodQueue.size(); i++) {
                Wja3o2vx62(builder, this.mediaPeriodQueue.get(i), ooooOO0);
            }
            if (!this.mediaPeriodQueue.contains(this.currentPlayerMediaPeriod)) {
                Wja3o2vx62(builder, this.currentPlayerMediaPeriod, ooooOO0);
            }
        }
        this.mediaPeriodTimelines = builder.eyd3OXAZgV();
    }

    public final C1898OoooOO0 R7N8DF4OVS(C2091OooOoO0 oooOoO0) {
        return this.mediaPeriodTimelines.get(oooOoO0);
    }

    public final C2091OooOoO0 SJowARcXwM() {
        return this.readingMediaPeriod;
    }

    public final void Wja3o2vx62(Oooo000 oooo000, C2091OooOoO0 oooOoO0, C1898OoooOO0 ooooOO0) {
        if (oooOoO0 != null) {
            if (ooooOO0.Wja3o2vx62(oooOoO0.HISPj7KHQ7) != -1) {
                oooo000.R7N8DF4OVS(oooOoO0, ooooOO0);
                return;
            }
            C1898OoooOO0 ooooOO02 = this.mediaPeriodTimelines.get(oooOoO0);
            if (ooooOO02 != null) {
                oooo000.R7N8DF4OVS(oooOoO0, ooooOO02);
            }
        }
    }

    public final C2091OooOoO0 cWbN6pumKk() {
        return this.playingMediaPeriod;
    }
}
