package oOOO0O0O.o0OOoOo;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4329OooOOoo;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOo.OooOo00  reason: case insensitive filesystem */
public final class C4431OooOo00 {
    private static final String TAG = "PsDurationReader";
    private static final int TIMESTAMP_SEARCH_BYTES = 20000;
    private long durationUs = C.TIME_UNSET;
    private long firstScrValue = C.TIME_UNSET;
    private boolean isDurationRead;
    private boolean isFirstScrValueRead;
    private boolean isLastScrValueRead;
    private long lastScrValue = C.TIME_UNSET;
    private final C4643OooOoo0 packetBuffer = new C4643OooOoo0();
    private final C4649Oooo0OO scrTimestampAdjuster = new C4649Oooo0OO(0);

    public static int BsUTWEAMAI(int i, byte[] bArr) {
        return (bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }

    public static long cWbN6pumKk(C4643OooOoo0 oooOoo0) {
        C4643OooOoo0 oooOoo02 = oooOoo0;
        int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
        if (oooOoo0.HISPj7KHQ7() < 9) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        oooOoo02.OyIbF7L6XB(bArr, 0, 9);
        oooOoo02.OooOoOO(BsUTWEAMAI);
        byte b2 = bArr[0];
        if ((b2 & 196) == 68) {
            byte b3 = bArr[2];
            if ((b3 & 4) == 4) {
                byte b4 = bArr[4];
                if ((b4 & 4) == 4 && (bArr[5] & 1) == 1 && (bArr[8] & 3) == 3) {
                    long j = (long) b2;
                    long j2 = (long) b3;
                    return ((j2 & 3) << 13) | ((j & 3) << 28) | (((56 & j) >> 3) << 30) | ((((long) bArr[1]) & 255) << 20) | (((j2 & 248) >> 3) << 15) | ((((long) bArr[3]) & 255) << 5) | ((((long) b4) & 248) >> 3);
                }
            }
        }
        return C.TIME_UNSET;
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

    public final int R7N8DF4OVS(C4318OooO0oO oooO0oO, C4329OooOOoo oooOOoo) {
        boolean z = this.isLastScrValueRead;
        long j = C.TIME_UNSET;
        if (!z) {
            long length = oooO0oO.getLength();
            int min = (int) Math.min(20000, length);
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
            int R7N8DF4OVS = oooOoo0.R7N8DF4OVS() - 4;
            while (true) {
                if (R7N8DF4OVS < BsUTWEAMAI) {
                    break;
                }
                if (BsUTWEAMAI(R7N8DF4OVS, oooOoo0.DxDJysLV5r()) == 442) {
                    oooOoo0.OooOoOO(R7N8DF4OVS + 4);
                    long cWbN6pumKk = cWbN6pumKk(oooOoo0);
                    if (cWbN6pumKk != C.TIME_UNSET) {
                        j = cWbN6pumKk;
                        break;
                    }
                }
                R7N8DF4OVS--;
            }
            this.lastScrValue = j;
            this.isLastScrValueRead = true;
            return 0;
        } else if (this.lastScrValue == C.TIME_UNSET) {
            HISPj7KHQ7(oooO0oO);
            return 0;
        } else if (!this.isFirstScrValueRead) {
            int min2 = (int) Math.min(20000, oooO0oO.getLength());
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
                if (BsUTWEAMAI2 >= R7N8DF4OVS2 - 3) {
                    break;
                }
                if (BsUTWEAMAI(BsUTWEAMAI2, oooOoo02.DxDJysLV5r()) == 442) {
                    oooOoo02.OooOoOO(BsUTWEAMAI2 + 4);
                    long cWbN6pumKk2 = cWbN6pumKk(oooOoo02);
                    if (cWbN6pumKk2 != C.TIME_UNSET) {
                        j = cWbN6pumKk2;
                        break;
                    }
                }
                BsUTWEAMAI2++;
            }
            this.firstScrValue = j;
            this.isFirstScrValueRead = true;
            return 0;
        } else {
            long j4 = this.firstScrValue;
            if (j4 == C.TIME_UNSET) {
                HISPj7KHQ7(oooO0oO);
                return 0;
            }
            long Wja3o2vx62 = this.scrTimestampAdjuster.Wja3o2vx62(this.lastScrValue) - this.scrTimestampAdjuster.Wja3o2vx62(j4);
            this.durationUs = Wja3o2vx62;
            if (Wja3o2vx62 < 0) {
                C4632OooOOOo.R7N8DF4OVS(TAG, "Invalid duration: " + this.durationUs + ". Using TIME_UNSET instead.");
                this.durationUs = C.TIME_UNSET;
            }
            HISPj7KHQ7(oooO0oO);
            return 0;
        }
    }

    public final long Wja3o2vx62() {
        return this.durationUs;
    }

    public final C4649Oooo0OO eyd3OXAZgV() {
        return this.scrTimestampAdjuster;
    }
}
