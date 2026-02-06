package oOOO0O0O.o00oOO;

import coil.decode.ExifOrientationPolicy;
import coil.decode.HISPj7KHQ7;
import kotlinx.coroutines.sync.eyd3OXAZgV;
import oOOO0O0O.o00oOOOO.C3106OooO0o0;
import oOOO0O0O.o00oOo0O.OooO0OO;
import oOOO0O0O.oO0oo0OO.C8591BsUTWEAMAI;
import oOOO0O0O.oO0oo0OO.C8592DxDJysLV5r;

/* renamed from: oOOO0O0O.o00oOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3088eyd3OXAZgV implements C3087cWbN6pumKk {
    private final ExifOrientationPolicy exifOrientationPolicy;
    private final C8592DxDJysLV5r parallelismLock;

    public C3088eyd3OXAZgV(int i, ExifOrientationPolicy exifOrientationPolicy2) {
        this.exifOrientationPolicy = exifOrientationPolicy2;
        int i2 = C8591BsUTWEAMAI.HISPj7KHQ7;
        this.parallelismLock = new eyd3OXAZgV(i, 0);
    }

    public final HISPj7KHQ7 HISPj7KHQ7(C3106OooO0o0 oooO0o0, OooO0OO oooO0OO) {
        return new HISPj7KHQ7(oooO0o0.Wja3o2vx62(), oooO0OO, this.parallelismLock, this.exifOrientationPolicy);
    }

    public final boolean equals(Object obj) {
        return obj instanceof C3088eyd3OXAZgV;
    }

    public final int hashCode() {
        return C3088eyd3OXAZgV.class.hashCode();
    }
}
