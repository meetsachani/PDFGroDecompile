package oOOO0O0O.o00OOO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0OoO.C2168DxDJysLV5r;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.o00O0OoO.C2219eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class Wja3o2vx62 implements OooO0O0 {
    private static final int HEADER_SIZE = 128;
    private static final int STATE_FINDING_SYNC = 0;
    private static final int STATE_READING_HEADER = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private int bytesRead;
    private androidx.media3.common.Wja3o2vx62 format;
    private String formatId;
    private final OooOOOO headerScratchBits;
    private final C1913OooOOOo headerScratchBytes;
    private final String language;
    private boolean lastByteWas0B;
    private C2210OoooO00 output;
    private final int roleFlags;
    private long sampleDurationUs;
    private int sampleSize;
    private int state;
    private long timeUs;

    public Wja3o2vx62() {
        this((String) null, 0);
    }

    public final void BsUTWEAMAI(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        oooo0o.HISPj7KHQ7();
        this.formatId = oooo0o.Wja3o2vx62();
        this.output = oooOOo.track(oooo0o.eyd3OXAZgV(), 1);
    }

    public final void DxDJysLV5r(boolean z) {
    }

    public final void Wja3o2vx62(C1913OooOOOo oooOOOo) {
        C8253OooO0Oo.OooOOOO(this.output);
        while (oooOOOo.HISPj7KHQ7() > 0) {
            int i = this.state;
            boolean z = true;
            if (i == 0) {
                while (true) {
                    if (oooOOOo.HISPj7KHQ7() <= 0) {
                        break;
                    } else if (!this.lastByteWas0B) {
                        this.lastByteWas0B = oooOOOo.OooOOo() == 11;
                    } else {
                        int OooOOo = oooOOOo.OooOOo();
                        if (OooOOo == 119) {
                            this.lastByteWas0B = false;
                            this.state = 1;
                            this.headerScratchBytes.DxDJysLV5r()[0] = 11;
                            this.headerScratchBytes.DxDJysLV5r()[1] = 119;
                            this.bytesRead = 2;
                            break;
                        }
                        this.lastByteWas0B = OooOOo == 11;
                    }
                }
            } else if (i == 1) {
                byte[] DxDJysLV5r = this.headerScratchBytes.DxDJysLV5r();
                int min = Math.min(oooOOOo.HISPj7KHQ7(), 128 - this.bytesRead);
                oooOOOo.OooO00o(DxDJysLV5r, this.bytesRead, min);
                int i2 = this.bytesRead + min;
                this.bytesRead = i2;
                if (i2 == 128) {
                    this.headerScratchBits.OooO0o0(0);
                    C2219eyd3OXAZgV DxDJysLV5r2 = C2168DxDJysLV5r.DxDJysLV5r(this.headerScratchBits);
                    androidx.media3.common.Wja3o2vx62 wja3o2vx62 = this.format;
                    int i3 = DxDJysLV5r2.Wja3o2vx62;
                    int i4 = DxDJysLV5r2.eyd3OXAZgV;
                    String str = DxDJysLV5r2.HISPj7KHQ7;
                    if (wja3o2vx62 == null || i4 != wja3o2vx62.OooOOoo || i3 != wja3o2vx62.OooOo00 || !C1919OooOo0o.HISPj7KHQ7(str, wja3o2vx62.OooO0o0)) {
                        OooOO0O oooOO0O = new OooOO0O();
                        oooOO0O.OoooO0(this.formatId);
                        oooOO0O.OooooOo(str);
                        oooOO0O.OooOooo(i4);
                        oooOO0O.Oooooo0(i3);
                        oooOO0O.o000oOoO(this.language);
                        oooOO0O.OooooO0(this.roleFlags);
                        int i5 = DxDJysLV5r2.R7N8DF4OVS;
                        oooOO0O.OoooOoo(i5);
                        if (MimeTypes.AUDIO_AC3.equals(str)) {
                            oooOO0O.OooOooO(i5);
                        }
                        androidx.media3.common.Wja3o2vx62 wja3o2vx622 = new androidx.media3.common.Wja3o2vx62(oooOO0O);
                        this.format = wja3o2vx622;
                        this.output.Wja3o2vx62(wja3o2vx622);
                    }
                    this.sampleSize = DxDJysLV5r2.DxDJysLV5r;
                    this.sampleDurationUs = (((long) DxDJysLV5r2.BsUTWEAMAI) * 1000000) / ((long) this.format.OooOo00);
                    this.headerScratchBytes.OooOooO(0);
                    this.output.eyd3OXAZgV(this.headerScratchBytes, 128, 0);
                    this.state = 2;
                }
            } else if (i == 2) {
                int min2 = Math.min(oooOOOo.HISPj7KHQ7(), this.sampleSize - this.bytesRead);
                this.output.eyd3OXAZgV(oooOOOo, min2, 0);
                int i6 = this.bytesRead + min2;
                this.bytesRead = i6;
                if (i6 == this.sampleSize) {
                    if (this.timeUs == C.TIME_UNSET) {
                        z = false;
                    }
                    C8253OooO0Oo.OooOOO0(z);
                    this.output.HISPj7KHQ7(this.timeUs, 1, this.sampleSize, 0, (C2199Oooo) null);
                    this.timeUs += this.sampleDurationUs;
                    this.state = 0;
                }
            }
        }
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.timeUs = j;
    }

    public final void seek() {
        this.state = 0;
        this.bytesRead = 0;
        this.lastByteWas0B = false;
        this.timeUs = C.TIME_UNSET;
    }

    public Wja3o2vx62(String str, int i) {
        OooOOOO oooOOOO = new OooOOOO(new byte[128], 128);
        this.headerScratchBits = oooOOOO;
        this.headerScratchBytes = new C1913OooOOOo(oooOOOO.HISPj7KHQ7);
        this.state = 0;
        this.timeUs = C.TIME_UNSET;
        this.language = str;
        this.roleFlags = i;
    }
}
