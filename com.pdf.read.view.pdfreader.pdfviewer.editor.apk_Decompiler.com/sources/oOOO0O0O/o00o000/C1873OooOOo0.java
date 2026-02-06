package oOOO0O0O.o00O000;

import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O000.OooOOo0  reason: case insensitive filesystem */
public class C1873OooOOo0 {
    private static final String FIELD_END_POSITION_MS = Integer.toString(1, 36);
    private static final String FIELD_RELATIVE_TO_DEFAULT_POSITION = Integer.toString(3, 36);
    private static final String FIELD_RELATIVE_TO_LIVE_WINDOW = Integer.toString(2, 36);
    private static final String FIELD_STARTS_AT_KEY_FRAME = Integer.toString(4, 36);
    private static final String FIELD_START_POSITION_MS = Integer.toString(0, 36);
    public final boolean BsUTWEAMAI;
    public final boolean DxDJysLV5r;
    public final long HISPj7KHQ7;
    public final long Wja3o2vx62;
    public final boolean eyd3OXAZgV;

    static {
        new C1873OooOOo0(new C1871OooOOOo());
        int i = C1919OooOo0o.HISPj7KHQ7;
        C1919OooOo0o.OooOOo(5);
        C1919OooOo0o.OooOOo(6);
    }

    public C1873OooOOo0(C1871OooOOOo oooOOOo) {
        long unused = oooOOOo.startPositionUs;
        int i = C1919OooOo0o.HISPj7KHQ7;
        long unused2 = oooOOOo.endPositionUs;
        this.HISPj7KHQ7 = oooOOOo.startPositionUs;
        this.Wja3o2vx62 = oooOOOo.endPositionUs;
        this.eyd3OXAZgV = oooOOOo.relativeToLiveWindow;
        this.DxDJysLV5r = oooOOOo.relativeToDefaultPosition;
        this.BsUTWEAMAI = oooOOOo.startsAtKeyFrame;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1873OooOOo0)) {
            return false;
        }
        C1873OooOOo0 oooOOo0 = (C1873OooOOo0) obj;
        return this.HISPj7KHQ7 == oooOOo0.HISPj7KHQ7 && this.Wja3o2vx62 == oooOOo0.Wja3o2vx62 && this.eyd3OXAZgV == oooOOo0.eyd3OXAZgV && this.DxDJysLV5r == oooOOo0.DxDJysLV5r && this.BsUTWEAMAI == oooOOo0.BsUTWEAMAI;
    }

    public final int hashCode() {
        long j = this.HISPj7KHQ7;
        long j2 = this.Wja3o2vx62;
        return (((((((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.eyd3OXAZgV ? 1 : 0)) * 31) + (this.DxDJysLV5r ? 1 : 0)) * 31) + (this.BsUTWEAMAI ? 1 : 0);
    }
}
