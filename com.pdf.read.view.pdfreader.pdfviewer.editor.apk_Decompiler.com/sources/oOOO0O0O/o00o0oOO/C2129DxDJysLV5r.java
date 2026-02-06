package oOOO0O0O.o00O0OOo;

import androidx.media3.common.Wja3o2vx62;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.C6937OooO0Oo;
import java.util.Arrays;
import oOOO0O0O.o00O000.o000oOoO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0OOo.DxDJysLV5r  reason: case insensitive filesystem */
public abstract class C2129DxDJysLV5r implements C2135OooOO0o {
    public final o000oOoO HISPj7KHQ7;
    public final int Wja3o2vx62;
    private final long[] excludeUntilTimes;
    public final int[] eyd3OXAZgV;
    private final Wja3o2vx62[] formats;
    private int hashCode;
    private final int type;

    public C2129DxDJysLV5r(o000oOoO o000oooo, int[] iArr) {
        int i = 0;
        C8253OooO0Oo.OooOOO0(iArr.length > 0);
        this.type = 0;
        o000oooo.getClass();
        this.HISPj7KHQ7 = o000oooo;
        int length = iArr.length;
        this.Wja3o2vx62 = length;
        this.formats = new Wja3o2vx62[length];
        for (int i2 = 0; i2 < iArr.length; i2++) {
            this.formats[i2] = o000oooo.HISPj7KHQ7(iArr[i2]);
        }
        Arrays.sort(this.formats, new C6937OooO0Oo(5));
        this.eyd3OXAZgV = new int[this.Wja3o2vx62];
        while (true) {
            int i3 = this.Wja3o2vx62;
            if (i < i3) {
                this.eyd3OXAZgV[i] = o000oooo.Wja3o2vx62(this.formats[i]);
                i++;
            } else {
                this.excludeUntilTimes = new long[i3];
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
        C2129DxDJysLV5r dxDJysLV5r = (C2129DxDJysLV5r) obj;
        return this.HISPj7KHQ7.equals(dxDJysLV5r.HISPj7KHQ7) && Arrays.equals(this.eyd3OXAZgV, dxDJysLV5r.eyd3OXAZgV);
    }

    public final Wja3o2vx62 getFormat(int i) {
        return this.formats[i];
    }

    public final int getIndexInTrackGroup(int i) {
        return this.eyd3OXAZgV[i];
    }

    public final Wja3o2vx62 getSelectedFormat() {
        return this.formats[getSelectedIndex()];
    }

    public final int getSelectedIndexInTrackGroup() {
        return this.eyd3OXAZgV[getSelectedIndex()];
    }

    public final o000oOoO getTrackGroup() {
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
