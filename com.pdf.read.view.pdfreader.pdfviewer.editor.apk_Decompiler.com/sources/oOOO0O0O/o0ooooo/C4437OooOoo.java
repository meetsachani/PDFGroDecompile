package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4329OooOOoo;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOo.OooOoo  reason: case insensitive filesystem */
public final class C4437OooOoo {
    private static final String TAG = "TsDurationReader";
    private long durationUs = C.TIME_UNSET;
    private long firstPcrValue = C.TIME_UNSET;
    private boolean isDurationRead;
    private boolean isFirstPcrValueRead;
    private boolean isLastPcrValueRead;
    private long lastPcrValue = C.TIME_UNSET;
    private final C4643OooOoo0 packetBuffer = new C4643OooOoo0();
    private final C4649Oooo0OO pcrTimestampAdjuster = new C4649Oooo0OO(0);
    private final int timestampSearchBytes;

    public C4437OooOoo(int i) {
        this.timestampSearchBytes = i;
    }

    public final int BsUTWEAMAI(C4318OooO0oO oooO0oO, C4329OooOOoo oooOOoo, int i) {
        if (i <= 0) {
            HISPj7KHQ7(oooO0oO);
            return 0;
        }
        boolean z = this.isLastPcrValueRead;
        long j = C.TIME_UNSET;
        if (!z) {
            long length = oooO0oO.getLength();
            int min = (int) Math.min((long) this.timestampSearchBytes, length);
            long j2 = length - ((long) min);
            if (oooO0oO.getPosition() != j2) {
                oooOOoo.HISPj7KHQ7 = j2;
                return 1;
            }
            this.packetBuffer.OooOo(min);
            oooO0oO.resetPeekPosition();
            oooO0oO.peekFully(this.packetBuffer.DxDJysLV5r(), 0, min);
            C4643OooOoo0 oooOoo0 = this.packetBuffer;
            int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
            int R7N8DF4OVS = oooOoo0.R7N8DF4OVS();
            int i2 = R7N8DF4OVS - 188;
            while (true) {
                if (i2 < BsUTWEAMAI) {
                    break;
                }
                byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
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
                            long OooOOoo = eyd3OXAZgV.OooOOoo(oooOoo0, i2, i);
                            if (OooOOoo != C.TIME_UNSET) {
                                j = OooOOoo;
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
            HISPj7KHQ7(oooO0oO);
            return 0;
        } else if (!this.isFirstPcrValueRead) {
            int min2 = (int) Math.min((long) this.timestampSearchBytes, oooO0oO.getLength());
            long j3 = (long) 0;
            if (oooO0oO.getPosition() != j3) {
                oooOOoo.HISPj7KHQ7 = j3;
                return 1;
            }
            this.packetBuffer.OooOo(min2);
            oooO0oO.resetPeekPosition();
            oooO0oO.peekFully(this.packetBuffer.DxDJysLV5r(), 0, min2);
            C4643OooOoo0 oooOoo02 = this.packetBuffer;
            int BsUTWEAMAI2 = oooOoo02.BsUTWEAMAI();
            int R7N8DF4OVS2 = oooOoo02.R7N8DF4OVS();
            while (true) {
                if (BsUTWEAMAI2 >= R7N8DF4OVS2) {
                    break;
                }
                if (oooOoo02.DxDJysLV5r()[BsUTWEAMAI2] == 71) {
                    long OooOOoo2 = eyd3OXAZgV.OooOOoo(oooOoo02, BsUTWEAMAI2, i);
                    if (OooOOoo2 != C.TIME_UNSET) {
                        j = OooOOoo2;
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
                HISPj7KHQ7(oooO0oO);
                return 0;
            }
            long Wja3o2vx62 = this.pcrTimestampAdjuster.Wja3o2vx62(this.lastPcrValue) - this.pcrTimestampAdjuster.Wja3o2vx62(j4);
            this.durationUs = Wja3o2vx62;
            if (Wja3o2vx62 < 0) {
                C4632OooOOOo.R7N8DF4OVS(TAG, "Invalid duration: " + this.durationUs + ". Using TIME_UNSET instead.");
                this.durationUs = C.TIME_UNSET;
            }
            HISPj7KHQ7(oooO0oO);
            return 0;
        }
    }

    public final boolean DxDJysLV5r() {
        return this.isDurationRead;
    }

    public final void HISPj7KHQ7(C4318OooO0oO oooO0oO) {
        C4643OooOoo0 oooOoo0 = this.packetBuffer;
        byte[] bArr = C4650Oooo0o0.R7N8DF4OVS;
        oooOoo0.getClass();
        oooOoo0.OooOoO0(bArr, bArr.length);
        this.isDurationRead = true;
        oooO0oO.resetPeekPosition();
    }

    public final long Wja3o2vx62() {
        return this.durationUs;
    }

    public final C4649Oooo0OO eyd3OXAZgV() {
        return this.pcrTimestampAdjuster;
    }
}
