package oOOO0O0O.o00OO0;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2178OooO0oo;
import okhttp3.internal.ws.RealWebSocket;

public final class cWbN6pumKk {
    private static final int ID_EBML = 440786851;
    private static final int SEARCH_LENGTH = 1024;
    private int peekLength;
    private final C1913OooOOOo scratch = new C1913OooOOOo(8);

    public final long HISPj7KHQ7(C2178OooO0oo oooO0oo) {
        int i = 0;
        oooO0oo.peekFully(this.scratch.DxDJysLV5r(), 0, 1, false);
        byte b2 = this.scratch.DxDJysLV5r()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (b2 == 0) {
            return Long.MIN_VALUE;
        }
        int i2 = 128;
        int i3 = 0;
        while ((b2 & i2) == 0) {
            i2 >>= 1;
            i3++;
        }
        int i4 = b2 & (~i2);
        oooO0oo.peekFully(this.scratch.DxDJysLV5r(), 1, i3, false);
        while (i < i3) {
            i++;
            i4 = (this.scratch.DxDJysLV5r()[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (i4 << 8);
        }
        this.peekLength = i3 + 1 + this.peekLength;
        return (long) i4;
    }

    public final boolean Wja3o2vx62(C2178OooO0oo oooO0oo) {
        long HISPj7KHQ7;
        int i;
        long length = oooO0oo.getLength();
        int i2 = (length > -1 ? 1 : (length == -1 ? 0 : -1));
        long j = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        if (i2 != 0 && length <= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            j = length;
        }
        int i3 = (int) j;
        oooO0oo.peekFully(this.scratch.DxDJysLV5r(), 0, 4, false);
        long OooOo00 = this.scratch.OooOo00();
        this.peekLength = 4;
        while (OooOo00 != 440786851) {
            int i4 = this.peekLength + 1;
            this.peekLength = i4;
            if (i4 == i3) {
                return false;
            }
            oooO0oo.peekFully(this.scratch.DxDJysLV5r(), 0, 1, false);
            OooOo00 = ((OooOo00 << 8) & -256) | ((long) (this.scratch.DxDJysLV5r()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        }
        long HISPj7KHQ72 = HISPj7KHQ7(oooO0oo);
        long j2 = (long) this.peekLength;
        if (HISPj7KHQ72 == Long.MIN_VALUE) {
            return false;
        }
        if (i2 != 0 && j2 + HISPj7KHQ72 >= length) {
            return false;
        }
        while (true) {
            int i5 = (((long) this.peekLength) > (j2 + HISPj7KHQ72) ? 1 : (((long) this.peekLength) == (j2 + HISPj7KHQ72) ? 0 : -1));
            if (i5 >= 0) {
                return i5 == 0;
            }
            if (HISPj7KHQ7(oooO0oo) != Long.MIN_VALUE && HISPj7KHQ7 >= 0 && HISPj7KHQ7 <= 2147483647L) {
                if (i != 0) {
                    int HISPj7KHQ73 = (int) (HISPj7KHQ7 = HISPj7KHQ7(oooO0oo));
                    oooO0oo.advancePeekPosition(HISPj7KHQ73, false);
                    this.peekLength += HISPj7KHQ73;
                }
            }
        }
        return false;
    }
}
