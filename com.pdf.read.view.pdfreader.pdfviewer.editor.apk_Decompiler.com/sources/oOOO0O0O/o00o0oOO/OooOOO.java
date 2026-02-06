package oOOO0O0O.o00O0OOo;

import java.util.Arrays;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OO0.C2126o00ooo;

public final class OooOOO {
    private final int rendererCount;
    private final int[][][] rendererFormatSupports;
    private final int[] rendererMixedMimeTypeAdaptiveSupports;
    private final String[] rendererNames;
    private final C2126o00ooo[] rendererTrackGroups;
    private final int[] rendererTrackTypes;
    private final C2126o00ooo unmappedTrackGroups;

    public OooOOO(String[] strArr, int[] iArr, C2126o00ooo[] o00oooArr, int[] iArr2, int[][][] iArr3, C2126o00ooo o00ooo) {
        this.rendererNames = strArr;
        this.rendererTrackTypes = iArr;
        this.rendererTrackGroups = o00oooArr;
        this.rendererFormatSupports = iArr3;
        this.rendererMixedMimeTypeAdaptiveSupports = iArr2;
        this.unmappedTrackGroups = o00ooo;
        this.rendererCount = iArr.length;
    }

    public final int BsUTWEAMAI(int i, int i2, int i3) {
        return this.rendererFormatSupports[i][i2][i3] & 7;
    }

    public final C2126o00ooo DxDJysLV5r(int i) {
        return this.rendererTrackGroups[i];
    }

    public final int HISPj7KHQ7(int i, int i2) {
        int i3 = this.rendererTrackGroups[i].HISPj7KHQ7(i2).HISPj7KHQ7;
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
            String str2 = this.rendererTrackGroups[i].HISPj7KHQ7(i2).HISPj7KHQ7(copyOf[i4]).OooO0o0;
            int i9 = i8 + 1;
            if (i8 == 0) {
                str = str2;
            } else {
                z |= !C1919OooOo0o.HISPj7KHQ7(str, str2);
            }
            i7 = Math.min(i7, this.rendererFormatSupports[i][i2][i4] & 24);
            i4++;
            i8 = i9;
        }
        return z ? Math.min(i7, this.rendererMixedMimeTypeAdaptiveSupports[i]) : i7;
    }

    public final C2126o00ooo R7N8DF4OVS() {
        return this.unmappedTrackGroups;
    }

    public final int Wja3o2vx62() {
        return this.rendererCount;
    }

    public final int eyd3OXAZgV(int i) {
        return this.rendererTrackTypes[i];
    }
}
