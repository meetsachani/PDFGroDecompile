package oOOO0O0O.oO0oooOO;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOOOO  reason: case insensitive filesystem */
public final class C8782OooOOOO implements Oooo000 {
    @NotNull
    private final CRC32 crc = new CRC32();
    @NotNull
    private final Inflater inflater;
    @NotNull
    private final C8783OooOOOo inflaterSource;
    private byte section;
    @NotNull
    private final C8794OooOoOO source;

    public C8782OooOOOO(Oooo000 oooo000) {
        C8255OooO0o0.OooOOO0(oooo000, "source");
        C8794OooOoOO oooOoOO = new C8794OooOoOO(oooo000);
        this.source = oooOoOO;
        Inflater inflater2 = new Inflater(true);
        this.inflater = inflater2;
        this.inflaterSource = new C8783OooOOOo(oooOoOO, inflater2);
    }

    public static void Wja3o2vx62(int i, int i2, String str) {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3)));
        }
    }

    public final void close() {
        this.inflaterSource.close();
    }

    public final void eyd3OXAZgV(long j, C8803OyIbF7L6XB oyIbF7L6XB, long j2) {
        C8796OooOoo0 oooOoo0 = oyIbF7L6XB.o0000OO0;
        C8255OooO0o0.OooOO0(oooOoo0);
        while (true) {
            int i = oooOoo0.eyd3OXAZgV;
            int i2 = oooOoo0.Wja3o2vx62;
            if (j < ((long) (i - i2))) {
                break;
            }
            j -= (long) (i - i2);
            oooOoo0 = oooOoo0.R7N8DF4OVS;
            C8255OooO0o0.OooOO0(oooOoo0);
        }
        while (j2 > 0) {
            int i3 = (int) (((long) oooOoo0.Wja3o2vx62) + j);
            int min = (int) Math.min((long) (oooOoo0.eyd3OXAZgV - i3), j2);
            this.crc.update(oooOoo0.HISPj7KHQ7, i3, min);
            j2 -= (long) min;
            oooOoo0 = oooOoo0.R7N8DF4OVS;
            C8255OooO0o0.OooOO0(oooOoo0);
            j = 0;
        }
    }

    public final long read(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        long j2;
        C8803OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
        long j3 = j;
        C8255OooO0o0.OooOOO0(oyIbF7L6XB2, "sink");
        int i = (j3 > 0 ? 1 : (j3 == 0 ? 0 : -1));
        if (i < 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j3, "byteCount < 0: ").toString());
        } else if (i == 0) {
            return 0;
        } else {
            if (this.section == 0) {
                this.source.OoooO0(10);
                byte OooO0O0 = this.source.o0000OO.OooO0O0(3);
                boolean z = ((OooO0O0 >> 1) & 1) == 1;
                if (z) {
                    eyd3OXAZgV(0, this.source.o0000OO, 10);
                }
                Wja3o2vx62(8075, this.source.readShort(), "ID1ID2");
                this.source.skip(8);
                if (((OooO0O0 >> 2) & 1) == 1) {
                    this.source.OoooO0(2);
                    if (z) {
                        eyd3OXAZgV(0, this.source.o0000OO, 2);
                    }
                    long OooOo0o = (long) (this.source.o0000OO.OooOo0o() & 65535);
                    this.source.OoooO0(OooOo0o);
                    if (z) {
                        j2 = OooOo0o;
                        eyd3OXAZgV(0, this.source.o0000OO, OooOo0o);
                    } else {
                        j2 = OooOo0o;
                    }
                    this.source.skip(j2);
                }
                if (((OooO0O0 >> 3) & 1) == 1) {
                    long Wja3o2vx62 = this.source.Wja3o2vx62((byte) 0, 0, Long.MAX_VALUE);
                    if (Wja3o2vx62 != -1) {
                        if (z) {
                            eyd3OXAZgV(0, this.source.o0000OO, Wja3o2vx62 + 1);
                        }
                        this.source.skip(Wja3o2vx62 + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (((OooO0O0 >> 4) & 1) == 1) {
                    long Wja3o2vx622 = this.source.Wja3o2vx62((byte) 0, 0, Long.MAX_VALUE);
                    if (Wja3o2vx622 != -1) {
                        if (z) {
                            eyd3OXAZgV(0, this.source.o0000OO, Wja3o2vx622 + 1);
                        }
                        this.source.skip(Wja3o2vx622 + 1);
                    } else {
                        throw new EOFException();
                    }
                }
                if (z) {
                    Wja3o2vx62(this.source.eyd3OXAZgV(), (short) ((int) this.crc.getValue()), "FHCRC");
                    this.crc.reset();
                }
                this.section = 1;
            }
            if (this.section == 1) {
                long o000oOoO = oyIbF7L6XB.o000oOoO();
                long read = this.inflaterSource.read(oyIbF7L6XB2, j3);
                if (read != -1) {
                    eyd3OXAZgV(o000oOoO, oyIbF7L6XB, read);
                    return read;
                }
                this.section = 2;
            }
            if (this.section == 2) {
                Wja3o2vx62(this.source.oo0o0Oo(), (int) this.crc.getValue(), "CRC");
                Wja3o2vx62(this.source.oo0o0Oo(), (int) this.inflater.getBytesWritten(), "ISIZE");
                this.section = 3;
                if (!this.source.Oooooo0()) {
                    throw new IOException("gzip finished without exhausting source");
                }
            }
            return -1;
        }
    }

    public final Oooo0 timeout() {
        return this.source.o0000OO0.timeout();
    }
}
