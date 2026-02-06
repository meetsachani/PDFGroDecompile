package oOOO0O0O.o00OOO;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;

public final class OooOo {
    private static final String TAG = "PsDurationReader";
    private static final int TIMESTAMP_SEARCH_BYTES = 20000;
    private long durationUs = C.TIME_UNSET;
    private long firstScrValue = C.TIME_UNSET;
    private boolean isDurationRead;
    private boolean isFirstScrValueRead;
    private boolean isLastScrValueRead;
    private long lastScrValue = C.TIME_UNSET;
    private final C1913OooOOOo packetBuffer = new C1913OooOOOo();
    private final C1918OooOo0O scrTimestampAdjuster = new C1918OooOo0O(0);

    public static int BsUTWEAMAI(int i, byte[] bArr) {
        return (bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }

    public static long cWbN6pumKk(C1913OooOOOo oooOOOo) {
        C1913OooOOOo oooOOOo2 = oooOOOo;
        int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
        if (oooOOOo.HISPj7KHQ7() < 9) {
            return C.TIME_UNSET;
        }
        byte[] bArr = new byte[9];
        oooOOOo2.OooO00o(bArr, 0, 9);
        oooOOOo2.OooOooO(BsUTWEAMAI);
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

    public final void HISPj7KHQ7(C2187OooOOo0 oooOOo0) {
        C1913OooOOOo oooOOOo = this.packetBuffer;
        byte[] bArr = C1919OooOo0o.R7N8DF4OVS;
        oooOOOo.getClass();
        oooOOOo.OooOoo0(bArr, bArr.length);
        this.isDurationRead = true;
        oooOOo0.resetPeekPosition();
    }

    public final int R7N8DF4OVS(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        boolean z = this.isLastScrValueRead;
        long j = C.TIME_UNSET;
        if (!z) {
            long length = oooOOo0.getLength();
            int min = (int) Math.min(20000, length);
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
            int R7N8DF4OVS = oooOOOo.R7N8DF4OVS() - 4;
            while (true) {
                if (R7N8DF4OVS < BsUTWEAMAI) {
                    break;
                }
                if (BsUTWEAMAI(R7N8DF4OVS, oooOOOo.DxDJysLV5r()) == 442) {
                    oooOOOo.OooOooO(R7N8DF4OVS + 4);
                    long cWbN6pumKk = cWbN6pumKk(oooOOOo);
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
            HISPj7KHQ7(oooOOo0);
            return 0;
        } else if (!this.isFirstScrValueRead) {
            int min2 = (int) Math.min(20000, oooOOo0.getLength());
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
                if (BsUTWEAMAI2 >= R7N8DF4OVS2 - 3) {
                    break;
                }
                if (BsUTWEAMAI(BsUTWEAMAI2, oooOOOo2.DxDJysLV5r()) == 442) {
                    oooOOOo2.OooOooO(BsUTWEAMAI2 + 4);
                    long cWbN6pumKk2 = cWbN6pumKk(oooOOOo2);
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
                HISPj7KHQ7(oooOOo0);
                return 0;
            }
            this.durationUs = this.scrTimestampAdjuster.eyd3OXAZgV(this.lastScrValue) - this.scrTimestampAdjuster.Wja3o2vx62(j4);
            HISPj7KHQ7(oooOOo0);
            return 0;
        }
    }

    public final long Wja3o2vx62() {
        return this.durationUs;
    }

    public final C1918OooOo0O eyd3OXAZgV() {
        return this.scrTimestampAdjuster;
    }
}
