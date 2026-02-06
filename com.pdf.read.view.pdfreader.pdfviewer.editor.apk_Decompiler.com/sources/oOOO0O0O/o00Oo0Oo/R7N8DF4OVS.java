package oOOO0O0O.o00OO0OO;

import java.io.EOFException;
import java.util.Arrays;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class R7N8DF4OVS {
    private int currentSegmentIndex = -1;
    private final C1913OooOOOo packetArray = new C1913OooOOOo(new byte[OggPageHeader.MAX_PAGE_PAYLOAD], 0);
    private final cWbN6pumKk pageHeader = new cWbN6pumKk();
    private boolean populated;
    private int segmentCount;

    public final void BsUTWEAMAI() {
        cWbN6pumKk cwbn6pumkk = this.pageHeader;
        cwbn6pumkk.HISPj7KHQ7 = 0;
        cwbn6pumkk.Wja3o2vx62 = 0;
        cwbn6pumkk.eyd3OXAZgV = 0;
        cwbn6pumkk.DxDJysLV5r = 0;
        cwbn6pumkk.BsUTWEAMAI = 0;
        this.packetArray.OooOoOO(0);
        this.currentSegmentIndex = -1;
        this.populated = false;
    }

    public final boolean DxDJysLV5r(C2187OooOOo0 oooOOo0) {
        int i;
        C8253OooO0Oo.OooOOO0(oooOOo0 != null);
        if (this.populated) {
            this.populated = false;
            this.packetArray.OooOoOO(0);
        }
        while (!this.populated) {
            if (this.currentSegmentIndex < 0) {
                if (this.pageHeader.Wja3o2vx62(oooOOo0, -1) && this.pageHeader.HISPj7KHQ7(oooOOo0, true)) {
                    cWbN6pumKk cwbn6pumkk = this.pageHeader;
                    int i2 = cwbn6pumkk.DxDJysLV5r;
                    if ((cwbn6pumkk.HISPj7KHQ7 & 1) == 1 && this.packetArray.R7N8DF4OVS() == 0) {
                        i2 += HISPj7KHQ7(0);
                        i = this.segmentCount;
                    } else {
                        i = 0;
                    }
                    try {
                        oooOOo0.skipFully(i2);
                        this.currentSegmentIndex = i;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int HISPj7KHQ7 = HISPj7KHQ7(this.currentSegmentIndex);
            int i3 = this.currentSegmentIndex + this.segmentCount;
            if (HISPj7KHQ7 > 0) {
                C1913OooOOOo oooOOOo = this.packetArray;
                oooOOOo.eyd3OXAZgV(oooOOOo.R7N8DF4OVS() + HISPj7KHQ7);
                try {
                    oooOOo0.readFully(this.packetArray.DxDJysLV5r(), this.packetArray.R7N8DF4OVS(), HISPj7KHQ7);
                    C1913OooOOOo oooOOOo2 = this.packetArray;
                    oooOOOo2.OooOoo(oooOOOo2.R7N8DF4OVS() + HISPj7KHQ7);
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
            cWbN6pumKk cwbn6pumkk = this.pageHeader;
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
            C1913OooOOOo oooOOOo = this.packetArray;
            oooOOOo.OooOoo0(Arrays.copyOf(oooOOOo.DxDJysLV5r(), Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, this.packetArray.R7N8DF4OVS())), this.packetArray.R7N8DF4OVS());
        }
    }

    public final cWbN6pumKk Wja3o2vx62() {
        return this.pageHeader;
    }

    public final C1913OooOOOo eyd3OXAZgV() {
        return this.packetArray;
    }
}
