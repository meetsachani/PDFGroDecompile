package oOOO0O0O.o0oOoo00;

import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Oo0.C4552Ooooooo;
import oOOO0O0O.o0oOo0o0.C4839R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0oOoo00.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C4845DxDJysLV5r implements OooO {
    public final C4552Ooooooo HISPj7KHQ7;
    public final int Wja3o2vx62;
    private final long[] excludeUntilTimes;
    public final int[] eyd3OXAZgV;
    private final Oooo000[] formats;
    private int hashCode;
    private final int type;

    public C4845DxDJysLV5r(int i, C4552Ooooooo ooooooo, int[] iArr) {
        int i2 = 0;
        C3607eyd3OXAZgV.OooO0Oo(iArr.length > 0);
        this.type = i;
        ooooooo.getClass();
        this.HISPj7KHQ7 = ooooooo;
        int length = iArr.length;
        this.Wja3o2vx62 = length;
        this.formats = new Oooo000[length];
        for (int i3 = 0; i3 < iArr.length; i3++) {
            this.formats[i3] = ooooooo.Wja3o2vx62(iArr[i3]);
        }
        Arrays.sort(this.formats, new C4839R7N8DF4OVS(2));
        this.eyd3OXAZgV = new int[this.Wja3o2vx62];
        while (true) {
            int i4 = this.Wja3o2vx62;
            if (i2 < i4) {
                this.eyd3OXAZgV[i2] = ooooooo.eyd3OXAZgV(this.formats[i2]);
                i2++;
            } else {
                this.excludeUntilTimes = new long[i4];
                return;
            }
        }
    }

    public void disable() {
    }

    public void enable() {
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C4845DxDJysLV5r dxDJysLV5r = (C4845DxDJysLV5r) obj;
        return this.HISPj7KHQ7 == dxDJysLV5r.HISPj7KHQ7 && Arrays.equals(this.eyd3OXAZgV, dxDJysLV5r.eyd3OXAZgV);
    }

    public final Oooo000 getFormat(int i) {
        return this.formats[i];
    }

    public final int getIndexInTrackGroup(int i) {
        return this.eyd3OXAZgV[i];
    }

    public final Oooo000 getSelectedFormat() {
        return this.formats[getSelectedIndex()];
    }

    public final C4552Ooooooo getTrackGroup() {
        return this.HISPj7KHQ7;
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            this.hashCode = Arrays.hashCode(this.eyd3OXAZgV) + (System.identityHashCode(this.HISPj7KHQ7) * 31);
        }
        return this.hashCode;
    }

    public final int indexOf(int i) {
        for (int i2 = 0; i2 < this.Wja3o2vx62; i2++) {
            if (this.eyd3OXAZgV[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    public final int length() {
        return this.eyd3OXAZgV.length;
    }

    public void onPlaybackSpeed(float f) {
    }
}
