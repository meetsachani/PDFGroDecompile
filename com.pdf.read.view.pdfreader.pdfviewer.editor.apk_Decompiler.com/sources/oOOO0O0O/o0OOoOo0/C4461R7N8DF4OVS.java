package oOOO0O0O.o0OOoOo0;

import java.io.EOFException;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo0.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C4461R7N8DF4OVS {
    private int currentSegmentIndex = -1;
    private final C4643OooOoo0 packetArray = new C4643OooOoo0(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    private final C4464cWbN6pumKk pageHeader = new C4464cWbN6pumKk();
    private boolean populated;
    private int segmentCount;

    public final void BsUTWEAMAI() {
        C4464cWbN6pumKk cwbn6pumkk = this.pageHeader;
        cwbn6pumkk.HISPj7KHQ7 = 0;
        cwbn6pumkk.Wja3o2vx62 = 0;
        cwbn6pumkk.eyd3OXAZgV = 0;
        cwbn6pumkk.DxDJysLV5r = 0;
        cwbn6pumkk.BsUTWEAMAI = 0;
        this.packetArray.OooOo(0);
        this.currentSegmentIndex = -1;
        this.populated = false;
    }

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        int i;
        C3607eyd3OXAZgV.OooO0Oo(oooO0oO != null);
        if (this.populated) {
            this.populated = false;
            this.packetArray.OooOo(0);
        }
        while (!this.populated) {
            if (this.currentSegmentIndex < 0) {
                if (this.pageHeader.Wja3o2vx62(oooO0oO, -1) && this.pageHeader.HISPj7KHQ7(oooO0oO, true)) {
                    C4464cWbN6pumKk cwbn6pumkk = this.pageHeader;
                    int i2 = cwbn6pumkk.DxDJysLV5r;
                    if ((cwbn6pumkk.HISPj7KHQ7 & 1) == 1 && this.packetArray.R7N8DF4OVS() == 0) {
                        i2 += HISPj7KHQ7(0);
                        i = this.segmentCount;
                    } else {
                        i = 0;
                    }
                    try {
                        oooO0oO.skipFully(i2);
                        this.currentSegmentIndex = i;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int HISPj7KHQ7 = HISPj7KHQ7(this.currentSegmentIndex);
            int i3 = this.currentSegmentIndex + this.segmentCount;
            if (HISPj7KHQ7 > 0) {
                C4643OooOoo0 oooOoo0 = this.packetArray;
                oooOoo0.eyd3OXAZgV(oooOoo0.R7N8DF4OVS() + HISPj7KHQ7);
                try {
                    oooO0oO.readFully(this.packetArray.DxDJysLV5r(), this.packetArray.R7N8DF4OVS(), HISPj7KHQ7);
                    C4643OooOoo0 oooOoo02 = this.packetArray;
                    oooOoo02.OooOoO(oooOoo02.R7N8DF4OVS() + HISPj7KHQ7);
                    this.populated = this.pageHeader.R7N8DF4OVS[i3 + -1] != 255;
                } catch (EOFException unused2) {
                    return false;
                }
            }
            if (i3 == this.pageHeader.eyd3OXAZgV) {
                i3 = -1;
            }
            this.currentSegmentIndex = i3;
        }
        return true;
    }

    public final int HISPj7KHQ7(int i) {
        int i2;
        int i3 = 0;
        this.segmentCount = 0;
        do {
            int i4 = this.segmentCount;
            int i5 = i + i4;
            C4464cWbN6pumKk cwbn6pumkk = this.pageHeader;
            if (i5 >= cwbn6pumkk.eyd3OXAZgV) {
                break;
            }
            int[] iArr = cwbn6pumkk.R7N8DF4OVS;
            this.segmentCount = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }

    public final void R7N8DF4OVS() {
        if (this.packetArray.DxDJysLV5r().length != 65025) {
            C4643OooOoo0 oooOoo0 = this.packetArray;
            oooOoo0.OooOoO0(Arrays.copyOf(oooOoo0.DxDJysLV5r(), Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, this.packetArray.R7N8DF4OVS())), this.packetArray.R7N8DF4OVS());
        }
    }

    public final C4464cWbN6pumKk Wja3o2vx62() {
        return this.pageHeader;
    }

    public final C4643OooOoo0 eyd3OXAZgV() {
        return this.packetArray;
    }
}
