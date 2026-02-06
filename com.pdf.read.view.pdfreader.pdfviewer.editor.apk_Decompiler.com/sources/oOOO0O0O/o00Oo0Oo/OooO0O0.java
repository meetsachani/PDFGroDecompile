package oOOO0O0O.o00OO0OO;

import androidx.media3.common.Wja3o2vx62;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;
import oOOO0O0O.o00O0OoO.C2203Oooo0OO;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public abstract class OooO0O0 {
    private static final int STATE_END_OF_INPUT = 3;
    private static final int STATE_READ_HEADERS = 0;
    private static final int STATE_READ_PAYLOAD = 2;
    private static final int STATE_SKIP_HEADERS = 1;
    private long currentGranule;
    private C2186OooOOo extractorOutput;
    private boolean formatSet;
    private long lengthOfReadPacket;
    private final R7N8DF4OVS oggPacket = new R7N8DF4OVS();
    private SJowARcXwM oggSeeker;
    private long payloadStartPosition;
    private int sampleRate;
    private boolean seekMapSet;
    private OooO00o setupData = new Object();
    private int state;
    private long targetGranule;
    private C2210OoooO00 trackOutput;

    public abstract long BsUTWEAMAI(C1913OooOOOo oooOOOo);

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
            SJowARcXwM sJowARcXwM = this.oggSeeker;
            int i = C1919OooOo0o.HISPj7KHQ7;
            sJowARcXwM.startSeek(Wja3o2vx62);
            this.state = 2;
        }
    }

    public final int R7N8DF4OVS(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        C2187OooOOo0 oooOOo02 = oooOOo0;
        C8253OooO0Oo.OooOOOO(this.trackOutput);
        int i = C1919OooOo0o.HISPj7KHQ7;
        int i2 = this.state;
        if (i2 == 0) {
            while (this.oggPacket.DxDJysLV5r(oooOOo02)) {
                this.lengthOfReadPacket = oooOOo0.getPosition() - this.payloadStartPosition;
                if (cWbN6pumKk(this.oggPacket.eyd3OXAZgV(), this.payloadStartPosition, this.setupData)) {
                    this.payloadStartPosition = oooOOo0.getPosition();
                } else {
                    Wja3o2vx62 wja3o2vx62 = this.setupData.HISPj7KHQ7;
                    this.sampleRate = wja3o2vx62.OooOo00;
                    if (!this.formatSet) {
                        this.trackOutput.Wja3o2vx62(wja3o2vx62);
                        this.formatSet = true;
                    }
                    eyd3OXAZgV eyd3oxazgv = this.setupData.Wja3o2vx62;
                    if (eyd3oxazgv != null) {
                        this.oggSeeker = eyd3oxazgv;
                    } else if (oooOOo0.getLength() == -1) {
                        this.oggSeeker = new C1303OooOO0o(29);
                    } else {
                        cWbN6pumKk Wja3o2vx62 = this.oggPacket.Wja3o2vx62();
                        this.oggSeeker = new Wja3o2vx62(this, this.payloadStartPosition, oooOOo0.getLength(), (long) (Wja3o2vx62.DxDJysLV5r + Wja3o2vx62.BsUTWEAMAI), Wja3o2vx62.Wja3o2vx62, (Wja3o2vx62.HISPj7KHQ7 & 4) != 0);
                    }
                    this.state = 2;
                    this.oggPacket.R7N8DF4OVS();
                    return 0;
                }
            }
            this.state = 3;
            return -1;
        } else if (i2 == 1) {
            oooOOo02.skipFully((int) this.payloadStartPosition);
            this.state = 2;
            return 0;
        } else if (i2 == 2) {
            long OyIbF7L6XB = this.oggSeeker.OyIbF7L6XB(oooOOo02);
            if (OyIbF7L6XB >= 0) {
                oooo00o.HISPj7KHQ7 = OyIbF7L6XB;
                return 1;
            }
            if (OyIbF7L6XB < -1) {
                DxDJysLV5r(-(OyIbF7L6XB + 2));
            }
            if (!this.seekMapSet) {
                C2203Oooo0OO createSeekMap = this.oggSeeker.createSeekMap();
                C8253OooO0Oo.OooOOOO(createSeekMap);
                this.extractorOutput.SJowARcXwM(createSeekMap);
                this.seekMapSet = true;
            }
            if (this.lengthOfReadPacket > 0 || this.oggPacket.DxDJysLV5r(oooOOo02)) {
                this.lengthOfReadPacket = 0;
                C1913OooOOOo eyd3OXAZgV = this.oggPacket.eyd3OXAZgV();
                long BsUTWEAMAI = BsUTWEAMAI(eyd3OXAZgV);
                if (BsUTWEAMAI >= 0) {
                    long j = this.currentGranule;
                    if (j + BsUTWEAMAI >= this.targetGranule) {
                        long HISPj7KHQ7 = HISPj7KHQ7(j);
                        this.trackOutput.eyd3OXAZgV(eyd3OXAZgV, eyd3OXAZgV.R7N8DF4OVS(), 0);
                        this.trackOutput.HISPj7KHQ7(HISPj7KHQ7, 1, eyd3OXAZgV.R7N8DF4OVS(), 0, (C2199Oooo) null);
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

    /* JADX WARNING: type inference failed for: r5v2, types: [java.lang.Object, oOOO0O0O.o00OO0OO.OooO00o] */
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

    public abstract boolean cWbN6pumKk(C1913OooOOOo oooOOOo, long j, OooO00o oooO00o);

    public final void eyd3OXAZgV(C2186OooOOo oooOOo, C2210OoooO00 ooooO00) {
        this.extractorOutput = oooOOo;
        this.trackOutput = ooooO00;
        SJowARcXwM(true);
    }
}
