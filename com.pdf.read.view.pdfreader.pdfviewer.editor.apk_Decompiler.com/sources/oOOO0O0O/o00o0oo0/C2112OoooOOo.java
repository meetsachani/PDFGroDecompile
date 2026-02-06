package oOOO0O0O.o00O0OO0;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import oOOO0O0O.o00O000.C1866OooO0Oo;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00Oo.C1926DxDJysLV5r;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00O0Oo0.C2147HISPj7KHQ7;
import oOOO0O0O.o00O0Oo0.C2163SJowARcXwM;
import oOOO0O0O.o00O0Oo0.C2164Wja3o2vx62;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0OO0.OoooOOo  reason: case insensitive filesystem */
public final class C2112OoooOOo {
    private static final int INITIAL_SCRATCH_SIZE = 32;
    private final int allocationLength;
    private final C2164Wja3o2vx62 allocator;
    private C2111OoooOOO firstAllocationNode;
    private C2111OoooOOO readAllocationNode;
    private final C1913OooOOOo scratch = new C1913OooOOOo(32);
    private long totalBytesWritten;
    private C2111OoooOOO writeAllocationNode;

    public C2112OoooOOo(C2164Wja3o2vx62 wja3o2vx62) {
        this.allocator = wja3o2vx62;
        int Wja3o2vx62 = ((C2163SJowARcXwM) wja3o2vx62).Wja3o2vx62();
        this.allocationLength = Wja3o2vx62;
        C2111OoooOOO ooooOOO = new C2111OoooOOO(0, Wja3o2vx62);
        this.firstAllocationNode = ooooOOO;
        this.readAllocationNode = ooooOOO;
        this.writeAllocationNode = ooooOOO;
    }

    public static C2111OoooOOO BsUTWEAMAI(C2111OoooOOO ooooOOO, long j, ByteBuffer byteBuffer, int i) {
        while (j >= ooooOOO.Wja3o2vx62) {
            ooooOOO = ooooOOO.DxDJysLV5r;
        }
        while (i > 0) {
            int min = Math.min(i, (int) (ooooOOO.Wja3o2vx62 - j));
            C2147HISPj7KHQ7 hISPj7KHQ7 = ooooOOO.eyd3OXAZgV;
            byteBuffer.put(hISPj7KHQ7.HISPj7KHQ7, ((int) (j - ooooOOO.HISPj7KHQ7)) + hISPj7KHQ7.Wja3o2vx62, min);
            i -= min;
            j += (long) min;
            if (j == ooooOOO.Wja3o2vx62) {
                ooooOOO = ooooOOO.DxDJysLV5r;
            }
        }
        return ooooOOO;
    }

    public static C2111OoooOOO R7N8DF4OVS(C2111OoooOOO ooooOOO, long j, byte[] bArr, int i) {
        while (j >= ooooOOO.Wja3o2vx62) {
            ooooOOO = ooooOOO.DxDJysLV5r;
        }
        int i2 = i;
        while (i2 > 0) {
            int min = Math.min(i2, (int) (ooooOOO.Wja3o2vx62 - j));
            C2147HISPj7KHQ7 hISPj7KHQ7 = ooooOOO.eyd3OXAZgV;
            System.arraycopy(hISPj7KHQ7.HISPj7KHQ7, ((int) (j - ooooOOO.HISPj7KHQ7)) + hISPj7KHQ7.Wja3o2vx62, bArr, i - i2, min);
            i2 -= min;
            j += (long) min;
            if (j == ooooOOO.Wja3o2vx62) {
                ooooOOO = ooooOOO.DxDJysLV5r;
            }
        }
        return ooooOOO;
    }

    public static C2111OoooOOO cWbN6pumKk(C2111OoooOOO ooooOOO, C1930R7N8DF4OVS r7n8df4ovs, C2113OoooOo0 ooooOo0, C1913OooOOOo oooOOOo) {
        C2111OoooOOO ooooOOO2;
        int i;
        C1930R7N8DF4OVS r7n8df4ovs2 = r7n8df4ovs;
        C2113OoooOo0 ooooOo02 = ooooOo0;
        C1913OooOOOo oooOOOo2 = oooOOOo;
        if (r7n8df4ovs2.eyd3OXAZgV(1073741824)) {
            long j = ooooOo02.Wja3o2vx62;
            oooOOOo2.OooOoOO(1);
            C2111OoooOOO R7N8DF4OVS = R7N8DF4OVS(ooooOOO, j, oooOOOo.DxDJysLV5r(), 1);
            long j2 = j + 1;
            byte b2 = oooOOOo.DxDJysLV5r()[0];
            boolean z = (b2 & 128) != 0;
            byte b3 = b2 & Byte.MAX_VALUE;
            C1926DxDJysLV5r dxDJysLV5r = r7n8df4ovs2.o0000OO;
            byte[] bArr = dxDJysLV5r.HISPj7KHQ7;
            if (bArr == null) {
                dxDJysLV5r.HISPj7KHQ7 = new byte[16];
            } else {
                Arrays.fill(bArr, (byte) 0);
            }
            ooooOOO2 = R7N8DF4OVS(R7N8DF4OVS, j2, dxDJysLV5r.HISPj7KHQ7, b3);
            long j3 = j2 + ((long) b3);
            if (z) {
                oooOOOo2.OooOoOO(2);
                ooooOOO2 = R7N8DF4OVS(ooooOOO2, j3, oooOOOo.DxDJysLV5r(), 2);
                j3 += 2;
                i = oooOOOo.OooOo();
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
                oooOOOo2.OooOoOO(i2);
                ooooOOO2 = R7N8DF4OVS(ooooOOO2, j3, oooOOOo.DxDJysLV5r(), i2);
                j3 += (long) i2;
                oooOOOo2.OooOooO(0);
                for (int i3 = 0; i3 < i; i3++) {
                    iArr2[i3] = oooOOOo.OooOo();
                    iArr4[i3] = oooOOOo.OooOo0O();
                }
            } else {
                iArr2[0] = 0;
                iArr4[0] = ooooOo02.HISPj7KHQ7 - ((int) (j3 - ooooOo02.Wja3o2vx62));
            }
            C2199Oooo oooo = ooooOo02.eyd3OXAZgV;
            int i4 = C1919OooOo0o.HISPj7KHQ7;
            dxDJysLV5r.eyd3OXAZgV(i, iArr2, iArr4, oooo.Wja3o2vx62, dxDJysLV5r.HISPj7KHQ7, oooo.HISPj7KHQ7, oooo.eyd3OXAZgV, oooo.DxDJysLV5r);
            long j4 = ooooOo02.Wja3o2vx62;
            int i5 = (int) (j3 - j4);
            ooooOo02.Wja3o2vx62 = j4 + ((long) i5);
            ooooOo02.HISPj7KHQ7 -= i5;
        } else {
            ooooOOO2 = ooooOOO;
        }
        if (r7n8df4ovs2.eyd3OXAZgV(268435456)) {
            oooOOOo2.OooOoOO(4);
            C2111OoooOOO R7N8DF4OVS2 = R7N8DF4OVS(ooooOOO2, ooooOo02.Wja3o2vx62, oooOOOo.DxDJysLV5r(), 4);
            int OooOo0O = oooOOOo.OooOo0O();
            ooooOo02.Wja3o2vx62 += 4;
            ooooOo02.HISPj7KHQ7 -= 4;
            r7n8df4ovs2.R7N8DF4OVS(OooOo0O);
            C2111OoooOOO BsUTWEAMAI = BsUTWEAMAI(R7N8DF4OVS2, ooooOo02.Wja3o2vx62, r7n8df4ovs2.o0000OOO, OooOo0O);
            ooooOo02.Wja3o2vx62 += (long) OooOo0O;
            int i6 = ooooOo02.HISPj7KHQ7 - OooOo0O;
            ooooOo02.HISPj7KHQ7 = i6;
            ByteBuffer byteBuffer = r7n8df4ovs2.o0000Oo;
            if (byteBuffer == null || byteBuffer.capacity() < i6) {
                r7n8df4ovs2.o0000Oo = ByteBuffer.allocate(i6);
            } else {
                r7n8df4ovs2.o0000Oo.clear();
            }
            return BsUTWEAMAI(BsUTWEAMAI, ooooOo02.Wja3o2vx62, r7n8df4ovs2.o0000Oo, ooooOo02.HISPj7KHQ7);
        }
        r7n8df4ovs2.R7N8DF4OVS(ooooOo02.HISPj7KHQ7);
        return BsUTWEAMAI(ooooOOO2, ooooOo02.Wja3o2vx62, r7n8df4ovs2.o0000OOO, ooooOo02.HISPj7KHQ7);
    }

    public final int DxDJysLV5r(int i) {
        C2111OoooOOO ooooOOO = this.writeAllocationNode;
        if (ooooOOO.eyd3OXAZgV == null) {
            C2147HISPj7KHQ7 HISPj7KHQ7 = ((C2163SJowARcXwM) this.allocator).HISPj7KHQ7();
            C2111OoooOOO ooooOOO2 = new C2111OoooOOO(this.writeAllocationNode.Wja3o2vx62, this.allocationLength);
            ooooOOO.eyd3OXAZgV = HISPj7KHQ7;
            ooooOOO.DxDJysLV5r = ooooOOO2;
        }
        return Math.min(i, (int) (this.writeAllocationNode.Wja3o2vx62 - this.totalBytesWritten));
    }

    public final void HISPj7KHQ7(long j) {
        C2111OoooOOO ooooOOO;
        if (j != -1) {
            while (true) {
                ooooOOO = this.firstAllocationNode;
                if (j < ooooOOO.Wja3o2vx62) {
                    break;
                }
                ((C2163SJowARcXwM) this.allocator).BsUTWEAMAI(ooooOOO.eyd3OXAZgV);
                C2111OoooOOO ooooOOO2 = this.firstAllocationNode;
                ooooOOO2.eyd3OXAZgV = null;
                C2111OoooOOO ooooOOO3 = ooooOOO2.DxDJysLV5r;
                ooooOOO2.DxDJysLV5r = null;
                this.firstAllocationNode = ooooOOO3;
            }
            if (this.readAllocationNode.HISPj7KHQ7 < ooooOOO.HISPj7KHQ7) {
                this.readAllocationNode = ooooOOO;
            }
        }
    }

    public final void OooO00o() {
        this.readAllocationNode = this.firstAllocationNode;
    }

    public final int OooO0O0(C1866OooO0Oo oooO0Oo, int i, boolean z) {
        int DxDJysLV5r = DxDJysLV5r(i);
        C2111OoooOOO ooooOOO = this.writeAllocationNode;
        C2147HISPj7KHQ7 hISPj7KHQ7 = ooooOOO.eyd3OXAZgV;
        int read = oooO0Oo.read(hISPj7KHQ7.HISPj7KHQ7, ((int) (this.totalBytesWritten - ooooOOO.HISPj7KHQ7)) + hISPj7KHQ7.Wja3o2vx62, DxDJysLV5r);
        if (read != -1) {
            long j = this.totalBytesWritten + ((long) read);
            this.totalBytesWritten = j;
            C2111OoooOOO ooooOOO2 = this.writeAllocationNode;
            if (j == ooooOOO2.Wja3o2vx62) {
                this.writeAllocationNode = ooooOOO2.DxDJysLV5r;
            }
            return read;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    public final void OooO0OO(int i, C1913OooOOOo oooOOOo) {
        while (i > 0) {
            int DxDJysLV5r = DxDJysLV5r(i);
            C2111OoooOOO ooooOOO = this.writeAllocationNode;
            C2147HISPj7KHQ7 hISPj7KHQ7 = ooooOOO.eyd3OXAZgV;
            oooOOOo.OooO00o(hISPj7KHQ7.HISPj7KHQ7, ((int) (this.totalBytesWritten - ooooOOO.HISPj7KHQ7)) + hISPj7KHQ7.Wja3o2vx62, DxDJysLV5r);
            i -= DxDJysLV5r;
            long j = this.totalBytesWritten + ((long) DxDJysLV5r);
            this.totalBytesWritten = j;
            C2111OoooOOO ooooOOO2 = this.writeAllocationNode;
            if (j == ooooOOO2.Wja3o2vx62) {
                this.writeAllocationNode = ooooOOO2.DxDJysLV5r;
            }
        }
    }

    public final void OyIbF7L6XB() {
        C2111OoooOOO ooooOOO = this.firstAllocationNode;
        if (ooooOOO.eyd3OXAZgV != null) {
            ((C2163SJowARcXwM) this.allocator).DxDJysLV5r(ooooOOO);
            ooooOOO.eyd3OXAZgV = null;
            ooooOOO.DxDJysLV5r = null;
        }
        C2111OoooOOO ooooOOO2 = this.firstAllocationNode;
        int i = this.allocationLength;
        C8253OooO0Oo.OooOOO0(ooooOOO2.eyd3OXAZgV == null);
        ooooOOO2.HISPj7KHQ7 = 0;
        ooooOOO2.Wja3o2vx62 = (long) i;
        C2111OoooOOO ooooOOO3 = this.firstAllocationNode;
        this.readAllocationNode = ooooOOO3;
        this.writeAllocationNode = ooooOOO3;
        this.totalBytesWritten = 0;
        ((C2163SJowARcXwM) this.allocator).SJowARcXwM();
    }

    public final void SJowARcXwM(C1930R7N8DF4OVS r7n8df4ovs, C2113OoooOo0 ooooOo0) {
        this.readAllocationNode = cWbN6pumKk(this.readAllocationNode, r7n8df4ovs, ooooOo0, this.scratch);
    }

    public final long Wja3o2vx62() {
        return this.totalBytesWritten;
    }

    public final void eyd3OXAZgV(C1930R7N8DF4OVS r7n8df4ovs, C2113OoooOo0 ooooOo0) {
        cWbN6pumKk(this.readAllocationNode, r7n8df4ovs, ooooOo0, this.scratch);
    }
}
