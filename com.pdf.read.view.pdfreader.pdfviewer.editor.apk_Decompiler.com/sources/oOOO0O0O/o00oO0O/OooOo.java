package oOOO0O0O.o00oO0O;

import androidx.compose.runtime.changelist.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOo {
    public final /* synthetic */ HISPj7KHQ7 HISPj7KHQ7;
    private int intIdx;
    private int objIdx;
    private int opIdx;

    public OooOo(HISPj7KHQ7 hISPj7KHQ7) {
        this.HISPj7KHQ7 = hISPj7KHQ7;
    }

    public final boolean DxDJysLV5r() {
        int i = this.opIdx;
        HISPj7KHQ7 hISPj7KHQ7 = this.HISPj7KHQ7;
        if (i >= hISPj7KHQ7.opCodesSize) {
            return false;
        }
        C2982OooOo0o eyd3OXAZgV = eyd3OXAZgV();
        this.intIdx = eyd3OXAZgV.Wja3o2vx62() + this.intIdx;
        this.objIdx = eyd3OXAZgV.DxDJysLV5r() + this.objIdx;
        int i2 = this.opIdx + 1;
        this.opIdx = i2;
        return i2 < hISPj7KHQ7.opCodesSize;
    }

    public final int HISPj7KHQ7(int i) {
        return this.HISPj7KHQ7.intArgs[this.intIdx + i];
    }

    public final Object Wja3o2vx62(int i) {
        return this.HISPj7KHQ7.objectArgs[this.objIdx + i];
    }

    public final C2982OooOo0o eyd3OXAZgV() {
        C2982OooOo0o oooOo0o = this.HISPj7KHQ7.opCodes[this.opIdx];
        C8255OooO0o0.OooOO0(oooOo0o);
        return oooOo0o;
    }
}
