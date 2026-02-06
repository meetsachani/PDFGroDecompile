package oOOO0O0O.o00O000;

import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class OooO0o {
    private static final String FIELD_MAX_VOLUME = Integer.toString(2, 36);
    private static final String FIELD_MIN_VOLUME = Integer.toString(1, 36);
    private static final String FIELD_PLAYBACK_TYPE = Integer.toString(0, 36);
    private static final String FIELD_ROUTING_CONTROLLER_ID = Integer.toString(3, 36);
    public final String DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    static {
        new C1867OooO0o0().BsUTWEAMAI();
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public OooO0o(C1867OooO0o0 oooO0o0) {
        this.HISPj7KHQ7 = oooO0o0.playbackType;
        this.Wja3o2vx62 = oooO0o0.minVolume;
        this.eyd3OXAZgV = oooO0o0.maxVolume;
        this.DxDJysLV5r = oooO0o0.routingControllerId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OooO0o)) {
            return false;
        }
        OooO0o oooO0o = (OooO0o) obj;
        return this.HISPj7KHQ7 == oooO0o.HISPj7KHQ7 && this.Wja3o2vx62 == oooO0o.Wja3o2vx62 && this.eyd3OXAZgV == oooO0o.eyd3OXAZgV && C1919OooOo0o.HISPj7KHQ7(this.DxDJysLV5r, oooO0o.DxDJysLV5r);
    }

    public final int hashCode() {
        int i = (((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.HISPj7KHQ7) * 31) + this.Wja3o2vx62) * 31) + this.eyd3OXAZgV) * 31;
        String str = this.DxDJysLV5r;
        return i + (str == null ? 0 : str.hashCode());
    }
}
