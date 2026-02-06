package oOOO0O0O.o0Oo0;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0o0.C4302DxDJysLV5r;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo0.C4655HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo0.C4659OooO0oo;
import oOOO0O0O.o0Oo0Oo0.C4678Wja3o2vx62;
import oOOO0O0O.o0Oo0Oo0.OooO00o;

/* renamed from: oOOO0O0O.o0Oo0.OoooO  reason: case insensitive filesystem */
public final class C4534OoooO {
    private static final int INITIAL_SCRATCH_SIZE = 32;
    private final int allocationLength;
    private final C4678Wja3o2vx62 allocator;
    private C4537OoooO0O firstAllocationNode;
    private C4537OoooO0O readAllocationNode;
    private final C4643OooOoo0 scratch = new C4643OooOoo0(32);
    private long totalBytesWritten;
    private C4537OoooO0O writeAllocationNode;

    public C4534OoooO(C4678Wja3o2vx62 wja3o2vx62) {
        this.allocator = wja3o2vx62;
        int Wja3o2vx62 = ((C4659OooO0oo) wja3o2vx62).Wja3o2vx62();
        this.allocationLength = Wja3o2vx62;
        C4537OoooO0O ooooO0O = new C4537OoooO0O(0, Wja3o2vx62);
        this.firstAllocationNode = ooooO0O;
        this.readAllocationNode = ooooO0O;
        this.writeAllocationNode = ooooO0O;
    }

    public static C4537OoooO0O BsUTWEAMAI(C4537OoooO0O ooooO0O, long j, ByteBuffer byteBuffer, int i) {
        while (j >= ooooO0O.Wja3o2vx62) {
            ooooO0O = ooooO0O.DxDJysLV5r;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (ooooO0O.Wja3o2vx62 - j));
            C4655HISPj7KHQ7 hISPj7KHQ7 = ooooO0O.eyd3OXAZgV;
            byteBuffer.put(hISPj7KHQ7.HISPj7KHQ7, ((int) (j - ooooO0O.HISPj7KHQ7)) + hISPj7KHQ7.Wja3o2vx62, min);
            i -= min;
            j += (long) min;
            if (j == ooooO0O.Wja3o2vx62) {
                ooooO0O = ooooO0O.DxDJysLV5r;
            }
        }
        return ooooO0O;
    }

    public static C4537OoooO0O R7N8DF4OVS(C4537OoooO0O ooooO0O, long j, byte[] bArr, int i) {
        while (j >= ooooO0O.Wja3o2vx62) {
            ooooO0O = ooooO0O.DxDJysLV5r;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (ooooO0O.Wja3o2vx62 - j));
            C4655HISPj7KHQ7 hISPj7KHQ7 = ooooO0O.eyd3OXAZgV;
            System.arraycopy(hISPj7KHQ7.HISPj7KHQ7, ((int) (j - ooooO0O.HISPj7KHQ7)) + hISPj7KHQ7.Wja3o2vx62, bArr, i - i2, min);
            i2 -= min;
            j += (long) min;
            if (j == ooooO0O.Wja3o2vx62) {
                ooooO0O = ooooO0O.DxDJysLV5r;
            }
        }
        return ooooO0O;
    }

    public static C4537OoooO0O cWbN6pumKk(C4537OoooO0O ooooO0O, C4306cWbN6pumKk cwbn6pumkk, C4538OoooOO0 ooooOO0, C4643OooOoo0 oooOoo0) {
        C4537OoooO0O ooooO0O2;
        int i;
        C4306cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        C4538OoooOO0 ooooOO02 = ooooOO0;
        C4643OooOoo0 oooOoo02 = oooOoo0;
        if (cwbn6pumkk2.DxDJysLV5r(1073741824)) {
            long j = ooooOO02.Wja3o2vx62;
            oooOoo02.OooOo(1);
            C4537OoooO0O R7N8DF4OVS = R7N8DF4OVS(ooooO0O, j, oooOoo0.DxDJysLV5r(), 1);
            long j2 = j + 1;
            byte b2 = oooOoo0.DxDJysLV5r()[0];
            boolean z = (b2 & 128) != 0;
            byte b3 = b2 & Byte.MAX_VALUE;
            C4302DxDJysLV5r dxDJysLV5r = cwbn6pumkk2.o0000OO0;
            byte[] bArr = dxDJysLV5r.HISPj7KHQ7;
            if (bArr == null) {
                dxDJysLV5r.HISPj7KHQ7 = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            ooooO0O2 = R7N8DF4OVS(R7N8DF4OVS, j2, dxDJysLV5r.HISPj7KHQ7, b3);
            long j3 = j2 + ((long) b3);
            if (z) {
                oooOoo02.OooOo(2);
                ooooO0O2 = R7N8DF4OVS(ooooO0O2, j3, oooOoo0.DxDJysLV5r(), 2);
                j3 += 2;
                i = oooOoo0.OooOo0O();
            } else {
                i = 1;
            }
            int[] iArr = dxDJysLV5r.DxDJysLV5r;
            if (iArr == null || iArr.length < i) {
                iArr = new int[i];
            }
            int[] iArr2 = iArr;
            int[] iArr3 = dxDJysLV5r.BsUTWEAMAI;
            if (iArr3 == null || iArr3.length < i) {
                iArr3 = new int[i];
            }
            int[] iArr4 = iArr3;
            if (z) {
                int i2 = i * 6;
                oooOoo02.OooOo(i2);
                ooooO0O2 = R7N8DF4OVS(ooooO0O2, j3, oooOoo0.DxDJysLV5r(), i2);
                j3 += (long) i2;
                oooOoo02.OooOoOO(0);
                for (int i3 = 0; i3 < i; i3++) {
                    iArr2[i3] = oooOoo0.OooOo0O();
                    iArr4[i3] = oooOoo0.OooOo00();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = ooooOO02.HISPj7KHQ7 - ((int) (j3 - ooooOO02.Wja3o2vx62));
            }
            C4330OooOo oooOo = ooooOO02.eyd3OXAZgV;
            int i4 = C4650Oooo0o0.HISPj7KHQ7;
            dxDJysLV5r.eyd3OXAZgV(i, iArr2, iArr4, oooOo.Wja3o2vx62, dxDJysLV5r.HISPj7KHQ7, oooOo.HISPj7KHQ7, oooOo.eyd3OXAZgV, oooOo.DxDJysLV5r);
            long j4 = ooooOO02.Wja3o2vx62;
            int i5 = (int) (j3 - j4);
            ooooOO02.Wja3o2vx62 = j4 + ((long) i5);
            ooooOO02.HISPj7KHQ7 -= i5;
        } else {
            ooooO0O2 = ooooO0O;
        }
        if (cwbn6pumkk2.DxDJysLV5r(268435456)) {
            oooOoo02.OooOo(4);
            C4537OoooO0O R7N8DF4OVS2 = R7N8DF4OVS(ooooO0O2, ooooOO02.Wja3o2vx62, oooOoo0.DxDJysLV5r(), 4);
            int OooOo00 = oooOoo0.OooOo00();
            ooooOO02.Wja3o2vx62 += 4;
            ooooOO02.HISPj7KHQ7 -= 4;
            cwbn6pumkk2.cWbN6pumKk(OooOo00);
            C4537OoooO0O BsUTWEAMAI = BsUTWEAMAI(R7N8DF4OVS2, ooooOO02.Wja3o2vx62, cwbn6pumkk2.o0000OO, OooOo00);
            ooooOO02.Wja3o2vx62 += (long) OooOo00;
            int i6 = ooooOO02.HISPj7KHQ7 - OooOo00;
            ooooOO02.HISPj7KHQ7 = i6;
            ByteBuffer byteBuffer = cwbn6pumkk2.o0000Oo0;
            if (byteBuffer == null || byteBuffer.capacity() < i6) {
                cwbn6pumkk2.o0000Oo0 = ByteBuffer.allocate(i6);
            } else {
                cwbn6pumkk2.o0000Oo0.clear();
            }
            return BsUTWEAMAI(BsUTWEAMAI, ooooOO02.Wja3o2vx62, cwbn6pumkk2.o0000Oo0, ooooOO02.HISPj7KHQ7);
        }
        cwbn6pumkk2.cWbN6pumKk(ooooOO02.HISPj7KHQ7);
        return BsUTWEAMAI(ooooO0O2, ooooOO02.Wja3o2vx62, cwbn6pumkk2.o0000OO, ooooOO02.HISPj7KHQ7);
    }

    public final int DxDJysLV5r(int i) {
        C4537OoooO0O ooooO0O = this.writeAllocationNode;
        if (ooooO0O.eyd3OXAZgV == null) {
            C4655HISPj7KHQ7 HISPj7KHQ7 = ((C4659OooO0oo) this.allocator).HISPj7KHQ7();
            C4537OoooO0O ooooO0O2 = new C4537OoooO0O(this.writeAllocationNode.Wja3o2vx62, this.allocationLength);
            ooooO0O.eyd3OXAZgV = HISPj7KHQ7;
            ooooO0O.DxDJysLV5r = ooooO0O2;
        }
        return Math.min(i, (int) (this.writeAllocationNode.Wja3o2vx62 - this.totalBytesWritten));
    }

    public final void HISPj7KHQ7(long j) {
        C4537OoooO0O ooooO0O;
        if (j != -1) {
            while (true) {
                ooooO0O = this.firstAllocationNode;
                if (j < ooooO0O.Wja3o2vx62) {
                    break;
                }
                ((C4659OooO0oo) this.allocator).BsUTWEAMAI(ooooO0O.eyd3OXAZgV);
                C4537OoooO0O ooooO0O2 = this.firstAllocationNode;
                ooooO0O2.eyd3OXAZgV = null;
                C4537OoooO0O ooooO0O3 = ooooO0O2.DxDJysLV5r;
                ooooO0O2.DxDJysLV5r = null;
                this.firstAllocationNode = ooooO0O3;
            }
            if (this.readAllocationNode.HISPj7KHQ7 < ooooO0O.HISPj7KHQ7) {
                this.readAllocationNode = ooooO0O;
            }
        }
    }

    public final void OooO00o() {
        this.readAllocationNode = this.firstAllocationNode;
    }

    public final int OooO0O0(OooO00o oooO00o, int i, boolean z) {
        int DxDJysLV5r = DxDJysLV5r(i);
        C4537OoooO0O ooooO0O = this.writeAllocationNode;
        C4655HISPj7KHQ7 hISPj7KHQ7 = ooooO0O.eyd3OXAZgV;
        int read = oooO00o.read(hISPj7KHQ7.HISPj7KHQ7, ((int) (this.totalBytesWritten - ooooO0O.HISPj7KHQ7)) + hISPj7KHQ7.Wja3o2vx62, DxDJysLV5r);
        if (read != -1) {
            long j = this.totalBytesWritten + ((long) read);
            this.totalBytesWritten = j;
            C4537OoooO0O ooooO0O2 = this.writeAllocationNode;
            if (j == ooooO0O2.Wja3o2vx62) {
                this.writeAllocationNode = ooooO0O2.DxDJysLV5r;
            }
            return read;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    public final void OooO0OO(int i, C4643OooOoo0 oooOoo0) {
        while (i > 0) {
            int DxDJysLV5r = DxDJysLV5r(i);
            C4537OoooO0O ooooO0O = this.writeAllocationNode;
            C4655HISPj7KHQ7 hISPj7KHQ7 = ooooO0O.eyd3OXAZgV;
            oooOoo0.OyIbF7L6XB(hISPj7KHQ7.HISPj7KHQ7, ((int) (this.totalBytesWritten - ooooO0O.HISPj7KHQ7)) + hISPj7KHQ7.Wja3o2vx62, DxDJysLV5r);
            i -= DxDJysLV5r;
            long j = this.totalBytesWritten + ((long) DxDJysLV5r);
            this.totalBytesWritten = j;
            C4537OoooO0O ooooO0O2 = this.writeAllocationNode;
            if (j == ooooO0O2.Wja3o2vx62) {
                this.writeAllocationNode = ooooO0O2.DxDJysLV5r;
            }
        }
    }

    public final void OyIbF7L6XB() {
        C4537OoooO0O ooooO0O = this.firstAllocationNode;
        if (ooooO0O.eyd3OXAZgV != null) {
            ((C4659OooO0oo) this.allocator).DxDJysLV5r(ooooO0O);
            ooooO0O.eyd3OXAZgV = null;
            ooooO0O.DxDJysLV5r = null;
        }
        C4537OoooO0O ooooO0O2 = this.firstAllocationNode;
        int i = this.allocationLength;
        C3607eyd3OXAZgV.OooO0Oo(ooooO0O2.eyd3OXAZgV == null);
        ooooO0O2.HISPj7KHQ7 = 0;
        ooooO0O2.Wja3o2vx62 = (long) i;
        C4537OoooO0O ooooO0O3 = this.firstAllocationNode;
        this.readAllocationNode = ooooO0O3;
        this.writeAllocationNode = ooooO0O3;
        this.totalBytesWritten = 0;
        ((C4659OooO0oo) this.allocator).SJowARcXwM();
    }

    public final void SJowARcXwM(C4306cWbN6pumKk cwbn6pumkk, C4538OoooOO0 ooooOO0) {
        this.readAllocationNode = cWbN6pumKk(this.readAllocationNode, cwbn6pumkk, ooooOO0, this.scratch);
    }

    public final long Wja3o2vx62() {
        return this.totalBytesWritten;
    }

    public final void eyd3OXAZgV(C4306cWbN6pumKk cwbn6pumkk, C4538OoooOO0 ooooOO0) {
        cWbN6pumKk(this.readAllocationNode, cwbn6pumkk, ooooOO0, this.scratch);
    }
}
