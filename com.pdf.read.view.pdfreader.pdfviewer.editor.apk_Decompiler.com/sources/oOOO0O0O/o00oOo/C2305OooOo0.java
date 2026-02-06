package oOOO0O0O.o00OOO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00OOO.OooOo0  reason: case insensitive filesystem */
public final class C2305OooOo0 implements C2321Oooo0oO {
    private static final int HEADER_SIZE = 9;
    private static final int MAX_HEADER_EXTENSION_SIZE = 10;
    private static final int PES_SCRATCH_SIZE = 10;
    private static final int STATE_FINDING_HEADER = 0;
    private static final int STATE_READING_BODY = 3;
    private static final int STATE_READING_HEADER = 1;
    private static final int STATE_READING_HEADER_EXTENSION = 2;
    private static final String TAG = "PesReader";
    private int bytesRead;
    private boolean dataAlignmentIndicator;
    private boolean dtsFlag;
    private int extendedHeaderLength;
    private int payloadSize;
    private final OooOOOO pesScratch = new OooOOOO(new byte[10], 10);
    private boolean ptsFlag;
    private final OooO0O0 reader;
    private boolean seenFirstDts;
    private int state = 0;
    private long timeUs;
    private C1918OooOo0O timestampAdjuster;

    public C2305OooOo0(OooO0O0 oooO0O0) {
        this.reader = oooO0O0;
    }

    public final boolean DxDJysLV5r(C1913OooOOOo oooOOOo, byte[] bArr, int i) {
        int min = Math.min(oooOOOo.HISPj7KHQ7(), i - this.bytesRead);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            oooOOOo.OooOooo(min);
        } else {
            oooOOOo.OooO00o(bArr, this.bytesRead, min);
        }
        int i2 = this.bytesRead + min;
        this.bytesRead = i2;
        return i2 == i;
    }

    public final void HISPj7KHQ7(C1918OooOo0O oooOo0O, C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        this.timestampAdjuster = oooOo0O;
        this.reader.BsUTWEAMAI(oooOOo, oooo0o);
    }

    public final void Wja3o2vx62(int i, C1913OooOOOo oooOOOo) {
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        C1913OooOOOo oooOOOo2 = oooOOOo;
        C8253OooO0Oo.OooOOOO(this.timestampAdjuster);
        int i6 = -1;
        int i7 = 3;
        int i8 = 2;
        boolean z2 = false;
        if ((i & 1) != 0) {
            int i9 = this.state;
            if (!(i9 == 0 || i9 == 1)) {
                if (i9 == 2) {
                    OooO.R7N8DF4OVS(TAG, "Unexpected start indicator reading extended header");
                } else if (i9 == 3) {
                    if (this.payloadSize != -1) {
                        OooO.R7N8DF4OVS(TAG, "Unexpected start indicator: expected " + this.payloadSize + " more bytes");
                    }
                    this.reader.DxDJysLV5r(oooOOOo.R7N8DF4OVS() == 0);
                } else {
                    throw new IllegalStateException();
                }
            }
            this.state = 1;
            this.bytesRead = 0;
        }
        int i10 = i;
        while (oooOOOo.HISPj7KHQ7() > 0) {
            int i11 = this.state;
            if (i11 == 0) {
                i2 = i8;
                z = z2;
                int i12 = i7;
                i3 = i6;
                i4 = i12;
                oooOOOo2.OooOooo(oooOOOo.HISPj7KHQ7());
            } else if (i11 == 1) {
                i4 = i7;
                boolean z3 = z2;
                if (DxDJysLV5r(oooOOOo2, this.pesScratch.HISPj7KHQ7, 9)) {
                    this.pesScratch.OooO0o0(z3 ? 1 : 0);
                    int SJowARcXwM = this.pesScratch.SJowARcXwM(24);
                    if (SJowARcXwM != 1) {
                        C8900eyd3OXAZgV.OooO00o(SJowARcXwM, "Unexpected start code prefix: ", TAG);
                        this.payloadSize = -1;
                        i3 = -1;
                        i5 = 0;
                        i2 = 2;
                    } else {
                        this.pesScratch.OooO0oO(8);
                        int SJowARcXwM2 = this.pesScratch.SJowARcXwM(16);
                        this.pesScratch.OooO0oO(5);
                        this.dataAlignmentIndicator = this.pesScratch.cWbN6pumKk();
                        i2 = 2;
                        this.pesScratch.OooO0oO(2);
                        this.ptsFlag = this.pesScratch.cWbN6pumKk();
                        this.dtsFlag = this.pesScratch.cWbN6pumKk();
                        this.pesScratch.OooO0oO(6);
                        int SJowARcXwM3 = this.pesScratch.SJowARcXwM(8);
                        this.extendedHeaderLength = SJowARcXwM3;
                        if (SJowARcXwM2 == 0) {
                            this.payloadSize = -1;
                            i3 = -1;
                        } else {
                            int i13 = (SJowARcXwM2 - 3) - SJowARcXwM3;
                            this.payloadSize = i13;
                            if (i13 < 0) {
                                OooO.R7N8DF4OVS(TAG, "Found negative packet payload size: " + this.payloadSize);
                                i3 = -1;
                                this.payloadSize = -1;
                            } else {
                                i3 = -1;
                            }
                        }
                        i5 = 2;
                    }
                    this.state = i5;
                    z = false;
                    this.bytesRead = 0;
                } else {
                    z = z3;
                    i3 = -1;
                    i2 = 2;
                }
            } else if (i11 == i8) {
                if (!DxDJysLV5r(oooOOOo2, this.pesScratch.HISPj7KHQ7, Math.min(10, this.extendedHeaderLength)) || !DxDJysLV5r(oooOOOo2, (byte[]) null, this.extendedHeaderLength)) {
                    i4 = i7;
                    i2 = i8;
                    z = z2;
                    i3 = -1;
                } else {
                    this.pesScratch.OooO0o0(z2 ? 1 : 0);
                    this.timeUs = C.TIME_UNSET;
                    int i14 = 4;
                    if (this.ptsFlag) {
                        this.pesScratch.OooO0oO(4);
                        this.pesScratch.OooO0oO(1);
                        long SJowARcXwM4 = ((long) (this.pesScratch.SJowARcXwM(15) << 15)) | (((long) this.pesScratch.SJowARcXwM(i7)) << 30);
                        this.pesScratch.OooO0oO(1);
                        long SJowARcXwM5 = SJowARcXwM4 | ((long) this.pesScratch.SJowARcXwM(15));
                        this.pesScratch.OooO0oO(1);
                        if (!this.seenFirstDts && this.dtsFlag) {
                            this.pesScratch.OooO0oO(4);
                            this.pesScratch.OooO0oO(1);
                            long SJowARcXwM6 = (long) (this.pesScratch.SJowARcXwM(15) << 15);
                            this.pesScratch.OooO0oO(1);
                            this.pesScratch.OooO0oO(1);
                            this.timestampAdjuster.Wja3o2vx62(SJowARcXwM6 | (((long) this.pesScratch.SJowARcXwM(i7)) << 30) | ((long) this.pesScratch.SJowARcXwM(15)));
                            this.seenFirstDts = true;
                        }
                        this.timeUs = this.timestampAdjuster.Wja3o2vx62(SJowARcXwM5);
                    }
                    if (!this.dataAlignmentIndicator) {
                        i14 = 0;
                    }
                    i10 |= i14;
                    this.reader.eyd3OXAZgV(i10, this.timeUs);
                    this.state = 3;
                    this.bytesRead = 0;
                    z2 = false;
                    i8 = 2;
                    i7 = 3;
                    i6 = -1;
                }
            } else if (i11 == i7) {
                int HISPj7KHQ7 = oooOOOo.HISPj7KHQ7();
                int i15 = this.payloadSize;
                int i16 = i15 == i6 ? z2 : HISPj7KHQ7 - i15;
                if (i16 > 0) {
                    HISPj7KHQ7 -= i16;
                    oooOOOo2.OooOoo(oooOOOo.BsUTWEAMAI() + HISPj7KHQ7);
                }
                this.reader.Wja3o2vx62(oooOOOo2);
                int i17 = this.payloadSize;
                if (i17 != i6) {
                    int i18 = i17 - HISPj7KHQ7;
                    this.payloadSize = i18;
                    if (i18 == 0) {
                        this.reader.DxDJysLV5r(z2);
                        this.state = 1;
                        this.bytesRead = z2;
                    }
                }
                i2 = i8;
                z = z2;
                int i19 = i7;
                i3 = i6;
                i4 = i19;
            } else {
                throw new IllegalStateException();
            }
            z2 = z;
            i8 = i2;
            int i20 = i3;
            i7 = i4;
            i6 = i20;
        }
    }

    public final boolean eyd3OXAZgV(boolean z) {
        return this.state == 3 && this.payloadSize == -1 && (!z || !(this.reader instanceof C2296OooO0Oo));
    }

    public final void seek() {
        this.state = 0;
        this.bytesRead = 0;
        this.seenFirstDts = false;
        this.reader.seek();
    }
}
