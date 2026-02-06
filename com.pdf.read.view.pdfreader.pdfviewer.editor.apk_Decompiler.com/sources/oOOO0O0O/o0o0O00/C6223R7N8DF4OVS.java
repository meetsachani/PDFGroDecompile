package oOOO0O0O.o0o0O00;

import java.util.LinkedList;
import oOOO0O0O.o0o0O00O.C6227HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0o0O00.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C6223R7N8DF4OVS {
    public static final C6223R7N8DF4OVS HISPj7KHQ7 = new C6223R7N8DF4OVS(C6225cWbN6pumKk.HISPj7KHQ7, 0, 0, 0);
    private final int binaryShiftByteCount;
    private final int bitCount;
    private final int mode;
    private final C6225cWbN6pumKk token;

    public C6223R7N8DF4OVS(C6225cWbN6pumKk cwbn6pumkk, int i, int i2, int i3) {
        this.token = cwbn6pumkk;
        this.mode = i;
        this.binaryShiftByteCount = i2;
        this.bitCount = i3;
    }

    public final int BsUTWEAMAI() {
        return this.mode;
    }

    public final int DxDJysLV5r() {
        return this.bitCount;
    }

    public final C6223R7N8DF4OVS HISPj7KHQ7(int i) {
        C6225cWbN6pumKk cwbn6pumkk = this.token;
        int i2 = this.mode;
        int i3 = this.bitCount;
        if (i2 == 4 || i2 == 2) {
            int i4 = C6221DxDJysLV5r.Wja3o2vx62[i2][0];
            int i5 = 65535 & i4;
            int i6 = i4 >> 16;
            cwbn6pumkk.getClass();
            C6220BsUTWEAMAI bsUTWEAMAI = new C6220BsUTWEAMAI(cwbn6pumkk, i5, i6);
            i3 += i6;
            i2 = 0;
            cwbn6pumkk = bsUTWEAMAI;
        }
        int i7 = this.binaryShiftByteCount;
        C6223R7N8DF4OVS r7n8df4ovs = new C6223R7N8DF4OVS(cwbn6pumkk, i2, i7 + 1, i3 + ((i7 == 0 || i7 == 31) ? 18 : i7 == 62 ? 9 : 8));
        return r7n8df4ovs.binaryShiftByteCount == 2078 ? r7n8df4ovs.Wja3o2vx62(i + 1) : r7n8df4ovs;
    }

    public final C6227HISPj7KHQ7 OyIbF7L6XB(byte[] bArr) {
        LinkedList<C6225cWbN6pumKk> linkedList = new LinkedList<>();
        for (C6225cWbN6pumKk cwbn6pumkk = Wja3o2vx62(bArr.length).token; cwbn6pumkk != null; cwbn6pumkk = cwbn6pumkk.Wja3o2vx62()) {
            linkedList.addFirst(cwbn6pumkk);
        }
        C6227HISPj7KHQ7 hISPj7KHQ7 = new C6227HISPj7KHQ7();
        for (C6225cWbN6pumKk HISPj7KHQ72 : linkedList) {
            HISPj7KHQ72.HISPj7KHQ7(hISPj7KHQ7, bArr);
        }
        return hISPj7KHQ7;
    }

    public final boolean R7N8DF4OVS(C6223R7N8DF4OVS r7n8df4ovs) {
        int i;
        int i2 = this.bitCount + (C6221DxDJysLV5r.Wja3o2vx62[this.mode][r7n8df4ovs.mode] >> 16);
        int i3 = r7n8df4ovs.binaryShiftByteCount;
        if (i3 > 0 && ((i = this.binaryShiftByteCount) == 0 || i > i3)) {
            i2 += 10;
        }
        return i2 <= r7n8df4ovs.bitCount;
    }

    public final C6223R7N8DF4OVS SJowARcXwM(int i, int i2) {
        C6225cWbN6pumKk cwbn6pumkk = this.token;
        int i3 = this.mode;
        int i4 = i3 == 2 ? 4 : 5;
        int i5 = C6221DxDJysLV5r.eyd3OXAZgV[i3][i];
        cwbn6pumkk.getClass();
        return new C6223R7N8DF4OVS(new C6220BsUTWEAMAI(new C6220BsUTWEAMAI(cwbn6pumkk, i5, i4), i2, 5), this.mode, 0, this.bitCount + i4 + 5);
    }

    public final C6223R7N8DF4OVS Wja3o2vx62(int i) {
        int i2 = this.binaryShiftByteCount;
        if (i2 == 0) {
            return this;
        }
        C6225cWbN6pumKk cwbn6pumkk = this.token;
        cwbn6pumkk.getClass();
        return new C6223R7N8DF4OVS(new C6224Wja3o2vx62(cwbn6pumkk, i - i2, i2), this.mode, 0, this.bitCount);
    }

    public final C6223R7N8DF4OVS cWbN6pumKk(int i, int i2) {
        int i3 = this.bitCount;
        C6225cWbN6pumKk cwbn6pumkk = this.token;
        int i4 = this.mode;
        if (i != i4) {
            int i5 = C6221DxDJysLV5r.Wja3o2vx62[i4][i];
            int i6 = 65535 & i5;
            int i7 = i5 >> 16;
            cwbn6pumkk.getClass();
            i3 += i7;
            cwbn6pumkk = new C6220BsUTWEAMAI(cwbn6pumkk, i6, i7);
        }
        int i8 = i == 2 ? 4 : 5;
        cwbn6pumkk.getClass();
        return new C6223R7N8DF4OVS(new C6220BsUTWEAMAI(cwbn6pumkk, i2, i8), i, 0, i3 + i8);
    }

    public final int eyd3OXAZgV() {
        return this.binaryShiftByteCount;
    }

    public final String toString() {
        return String.format("%s bits=%d bytes=%d", new Object[]{C6221DxDJysLV5r.HISPj7KHQ7[this.mode], Integer.valueOf(this.bitCount), Integer.valueOf(this.binaryShiftByteCount)});
    }
}
