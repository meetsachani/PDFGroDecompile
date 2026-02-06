package oOOO0O0O.oO0oooOO;

import java.io.Closeable;
import java.util.Arrays;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oooOO.SJowARcXwM  reason: case insensitive filesystem */
public final class C8805SJowARcXwM implements Closeable {
    public boolean o0000OO;
    public C8803OyIbF7L6XB o0000OO0;
    public long o0000OOO = -1;
    public byte[] o0000OOo;
    public int o0000Oo = -1;
    public int o0000Oo0 = -1;
    @Nullable
    private C8796OooOoo0 segment;

    public final void Wja3o2vx62(long j) {
        long j2 = j;
        C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        if (oyIbF7L6XB == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        } else if (this.o0000OO) {
            long o000oOoO = oyIbF7L6XB.o000oOoO();
            int i = (j2 > o000oOoO ? 1 : (j2 == o000oOoO ? 0 : -1));
            if (i <= 0) {
                if (j2 >= 0) {
                    long j3 = o000oOoO - j2;
                    while (true) {
                        if (j3 <= 0) {
                            break;
                        }
                        C8796OooOoo0 oooOoo0 = oyIbF7L6XB.o0000OO0;
                        C8255OooO0o0.OooOO0(oooOoo0);
                        C8796OooOoo0 oooOoo02 = oooOoo0.cWbN6pumKk;
                        C8255OooO0o0.OooOO0(oooOoo02);
                        int i2 = oooOoo02.eyd3OXAZgV;
                        long j4 = (long) (i2 - oooOoo02.Wja3o2vx62);
                        if (j4 > j3) {
                            oooOoo02.eyd3OXAZgV = i2 - ((int) j3);
                            break;
                        }
                        oyIbF7L6XB.o0000OO0 = oooOoo02.HISPj7KHQ7();
                        C8795OooOoo.HISPj7KHQ7(oooOoo02);
                        j3 -= j4;
                    }
                    this.segment = null;
                    this.o0000OOO = j2;
                    this.o0000OOo = null;
                    this.o0000Oo0 = -1;
                    this.o0000Oo = -1;
                } else {
                    throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j2, "newSize < 0: ").toString());
                }
            } else if (i > 0) {
                long j5 = j2 - o000oOoO;
                int i3 = 1;
                boolean z = true;
                for (long j6 = 0; j5 > j6; j6 = 0) {
                    C8796OooOoo0 o0OOO0o = oyIbF7L6XB.o0OOO0o(i3);
                    int min = (int) Math.min(j5, (long) (8192 - o0OOO0o.eyd3OXAZgV));
                    int i4 = o0OOO0o.eyd3OXAZgV + min;
                    o0OOO0o.eyd3OXAZgV = i4;
                    j5 -= (long) min;
                    if (z) {
                        this.segment = o0OOO0o;
                        this.o0000OOO = o000oOoO;
                        this.o0000OOo = o0OOO0o.HISPj7KHQ7;
                        this.o0000Oo0 = i4 - min;
                        this.o0000Oo = i4;
                        z = false;
                    }
                    i3 = 1;
                }
            }
            oyIbF7L6XB.OoooO00(j2);
        } else {
            throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString());
        }
    }

    public final void close() {
        if (this.o0000OO0 != null) {
            this.o0000OO0 = null;
            this.segment = null;
            this.o0000OOO = -1;
            this.o0000OOo = null;
            this.o0000Oo0 = -1;
            this.o0000Oo = -1;
            return;
        }
        throw new IllegalStateException("not attached to a buffer".toString());
    }

    public final int eyd3OXAZgV(long j) {
        long j2 = j;
        C8803OyIbF7L6XB oyIbF7L6XB = this.o0000OO0;
        if (oyIbF7L6XB != null) {
            int i = (j2 > -1 ? 1 : (j2 == -1 ? 0 : -1));
            if (i < 0 || j2 > oyIbF7L6XB.o000oOoO()) {
                StringBuilder OooOO0o = C0810OooO0o.OooOO0o("offset=", " > size=", j2);
                OooOO0o.append(oyIbF7L6XB.o000oOoO());
                throw new ArrayIndexOutOfBoundsException(OooOO0o.toString());
            } else if (i == 0 || j2 == oyIbF7L6XB.o000oOoO()) {
                this.segment = null;
                this.o0000OOO = j2;
                this.o0000OOo = null;
                this.o0000Oo0 = -1;
                this.o0000Oo = -1;
                return -1;
            } else {
                long o000oOoO = oyIbF7L6XB.o000oOoO();
                C8796OooOoo0 oooOoo0 = oyIbF7L6XB.o0000OO0;
                C8796OooOoo0 oooOoo02 = this.segment;
                long j3 = 0;
                if (oooOoo02 != null) {
                    long j4 = this.o0000OOO - ((long) (this.o0000Oo0 - oooOoo02.Wja3o2vx62));
                    if (j4 > j2) {
                        o000oOoO = j4;
                        C8796OooOoo0 oooOoo03 = oooOoo02;
                        oooOoo02 = oooOoo0;
                        oooOoo0 = oooOoo03;
                    } else {
                        j3 = j4;
                    }
                } else {
                    oooOoo02 = oooOoo0;
                }
                if (o000oOoO - j2 > j2 - j3) {
                    while (true) {
                        C8255OooO0o0.OooOO0(oooOoo02);
                        long j5 = ((long) (oooOoo02.eyd3OXAZgV - oooOoo02.Wja3o2vx62)) + j3;
                        if (j2 < j5) {
                            break;
                        }
                        oooOoo02 = oooOoo02.R7N8DF4OVS;
                        j3 = j5;
                    }
                } else {
                    while (o000oOoO > j2) {
                        C8255OooO0o0.OooOO0(oooOoo0);
                        oooOoo0 = oooOoo0.cWbN6pumKk;
                        C8255OooO0o0.OooOO0(oooOoo0);
                        o000oOoO -= (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                    }
                    j3 = o000oOoO;
                    oooOoo02 = oooOoo0;
                }
                if (this.o0000OO) {
                    C8255OooO0o0.OooOO0(oooOoo02);
                    if (oooOoo02.DxDJysLV5r) {
                        byte[] bArr = oooOoo02.HISPj7KHQ7;
                        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
                        C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, size)");
                        C8796OooOoo0 oooOoo04 = new C8796OooOoo0(copyOf, oooOoo02.Wja3o2vx62, oooOoo02.eyd3OXAZgV, false, true);
                        if (oyIbF7L6XB.o0000OO0 == oooOoo02) {
                            oyIbF7L6XB.o0000OO0 = oooOoo04;
                        }
                        oooOoo02.Wja3o2vx62(oooOoo04);
                        C8796OooOoo0 oooOoo05 = oooOoo04.cWbN6pumKk;
                        C8255OooO0o0.OooOO0(oooOoo05);
                        oooOoo05.HISPj7KHQ7();
                        oooOoo02 = oooOoo04;
                    }
                }
                this.segment = oooOoo02;
                this.o0000OOO = j2;
                C8255OooO0o0.OooOO0(oooOoo02);
                this.o0000OOo = oooOoo02.HISPj7KHQ7;
                int i2 = oooOoo02.Wja3o2vx62 + ((int) (j2 - j3));
                this.o0000Oo0 = i2;
                int i3 = oooOoo02.eyd3OXAZgV;
                this.o0000Oo = i3;
                return i3 - i2;
            }
        } else {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
    }
}
