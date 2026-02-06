package oOOO0O0O.o00OOO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;

public final class Oooo000 {
    private static final String TAG = "TsDurationReader";
    private long durationUs = C.TIME_UNSET;
    private long firstPcrValue = C.TIME_UNSET;
    private boolean isDurationRead;
    private boolean isFirstPcrValueRead;
    private boolean isLastPcrValueRead;
    private long lastPcrValue = C.TIME_UNSET;
    private final C1913OooOOOo packetBuffer = new C1913OooOOOo();
    private final C1918OooOo0O pcrTimestampAdjuster = new C1918OooOo0O(0);
    private final int timestampSearchBytes;

    public Oooo000(int i) {
        this.timestampSearchBytes = i;
    }

    public final int BsUTWEAMAI(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o, int i) {
        if (i <= 0) {
            HISPj7KHQ7(oooOOo0);
            return 0;
        }
        boolean z = this.isLastPcrValueRead;
        long j = C.TIME_UNSET;
        if (!z) {
            long length = oooOOo0.getLength();
            int min = (int) Math.min((long) this.timestampSearchBytes, length);
            long j2 = length - ((long) min);
            if (oooOOo0.getPosition() != j2) {
                oooo00o.HISPj7KHQ7 = j2;
                return 1;
            }
            this.packetBuffer.OooOoOO(min);
            oooOOo0.resetPeekPosition();
            oooOOo0.peekFully(this.packetBuffer.DxDJysLV5r(), 0, min);
            C1913OooOOOo oooOOOo = this.packetBuffer;
            int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
            int R7N8DF4OVS = oooOOOo.R7N8DF4OVS();
            int i2 = R7N8DF4OVS - 188;
            while (true) {
                if (i2 < BsUTWEAMAI) {
                    break;
                }
                byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
                int i3 = -4;
                int i4 = 0;
                while (true) {
                    if (i3 > 4) {
                        break;
                    }
                    int i5 = (i3 * 188) + i2;
                    if (i5 < BsUTWEAMAI || i5 >= R7N8DF4OVS || DxDJysLV5r[i5] != 71) {
                        i4 = 0;
                    } else {
                        i4++;
                        if (i4 == 5) {
                            long Oooo0oo = C6887OooO0oo.Oooo0oo(oooOOOo, i2, i);
                            if (Oooo0oo != C.TIME_UNSET) {
                                j = Oooo0oo;
                                break;
                            }
                        }
                    }
                    i3++;
                }
                i2--;
            }
            this.lastPcrValue = j;
            this.isLastPcrValueRead = true;
            return 0;
        } else if (this.lastPcrValue == C.TIME_UNSET) {
            HISPj7KHQ7(oooOOo0);
            return 0;
        } else if (!this.isFirstPcrValueRead) {
            int min2 = (int) Math.min((long) this.timestampSearchBytes, oooOOo0.getLength());
            long j3 = (long) 0;
            if (oooOOo0.getPosition() != j3) {
                oooo00o.HISPj7KHQ7 = j3;
                return 1;
            }
            this.packetBuffer.OooOoOO(min2);
            oooOOo0.resetPeekPosition();
            oooOOo0.peekFully(this.packetBuffer.DxDJysLV5r(), 0, min2);
            C1913OooOOOo oooOOOo2 = this.packetBuffer;
            int BsUTWEAMAI2 = oooOOOo2.BsUTWEAMAI();
            int R7N8DF4OVS2 = oooOOOo2.R7N8DF4OVS();
            while (true) {
                if (BsUTWEAMAI2 >= R7N8DF4OVS2) {
                    break;
                }
                if (oooOOOo2.DxDJysLV5r()[BsUTWEAMAI2] == 71) {
                    long Oooo0oo2 = C6887OooO0oo.Oooo0oo(oooOOOo2, BsUTWEAMAI2, i);
                    if (Oooo0oo2 != C.TIME_UNSET) {
                        j = Oooo0oo2;
                        break;
                    }
                }
                BsUTWEAMAI2++;
            }
            this.firstPcrValue = j;
            this.isFirstPcrValueRead = true;
            return 0;
        } else {
            long j4 = this.firstPcrValue;
            if (j4 == C.TIME_UNSET) {
                HISPj7KHQ7(oooOOo0);
                return 0;
            }
            this.durationUs = this.pcrTimestampAdjuster.eyd3OXAZgV(this.lastPcrValue) - this.pcrTimestampAdjuster.Wja3o2vx62(j4);
            HISPj7KHQ7(oooOOo0);
            return 0;
        }
    }

    public final boolean DxDJysLV5r() {
        return this.isDurationRead;
    }

    public final void HISPj7KHQ7(C2187OooOOo0 oooOOo0) {
        C1913OooOOOo oooOOOo = this.packetBuffer;
        byte[] bArr = C1919OooOo0o.R7N8DF4OVS;
        oooOOOo.getClass();
        oooOOOo.OooOoo0(bArr, bArr.length);
        this.isDurationRead = true;
        oooOOo0.resetPeekPosition();
    }

    public final long Wja3o2vx62() {
        return this.durationUs;
    }

    public final C1918OooOo0O eyd3OXAZgV() {
        return this.pcrTimestampAdjuster;
    }
}
