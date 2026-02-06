package oOOO0O0O.o0OOoO;

import com.inmobi.commons.core.configs.AdConfig;
import oOOO0O0O.o0OOo0oO.C4312OooO00o;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import okhttp3.internal.ws.RealWebSocket;

/* renamed from: oOOO0O0O.o0OOoO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C4354cWbN6pumKk {
    private static final int ID_EBML = 440786851;
    private static final int SEARCH_LENGTH = 1024;
    private int peekLength;
    private final C4643OooOoo0 scratch = new C4643OooOoo0(8);

    public final long HISPj7KHQ7(C4312OooO00o oooO00o) {
        int i = 0;
        oooO00o.peekFully(this.scratch.DxDJysLV5r(), 0, 1, false);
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
        oooO00o.peekFully(this.scratch.DxDJysLV5r(), 1, i3, false);
        while (i < i3) {
            i++;
            i4 = (this.scratch.DxDJysLV5r()[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (i4 << 8);
        }
        this.peekLength = i3 + 1 + this.peekLength;
        return (long) i4;
    }

    public final boolean Wja3o2vx62(C4312OooO00o oooO00o) {
        long HISPj7KHQ7;
        int i;
        long length = oooO00o.getLength();
        int i2 = (length > -1 ? 1 : (length == -1 ? 0 : -1));
        long j = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        if (i2 != 0 && length <= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            j = length;
        }
        int i3 = (int) j;
        oooO00o.peekFully(this.scratch.DxDJysLV5r(), 0, 4, false);
        long OooOOo = this.scratch.OooOOo();
        this.peekLength = 4;
        while (OooOOo != 440786851) {
            int i4 = this.peekLength + 1;
            this.peekLength = i4;
            if (i4 == i3) {
                return false;
            }
            oooO00o.peekFully(this.scratch.DxDJysLV5r(), 0, 1, false);
            OooOOo = ((OooOOo << 8) & -256) | ((long) (this.scratch.DxDJysLV5r()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        }
        long HISPj7KHQ72 = HISPj7KHQ7(oooO00o);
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
            if (HISPj7KHQ7(oooO00o) != Long.MIN_VALUE && HISPj7KHQ7 >= 0 && HISPj7KHQ7 <= 2147483647L) {
                if (i != 0) {
                    int HISPj7KHQ73 = (int) (HISPj7KHQ7 = HISPj7KHQ7(oooO00o));
                    oooO00o.advancePeekPosition(HISPj7KHQ73, false);
                    this.peekLength += HISPj7KHQ73;
                }
            }
        }
        return false;
    }
}
