package oOOO0O0O.o0ooO0OO;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.OutputStream;

/* renamed from: oOOO0O0O.o0ooO0OO.Oooo000  reason: case insensitive filesystem */
public final class C6727Oooo000 {
    public int BsUTWEAMAI;
    public int DxDJysLV5r;
    public byte[][] HISPj7KHQ7;
    public int[] OyIbF7L6XB;
    public int R7N8DF4OVS;
    public int SJowARcXwM;
    public byte[] Wja3o2vx62;
    public int cWbN6pumKk;
    public OutputStream eyd3OXAZgV;

    public final int HISPj7KHQ7() {
        try {
            byte[] bArr = this.Wja3o2vx62;
            int i = this.R7N8DF4OVS;
            int i2 = i + 1;
            this.R7N8DF4OVS = i2;
            byte b2 = (this.cWbN6pumKk << 8) | (bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.cWbN6pumKk = b2;
            int i3 = this.SJowARcXwM;
            int i4 = i3 + 8;
            this.SJowARcXwM = i4;
            int i5 = this.BsUTWEAMAI;
            if (i4 < i5) {
                this.R7N8DF4OVS = i + 2;
                this.cWbN6pumKk = (b2 << 8) | (bArr[i2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                this.SJowARcXwM = i3 + 16;
            }
            int i6 = this.cWbN6pumKk;
            int i7 = this.SJowARcXwM;
            int i8 = (i6 >> (i7 - i5)) & this.OyIbF7L6XB[i5 - 9];
            this.SJowARcXwM = i7 - i5;
            return i8;
        } catch (ArrayIndexOutOfBoundsException unused) {
            return 257;
        }
    }

    public final void Wja3o2vx62() {
        this.HISPj7KHQ7 = new byte[8192][];
        for (int i = 0; i < 256; i++) {
            byte[] bArr = new byte[1];
            this.HISPj7KHQ7[i] = bArr;
            bArr[0] = (byte) i;
        }
        this.DxDJysLV5r = 258;
        this.BsUTWEAMAI = 9;
    }
}
