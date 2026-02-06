package oOOO0O0O.o00O000;

import androidx.media3.common.Wja3o2vx62;
import java.util.Arrays;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O000.OoooOoo  reason: case insensitive filesystem */
public final class C1903OoooOoo {
    private static final String FIELD_ADAPTIVE_SUPPORTED = Integer.toString(4, 36);
    private static final String FIELD_TRACK_GROUP = Integer.toString(0, 36);
    private static final String FIELD_TRACK_SELECTED = Integer.toString(3, 36);
    private static final String FIELD_TRACK_SUPPORT = Integer.toString(1, 36);
    public final int HISPj7KHQ7;
    private final boolean adaptiveSupported;
    private final o000oOoO mediaTrackGroup;
    private final boolean[] trackSelected;
    private final int[] trackSupport;

    static {
        int i = C1919OooOo0o.HISPj7KHQ7;
    }

    public C1903OoooOoo(o000oOoO o000oooo, boolean z, int[] iArr, boolean[] zArr) {
        int i = o000oooo.HISPj7KHQ7;
        this.HISPj7KHQ7 = i;
        boolean z2 = false;
        C8253OooO0Oo.OooO0oo(i == iArr.length && i == zArr.length);
        this.mediaTrackGroup = o000oooo;
        if (z && i > 1) {
            z2 = true;
        }
        this.adaptiveSupported = z2;
        this.trackSupport = (int[]) iArr.clone();
        this.trackSelected = (boolean[]) zArr.clone();
    }

    public final boolean DxDJysLV5r(int i) {
        return this.trackSelected[i];
    }

    public final Wja3o2vx62 HISPj7KHQ7(int i) {
        return this.mediaTrackGroup.HISPj7KHQ7(i);
    }

    public final int Wja3o2vx62() {
        return this.mediaTrackGroup.eyd3OXAZgV;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1903OoooOoo.class != obj.getClass()) {
            return false;
        }
        C1903OoooOoo ooooOoo = (C1903OoooOoo) obj;
        return this.adaptiveSupported == ooooOoo.adaptiveSupported && this.mediaTrackGroup.equals(ooooOoo.mediaTrackGroup) && Arrays.equals(this.trackSupport, ooooOoo.trackSupport) && Arrays.equals(this.trackSelected, ooooOoo.trackSelected);
    }

    public final boolean eyd3OXAZgV() {
        for (boolean z : this.trackSelected) {
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.trackSupport);
        return Arrays.hashCode(this.trackSelected) + ((hashCode + (((this.mediaTrackGroup.hashCode() * 31) + (this.adaptiveSupported ? 1 : 0)) * 31)) * 31);
    }
}
