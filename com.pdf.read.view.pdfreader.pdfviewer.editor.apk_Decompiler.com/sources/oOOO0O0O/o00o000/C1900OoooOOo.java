package oOOO0O0O.o00O000;

import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O000.OoooOOo  reason: case insensitive filesystem */
public final class C1900OoooOOo {
    public static final C1900OoooOOo DxDJysLV5r = new C1900OoooOOo(new C1899OoooOOO());
    private static final String FIELD_AUDIO_OFFLOAD_MODE_PREFERENCE = Integer.toString(1, 36);
    private static final String FIELD_IS_GAPLESS_SUPPORT_REQUIRED = Integer.toString(2, 36);
    private static final String FIELD_IS_SPEED_CHANGE_SUPPORT_REQUIRED = Integer.toString(3, 36);
    public final int HISPj7KHQ7;
    public final boolean Wja3o2vx62;
    public final boolean eyd3OXAZgV;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public C1900OoooOOo(C1899OoooOOO ooooOOO) {
        this.HISPj7KHQ7 = ooooOOO.audioOffloadMode;
        this.Wja3o2vx62 = ooooOOO.isGaplessSupportRequired;
        this.eyd3OXAZgV = ooooOOO.isSpeedChangeSupportRequired;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1900OoooOOo.class != obj.getClass()) {
            return false;
        }
        C1900OoooOOo ooooOOo = (C1900OoooOOo) obj;
        return this.HISPj7KHQ7 == ooooOOo.HISPj7KHQ7 && this.Wja3o2vx62 == ooooOOo.Wja3o2vx62 && this.eyd3OXAZgV == ooooOOo.eyd3OXAZgV;
    }

    public final int hashCode() {
        return ((((this.HISPj7KHQ7 + 31) * 31) + (this.Wja3o2vx62 ? 1 : 0)) * 31) + (this.eyd3OXAZgV ? 1 : 0);
    }
}
