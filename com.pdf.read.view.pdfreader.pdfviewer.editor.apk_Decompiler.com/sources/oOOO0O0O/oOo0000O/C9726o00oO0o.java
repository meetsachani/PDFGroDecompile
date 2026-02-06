package oOOO0O0O.oOo0000O;

import com.inmobi.commons.core.configs.AdConfig;
import io.grpc.internal.R7N8DF4OVS;

/* renamed from: oOOO0O0O.oOo0000O.o00oO0o  reason: case insensitive filesystem */
public final class C9726o00oO0o {
    public final /* synthetic */ R7N8DF4OVS HISPj7KHQ7;

    public C9726o00oO0o(R7N8DF4OVS r7n8df4ovs) {
        this.HISPj7KHQ7 = r7n8df4ovs;
    }

    public static void HISPj7KHQ7(C9726o00oO0o o00oo0o, int i) {
        int i2;
        R7N8DF4OVS r7n8df4ovs = o00oo0o.HISPj7KHQ7;
        int Wja3o2vx62 = r7n8df4ovs.inflaterInputEnd - r7n8df4ovs.inflaterInputStart;
        if (Wja3o2vx62 > 0) {
            int min = Math.min(Wja3o2vx62, i);
            r7n8df4ovs.crc.update(r7n8df4ovs.inflaterInput, r7n8df4ovs.inflaterInputStart, min);
            R7N8DF4OVS.DxDJysLV5r(r7n8df4ovs, min);
            i2 = i - min;
        } else {
            i2 = i;
        }
        if (i2 > 0) {
            byte[] bArr = new byte[512];
            int i3 = 0;
            while (i3 < i2) {
                int min2 = Math.min(i2 - i3, 512);
                r7n8df4ovs.gzippedData.o00oO0O(bArr, 0, min2);
                r7n8df4ovs.crc.update(bArr, 0, min2);
                i3 += min2;
            }
        }
        R7N8DF4OVS.OooOOO(r7n8df4ovs, i);
    }

    public final int DxDJysLV5r() {
        R7N8DF4OVS r7n8df4ovs = this.HISPj7KHQ7;
        return r7n8df4ovs.gzippedData.OooO0OO() + (r7n8df4ovs.inflaterInputEnd - r7n8df4ovs.inflaterInputStart);
    }

    public final int Wja3o2vx62() {
        int i;
        R7N8DF4OVS r7n8df4ovs = this.HISPj7KHQ7;
        if (r7n8df4ovs.inflaterInputEnd - r7n8df4ovs.inflaterInputStart > 0) {
            i = r7n8df4ovs.inflaterInput[r7n8df4ovs.inflaterInputStart] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            R7N8DF4OVS.DxDJysLV5r(r7n8df4ovs, 1);
        } else {
            i = r7n8df4ovs.gzippedData.readUnsignedByte();
        }
        r7n8df4ovs.crc.update(i);
        R7N8DF4OVS.OooOOO(r7n8df4ovs, 1);
        return i;
    }

    public final int eyd3OXAZgV() {
        return Wja3o2vx62() | (Wja3o2vx62() << 8);
    }
}
