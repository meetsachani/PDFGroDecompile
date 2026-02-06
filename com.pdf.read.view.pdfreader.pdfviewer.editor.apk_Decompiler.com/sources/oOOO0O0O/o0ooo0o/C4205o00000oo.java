package oOOO0O0O.o0OOo0O;

import android.os.Bundle;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0.C4552Ooooooo;

/* renamed from: oOOO0O0O.o0OOo0O.o00000oo  reason: case insensitive filesystem */
public final class C4205o00000oo implements C4143OooO0O0 {
    private static final int FIELD_ADAPTIVE_SUPPORTED = 4;
    private static final int FIELD_TRACK_GROUP = 0;
    private static final int FIELD_TRACK_SELECTED = 3;
    private static final int FIELD_TRACK_SUPPORT = 1;
    private final boolean adaptiveSupported;
    private final C4552Ooooooo mediaTrackGroup;
    public final int o0000OO0;
    private final boolean[] trackSelected;
    private final int[] trackSupport;

    public C4205o00000oo(C4552Ooooooo ooooooo, boolean z, int[] iArr, boolean[] zArr) {
        int i = ooooooo.o0000OO0;
        this.o0000OO0 = i;
        boolean z2 = false;
        C3607eyd3OXAZgV.OooO00o(i == iArr.length && i == zArr.length);
        this.mediaTrackGroup = ooooooo;
        if (z && i > 1) {
            z2 = true;
        }
        this.adaptiveSupported = z2;
        this.trackSupport = (int[]) iArr.clone();
        this.trackSelected = (boolean[]) zArr.clone();
    }

    public final boolean BsUTWEAMAI() {
        for (boolean z : this.trackSelected) {
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final boolean DxDJysLV5r() {
        return this.adaptiveSupported;
    }

    public final C4552Ooooooo HISPj7KHQ7() {
        return this.mediaTrackGroup;
    }

    public final boolean R7N8DF4OVS(int i) {
        return this.trackSelected[i];
    }

    public final Oooo000 Wja3o2vx62(int i) {
        return this.mediaTrackGroup.Wja3o2vx62(i);
    }

    public final boolean cWbN6pumKk(int i) {
        return this.trackSupport[i] == 4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4205o00000oo.class != obj.getClass()) {
            return false;
        }
        C4205o00000oo o00000oo = (C4205o00000oo) obj;
        return this.adaptiveSupported == o00000oo.adaptiveSupported && this.mediaTrackGroup.equals(o00000oo.mediaTrackGroup) && Arrays.equals(this.trackSupport, o00000oo.trackSupport) && Arrays.equals(this.trackSelected, o00000oo.trackSelected);
    }

    public final int eyd3OXAZgV() {
        return this.mediaTrackGroup.o0000OOO;
    }

    public final int hashCode() {
        int hashCode = Arrays.hashCode(this.trackSupport);
        return Arrays.hashCode(this.trackSelected) + ((hashCode + (((this.mediaTrackGroup.hashCode() * 31) + (this.adaptiveSupported ? 1 : 0)) * 31)) * 31);
    }

    public final Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putBundle(Integer.toString(0, 36), this.mediaTrackGroup.toBundle());
        bundle.putIntArray(Integer.toString(1, 36), this.trackSupport);
        bundle.putBooleanArray(Integer.toString(3, 36), this.trackSelected);
        bundle.putBoolean(Integer.toString(4, 36), this.adaptiveSupported);
        return bundle;
    }
}
