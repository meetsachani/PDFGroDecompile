package oOOO0O0O.o0oOoo00;

import java.util.Arrays;
import oOOO0O0O.o0Oo0.o0OoOo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class OooOO0O {
    private final int rendererCount;
    private final int[][][] rendererFormatSupports;
    private final int[] rendererMixedMimeTypeAdaptiveSupports;
    private final String[] rendererNames;
    private final o0OoOo0[] rendererTrackGroups;
    private final int[] rendererTrackTypes;
    private final o0OoOo0 unmappedTrackGroups;

    public OooOO0O(String[] strArr, int[] iArr, o0OoOo0[] o0oooo0Arr, int[] iArr2, int[][][] iArr3, o0OoOo0 o0oooo0) {
        this.rendererNames = strArr;
        this.rendererTrackTypes = iArr;
        this.rendererTrackGroups = o0oooo0Arr;
        this.rendererFormatSupports = iArr3;
        this.rendererMixedMimeTypeAdaptiveSupports = iArr2;
        this.unmappedTrackGroups = o0oooo0;
        this.rendererCount = iArr.length;
    }

    public final int BsUTWEAMAI(int i, int i2, int i3) {
        return this.rendererFormatSupports[i][i2][i3] & 7;
    }

    public final o0OoOo0 DxDJysLV5r(int i) {
        return this.rendererTrackGroups[i];
    }

    public final int HISPj7KHQ7(int i, int i2) {
        int i3 = this.rendererTrackGroups[i].HISPj7KHQ7(i2).o0000OO0;
        int[] iArr = new int[i3];
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            if (BsUTWEAMAI(i, i2, i6) == 4) {
                iArr[i5] = i6;
                i5++;
            }
        }
        int[] copyOf = Arrays.copyOf(iArr, i5);
        int i7 = 16;
        int i8 = 0;
        String str = null;
        boolean z = false;
        while (i4 < copyOf.length) {
            String str2 = this.rendererTrackGroups[i].HISPj7KHQ7(i2).Wja3o2vx62(copyOf[i4]).o0000oO0;
            int i9 = i8 + 1;
            if (i8 == 0) {
                str = str2;
            } else {
                z |= !C4650Oooo0o0.HISPj7KHQ7(str, str2);
            }
            i7 = Math.min(i7, this.rendererFormatSupports[i][i2][i4] & 24);
            i4++;
            i8 = i9;
        }
        return z ? Math.min(i7, this.rendererMixedMimeTypeAdaptiveSupports[i]) : i7;
    }

    public final o0OoOo0 R7N8DF4OVS() {
        return this.unmappedTrackGroups;
    }

    public final int Wja3o2vx62() {
        return this.rendererCount;
    }

    public final int eyd3OXAZgV(int i) {
        return this.rendererTrackTypes[i];
    }
}
