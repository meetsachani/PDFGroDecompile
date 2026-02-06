package oOOO0O0O.o0OOo0Oo;

/* renamed from: oOOO0O0O.o0OOo0Oo.Oooo0OO  reason: case insensitive filesystem */
public final class C4256Oooo0OO {
    public int BsUTWEAMAI;
    public int DxDJysLV5r;
    public int HISPj7KHQ7;
    public int R7N8DF4OVS;
    public String Wja3o2vx62;
    public int cWbN6pumKk;
    public int eyd3OXAZgV;

    public final boolean HISPj7KHQ7(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (!((i & -2097152) == -2097152) || (i2 = (i >>> 19) & 3) == 1 || (i3 = (i >>> 17) & 3) == 0 || (i4 = (i >>> 12) & 15) == 0 || i4 == 15 || (i5 = (i >>> 10) & 3) == 3) {
            return false;
        }
        this.HISPj7KHQ7 = i2;
        this.Wja3o2vx62 = C4258Oooo0o0.MIME_TYPE_BY_LAYER[3 - i3];
        int i6 = C4258Oooo0o0.SAMPLING_RATE_V1[i5];
        this.DxDJysLV5r = i6;
        int i7 = 2;
        if (i2 == 2) {
            this.DxDJysLV5r = i6 / 2;
        } else if (i2 == 0) {
            this.DxDJysLV5r = i6 / 4;
        }
        int i8 = (i >>> 9) & 1;
        int i9 = 1152;
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    i9 = 384;
                } else {
                    throw new IllegalArgumentException();
                }
            }
        } else if (i2 != 3) {
            i9 = 576;
        }
        this.cWbN6pumKk = i9;
        if (i3 == 3) {
            int i10 = i2 == 3 ? C4258Oooo0o0.BITRATE_V1_L1[i4 - 1] : C4258Oooo0o0.BITRATE_V2_L1[i4 - 1];
            this.R7N8DF4OVS = i10;
            this.eyd3OXAZgV = (((i10 * 12) / this.DxDJysLV5r) + i8) * 4;
        } else {
            int i11 = 144;
            if (i2 == 3) {
                int i12 = i3 == 2 ? C4258Oooo0o0.BITRATE_V1_L2[i4 - 1] : C4258Oooo0o0.BITRATE_V1_L3[i4 - 1];
                this.R7N8DF4OVS = i12;
                this.eyd3OXAZgV = ((i12 * 144) / this.DxDJysLV5r) + i8;
            } else {
                int i13 = C4258Oooo0o0.BITRATE_V2[i4 - 1];
                this.R7N8DF4OVS = i13;
                if (i3 == 1) {
                    i11 = 72;
                }
                this.eyd3OXAZgV = ((i11 * i13) / this.DxDJysLV5r) + i8;
            }
        }
        if (((i >> 6) & 3) == 3) {
            i7 = 1;
        }
        this.BsUTWEAMAI = i7;
        return true;
    }
}
