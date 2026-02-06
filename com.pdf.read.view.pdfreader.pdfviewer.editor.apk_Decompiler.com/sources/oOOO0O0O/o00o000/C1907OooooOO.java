package oOOO0O0O.o00O000;

import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o00O00O.C1919OooOo0o;

/* renamed from: oOOO0O0O.o00O000.OooooOO  reason: case insensitive filesystem */
public final class C1907OooooOO {
    public static final C1907OooooOO BsUTWEAMAI = new C1907OooooOO(0, 1.0f, 0, 0);
    private static final int DEFAULT_HEIGHT = 0;
    private static final float DEFAULT_PIXEL_WIDTH_HEIGHT_RATIO = 1.0f;
    private static final int DEFAULT_UNAPPLIED_ROTATION_DEGREES = 0;
    private static final int DEFAULT_WIDTH = 0;
    private static final String FIELD_HEIGHT = Integer.toString(1, 36);
    private static final String FIELD_PIXEL_WIDTH_HEIGHT_RATIO = Integer.toString(3, 36);
    private static final String FIELD_UNAPPLIED_ROTATION_DEGREES = Integer.toString(2, 36);
    private static final String FIELD_WIDTH = Integer.toString(0, 36);
    public final float DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final int Wja3o2vx62;
    public final int eyd3OXAZgV;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public C1907OooooOO(int i, float f, int i2, int i3) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = i3;
        this.DxDJysLV5r = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1907OooooOO)) {
            return false;
        }
        C1907OooooOO oooooOO = (C1907OooooOO) obj;
        return this.HISPj7KHQ7 == oooooOO.HISPj7KHQ7 && this.Wja3o2vx62 == oooooOO.Wja3o2vx62 && this.eyd3OXAZgV == oooooOO.eyd3OXAZgV && this.DxDJysLV5r == oooooOO.DxDJysLV5r;
    }

    public final int hashCode() {
        return Float.floatToRawIntBits(this.DxDJysLV5r) + ((((((Sdk$SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.HISPj7KHQ7) * 31) + this.Wja3o2vx62) * 31) + this.eyd3OXAZgV) * 31);
    }
}
