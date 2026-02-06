package oOOO0O0O.o00O00oO;

/* renamed from: oOOO0O0O.o00O00oO.OooO0Oo  reason: case insensitive filesystem */
public final class C2017OooO0Oo {
    public static final C2017OooO0Oo DxDJysLV5r = new Object().DxDJysLV5r();
    public final boolean HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    public final boolean eyd3OXAZgV;

    public C2017OooO0Oo(C2016OooO0OO oooO0OO) {
        this.HISPj7KHQ7 = oooO0OO.isFormatSupported;
        this.Wja3o2vx62 = oooO0OO.isGaplessSupported;
        this.eyd3OXAZgV = oooO0OO.isSpeedChangeSupported;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C2017OooO0Oo.class != obj.getClass()) {
            return false;
        }
        C2017OooO0Oo oooO0Oo = (C2017OooO0Oo) obj;
        return this.HISPj7KHQ7 == oooO0Oo.HISPj7KHQ7 && this.Wja3o2vx62 == oooO0Oo.Wja3o2vx62 && this.eyd3OXAZgV == oooO0Oo.eyd3OXAZgV;
    }

    public final int hashCode() {
        return ((this.HISPj7KHQ7 ? 1 : 0) << true) + ((this.Wja3o2vx62 ? 1 : 0) << true) + (this.eyd3OXAZgV ? 1 : 0);
    }
}
