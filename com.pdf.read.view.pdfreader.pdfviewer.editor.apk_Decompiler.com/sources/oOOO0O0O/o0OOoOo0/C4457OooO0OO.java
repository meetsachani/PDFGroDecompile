package oOOO0O0O.o0OOoOo0;

import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4329OooOOoo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4333OooOo0O;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOo0.OooO0OO  reason: case insensitive filesystem */
public abstract class C4457OooO0OO {
    private static final int STATE_END_OF_INPUT = 3;
    private static final int STATE_READ_HEADERS = 0;
    private static final int STATE_READ_PAYLOAD = 2;
    private static final int STATE_SKIP_HEADERS = 1;
    private long currentGranule;
    private C4319OooO0oo extractorOutput;
    private boolean formatSet;
    private long lengthOfReadPacket;
    private final C4461R7N8DF4OVS oggPacket = new C4461R7N8DF4OVS();
    private C4462SJowARcXwM oggSeeker;
    private long payloadStartPosition;
    private int sampleRate;
    private boolean seekMapSet;
    private C4455OooO00o setupData = new Object();
    private int state;
    private long targetGranule;
    private C4336OooOoO0 trackOutput;

    public abstract long BsUTWEAMAI(C4643OooOoo0 oooOoo0);

    public void DxDJysLV5r(long j) {
        this.currentGranule = j;
    }

    public final long HISPj7KHQ7(long j) {
        return (j * 1000000) / ((long) this.sampleRate);
    }

    public final void OyIbF7L6XB(long j, long j2) {
        this.oggPacket.BsUTWEAMAI();
        if (j == 0) {
            SJowARcXwM(!this.seekMapSet);
        } else if (this.state != 0) {
            long Wja3o2vx62 = Wja3o2vx62(j2);
            this.targetGranule = Wja3o2vx62;
            C4462SJowARcXwM sJowARcXwM = this.oggSeeker;
            int i = C4650Oooo0o0.HISPj7KHQ7;
            sJowARcXwM.startSeek(Wja3o2vx62);
            this.state = 2;
        }
    }

    public final int R7N8DF4OVS(C4318OooO0oO oooO0oO, C4329OooOOoo oooOOoo) {
        C4318OooO0oO oooO0oO2 = oooO0oO;
        C3607eyd3OXAZgV.OooO0o0(this.trackOutput);
        int i = C4650Oooo0o0.HISPj7KHQ7;
        int i2 = this.state;
        if (i2 == 0) {
            while (this.oggPacket.DxDJysLV5r(oooO0oO2)) {
                this.lengthOfReadPacket = oooO0oO.getPosition() - this.payloadStartPosition;
                if (cWbN6pumKk(this.oggPacket.eyd3OXAZgV(), this.payloadStartPosition, this.setupData)) {
                    this.payloadStartPosition = oooO0oO.getPosition();
                } else {
                    Oooo000 oooo000 = this.setupData.HISPj7KHQ7;
                    this.sampleRate = oooo000.o000O0;
                    if (!this.formatSet) {
                        this.trackOutput.Wja3o2vx62(oooo000);
                        this.formatSet = true;
                    }
                    C4465eyd3OXAZgV eyd3oxazgv = this.setupData.Wja3o2vx62;
                    if (eyd3oxazgv != null) {
                        this.oggSeeker = eyd3oxazgv;
                    } else if (oooO0oO.getLength() == -1) {
                        this.oggSeeker = new C4456OooO0O0(0);
                    } else {
                        C4464cWbN6pumKk Wja3o2vx62 = this.oggPacket.Wja3o2vx62();
                        this.oggSeeker = new C4463Wja3o2vx62(this, this.payloadStartPosition, oooO0oO.getLength(), (long) (Wja3o2vx62.DxDJysLV5r + Wja3o2vx62.BsUTWEAMAI), Wja3o2vx62.Wja3o2vx62, (Wja3o2vx62.HISPj7KHQ7 & 4) != 0);
                    }
                    this.state = 2;
                    this.oggPacket.R7N8DF4OVS();
                    return 0;
                }
            }
            this.state = 3;
            return -1;
        } else if (i2 == 1) {
            oooO0oO2.skipFully((int) this.payloadStartPosition);
            this.state = 2;
            return 0;
        } else if (i2 == 2) {
            long SJowARcXwM = this.oggSeeker.SJowARcXwM(oooO0oO2);
            if (SJowARcXwM >= 0) {
                oooOOoo.HISPj7KHQ7 = SJowARcXwM;
                return 1;
            }
            if (SJowARcXwM < -1) {
                DxDJysLV5r(-(SJowARcXwM + 2));
            }
            if (!this.seekMapSet) {
                C4333OooOo0O createSeekMap = this.oggSeeker.createSeekMap();
                C3607eyd3OXAZgV.OooO0o0(createSeekMap);
                this.extractorOutput.BsUTWEAMAI(createSeekMap);
                this.seekMapSet = true;
            }
            if (this.lengthOfReadPacket > 0 || this.oggPacket.DxDJysLV5r(oooO0oO2)) {
                this.lengthOfReadPacket = 0;
                C4643OooOoo0 eyd3OXAZgV = this.oggPacket.eyd3OXAZgV();
                long BsUTWEAMAI = BsUTWEAMAI(eyd3OXAZgV);
                if (BsUTWEAMAI >= 0) {
                    long j = this.currentGranule;
                    if (j + BsUTWEAMAI >= this.targetGranule) {
                        long HISPj7KHQ7 = HISPj7KHQ7(j);
                        this.trackOutput.DxDJysLV5r(eyd3OXAZgV.R7N8DF4OVS(), eyd3OXAZgV);
                        this.trackOutput.HISPj7KHQ7(HISPj7KHQ7, 1, eyd3OXAZgV.R7N8DF4OVS(), 0, (C4330OooOo) null);
                        this.targetGranule = -1;
                    }
                }
                this.currentGranule += BsUTWEAMAI;
                return 0;
            }
            this.state = 3;
            return -1;
        } else if (i2 == 3) {
            return -1;
        } else {
            throw new IllegalStateException();
        }
    }

    /* JADX WARNING: type inference failed for: r5v2, types: [oOOO0O0O.o0OOoOo0.OooO00o, java.lang.Object] */
    public void SJowARcXwM(boolean z) {
        if (z) {
            this.setupData = new Object();
            this.payloadStartPosition = 0;
            this.state = 0;
        } else {
            this.state = 1;
        }
        this.targetGranule = -1;
        this.currentGranule = 0;
    }

    public final long Wja3o2vx62(long j) {
        return (((long) this.sampleRate) * j) / 1000000;
    }

    public abstract boolean cWbN6pumKk(C4643OooOoo0 oooOoo0, long j, C4455OooO00o oooO00o);

    public final void eyd3OXAZgV(C4319OooO0oo oooO0oo, C4336OooOoO0 oooOoO0) {
        this.extractorOutput = oooO0oo;
        this.trackOutput = oooOoO0;
        SJowARcXwM(true);
    }
}
