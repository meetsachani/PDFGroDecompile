package oOOO0O0O.o00O000;

import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O000.OooOo0O  reason: case insensitive filesystem */
public final class C1876OooOo0O {
    private static final String FIELD_MAX_OFFSET_MS = Integer.toString(2, 36);
    private static final String FIELD_MAX_PLAYBACK_SPEED = Integer.toString(4, 36);
    private static final String FIELD_MIN_OFFSET_MS = Integer.toString(1, 36);
    private static final String FIELD_MIN_PLAYBACK_SPEED = Integer.toString(3, 36);
    private static final String FIELD_TARGET_OFFSET_MS = Integer.toString(0, 36);
    public final float BsUTWEAMAI;
    public final float DxDJysLV5r;
    public final long HISPj7KHQ7;
    public final long Wja3o2vx62;
    public final long eyd3OXAZgV;

    static {
        new C1876OooOo0O(new C1875OooOo0());
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public C1876OooOo0O(C1875OooOo0 oooOo0) {
        long HISPj7KHQ72 = oooOo0.targetOffsetMs;
        long Wja3o2vx622 = oooOo0.minOffsetMs;
        long eyd3OXAZgV2 = oooOo0.maxOffsetMs;
        float DxDJysLV5r2 = oooOo0.minPlaybackSpeed;
        float BsUTWEAMAI2 = oooOo0.maxPlaybackSpeed;
        this.HISPj7KHQ7 = HISPj7KHQ72;
        this.Wja3o2vx62 = Wja3o2vx622;
        this.eyd3OXAZgV = eyd3OXAZgV2;
        this.DxDJysLV5r = DxDJysLV5r2;
        this.BsUTWEAMAI = BsUTWEAMAI2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1876OooOo0O)) {
            return false;
        }
        C1876OooOo0O oooOo0O = (C1876OooOo0O) obj;
        return this.HISPj7KHQ7 == oooOo0O.HISPj7KHQ7 && this.Wja3o2vx62 == oooOo0O.Wja3o2vx62 && this.eyd3OXAZgV == oooOo0O.eyd3OXAZgV && this.DxDJysLV5r == oooOo0O.DxDJysLV5r && this.BsUTWEAMAI == oooOo0O.BsUTWEAMAI;
    }

    public final int hashCode() {
        long j = this.HISPj7KHQ7;
        long j2 = this.Wja3o2vx62;
        long j3 = this.eyd3OXAZgV;
        int i = ((((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        float f = this.DxDJysLV5r;
        int i2 = 0;
        int floatToIntBits = (i + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.BsUTWEAMAI;
        if (f2 != 0.0f) {
            i2 = Float.floatToIntBits(f2);
        }
        return floatToIntBits + i2;
    }
}
