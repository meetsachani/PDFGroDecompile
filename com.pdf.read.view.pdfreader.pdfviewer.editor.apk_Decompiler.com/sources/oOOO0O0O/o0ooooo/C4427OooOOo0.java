package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;

/* renamed from: oOOO0O0O.o0OOoOo.OooOOo0  reason: case insensitive filesystem */
public final class C4427OooOOo0 implements C4444Oooo0O0 {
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
    private final C4641OooOoOO pesScratch = new C4641OooOoOO(new byte[10], 10);
    private boolean ptsFlag;
    private final C4411OooO00o reader;
    private boolean seenFirstDts;
    private int state = 0;
    private long timeUs;
    private C4649Oooo0OO timestampAdjuster;

    public C4427OooOOo0(C4411OooO00o oooO00o) {
        this.reader = oooO00o;
    }

    public final void HISPj7KHQ7(int i, C4643OooOoo0 oooOoo0) {
        int i2;
        int i3;
        int i4;
        int i5;
        C4643OooOoo0 oooOoo02 = oooOoo0;
        C3607eyd3OXAZgV.OooO0o0(this.timestampAdjuster);
        int i6 = -1;
        int i7 = 3;
        int i8 = 2;
        if ((i & 1) != 0) {
            int i9 = this.state;
            if (!(i9 == 0 || i9 == 1)) {
                if (i9 == 2) {
                    C4632OooOOOo.R7N8DF4OVS(TAG, "Unexpected start indicator reading extended header");
                } else if (i9 == 3) {
                    if (this.payloadSize != -1) {
                        C4632OooOOOo.R7N8DF4OVS(TAG, "Unexpected start indicator: expected " + this.payloadSize + " more bytes");
                    }
                    this.reader.packetFinished();
                } else {
                    throw new IllegalStateException();
                }
            }
            this.state = 1;
            this.bytesRead = 0;
        }
        int i10 = i;
        while (oooOoo0.HISPj7KHQ7() > 0) {
            int i11 = this.state;
            if (i11 == 0) {
                i2 = i8;
                int i12 = i7;
                i3 = i6;
                i4 = i12;
                oooOoo02.OooOoo0(oooOoo0.HISPj7KHQ7());
            } else if (i11 == 1) {
                i4 = i7;
                if (eyd3OXAZgV(oooOoo02, this.pesScratch.HISPj7KHQ7, 9)) {
                    this.pesScratch.OooO0OO(0);
                    int SJowARcXwM = this.pesScratch.SJowARcXwM(24);
                    if (SJowARcXwM != 1) {
                        C3038OoooO.OooOO0(SJowARcXwM, "Unexpected start code prefix: ", TAG);
                        this.payloadSize = -1;
                        i5 = 0;
                        i3 = -1;
                        i2 = 2;
                    } else {
                        this.pesScratch.OooO0o0(8);
                        int SJowARcXwM2 = this.pesScratch.SJowARcXwM(16);
                        this.pesScratch.OooO0o0(5);
                        this.dataAlignmentIndicator = this.pesScratch.cWbN6pumKk();
                        i2 = 2;
                        this.pesScratch.OooO0o0(2);
                        this.ptsFlag = this.pesScratch.cWbN6pumKk();
                        this.dtsFlag = this.pesScratch.cWbN6pumKk();
                        this.pesScratch.OooO0o0(6);
                        int SJowARcXwM3 = this.pesScratch.SJowARcXwM(8);
                        this.extendedHeaderLength = SJowARcXwM3;
                        if (SJowARcXwM2 == 0) {
                            this.payloadSize = -1;
                            i3 = -1;
                        } else {
                            int i13 = (SJowARcXwM2 - 3) - SJowARcXwM3;
                            this.payloadSize = i13;
                            if (i13 < 0) {
                                C4632OooOOOo.R7N8DF4OVS(TAG, "Found negative packet payload size: " + this.payloadSize);
                                i3 = -1;
                                this.payloadSize = -1;
                            } else {
                                i3 = -1;
                            }
                        }
                        i5 = 2;
                    }
                    this.state = i5;
                    this.bytesRead = 0;
                } else {
                    i3 = -1;
                    i2 = 2;
                }
            } else if (i11 == i8) {
                if (!eyd3OXAZgV(oooOoo02, this.pesScratch.HISPj7KHQ7, Math.min(10, this.extendedHeaderLength)) || !eyd3OXAZgV(oooOoo02, (byte[]) null, this.extendedHeaderLength)) {
                    i4 = i7;
                    i2 = i8;
                    i3 = -1;
                } else {
                    this.pesScratch.OooO0OO(0);
                    this.timeUs = C.TIME_UNSET;
                    int i14 = 4;
                    if (this.ptsFlag) {
                        this.pesScratch.OooO0o0(4);
                        this.pesScratch.OooO0o0(1);
                        long SJowARcXwM4 = ((long) (this.pesScratch.SJowARcXwM(15) << 15)) | (((long) this.pesScratch.SJowARcXwM(i7)) << 30);
                        this.pesScratch.OooO0o0(1);
                        long SJowARcXwM5 = SJowARcXwM4 | ((long) this.pesScratch.SJowARcXwM(15));
                        this.pesScratch.OooO0o0(1);
                        if (!this.seenFirstDts && this.dtsFlag) {
                            this.pesScratch.OooO0o0(4);
                            this.pesScratch.OooO0o0(1);
                            long SJowARcXwM6 = ((long) (this.pesScratch.SJowARcXwM(15) << 15)) | (((long) this.pesScratch.SJowARcXwM(i7)) << 30);
                            this.pesScratch.OooO0o0(1);
                            long SJowARcXwM7 = SJowARcXwM6 | ((long) this.pesScratch.SJowARcXwM(15));
                            this.pesScratch.OooO0o0(1);
                            this.timestampAdjuster.Wja3o2vx62(SJowARcXwM7);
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
                    i7 = 3;
                    i6 = -1;
                    i8 = 2;
                }
            } else if (i11 == i7) {
                int HISPj7KHQ7 = oooOoo0.HISPj7KHQ7();
                int i15 = this.payloadSize;
                int i16 = i15 == i6 ? 0 : HISPj7KHQ7 - i15;
                if (i16 > 0) {
                    HISPj7KHQ7 -= i16;
                    oooOoo02.OooOoO(oooOoo0.BsUTWEAMAI() + HISPj7KHQ7);
                }
                this.reader.HISPj7KHQ7(oooOoo02);
                int i17 = this.payloadSize;
                if (i17 != i6) {
                    int i18 = i17 - HISPj7KHQ7;
                    this.payloadSize = i18;
                    if (i18 == 0) {
                        this.reader.packetFinished();
                        this.state = 1;
                        this.bytesRead = 0;
                    }
                }
                i2 = i8;
                int i19 = i7;
                i3 = i6;
                i4 = i19;
            } else {
                throw new IllegalStateException();
            }
            i8 = i2;
            int i20 = i3;
            i7 = i4;
            i6 = i20;
        }
    }

    public final void Wja3o2vx62(C4649Oooo0OO oooo0OO, C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        this.timestampAdjuster = oooo0OO;
        this.reader.Wja3o2vx62(oooO0oo, oooo0);
    }

    public final boolean eyd3OXAZgV(C4643OooOoo0 oooOoo0, byte[] bArr, int i) {
        int min = Math.min(oooOoo0.HISPj7KHQ7(), i - this.bytesRead);
        if (min <= 0) {
            return true;
        }
        if (bArr == null) {
            oooOoo0.OooOoo0(min);
        } else {
            oooOoo0.OyIbF7L6XB(bArr, this.bytesRead, min);
        }
        int i2 = this.bytesRead + min;
        this.bytesRead = i2;
        return i2 == i;
    }

    public final void seek() {
        this.state = 0;
        this.bytesRead = 0;
        this.seenFirstDts = false;
        this.reader.seek();
    }
}
