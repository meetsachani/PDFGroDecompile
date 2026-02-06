package oOOO0O0O.o00OOO;

import androidx.media3.common.Wja3o2vx62;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2198OooOooo;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class OooOOOO implements OooO0O0 {
    private static final int HEADER_SIZE = 4;
    private static final int STATE_FINDING_HEADER = 0;
    private static final int STATE_READING_FRAME = 2;
    private static final int STATE_READING_HEADER = 1;
    private String formatId;
    private int frameBytesRead;
    private long frameDurationUs;
    private int frameSize;
    private boolean hasOutputFormat;
    private final C2198OooOooo header;
    private final C1913OooOOOo headerScratch;
    private final String language;
    private boolean lastByteWasFF;
    private C2210OoooO00 output;
    private final int roleFlags;
    private int state = 0;
    private long timeUs;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.o00O0OoO.OooOooo] */
    public OooOOOO(String str, int i) {
        C1913OooOOOo oooOOOo = new C1913OooOOOo(4);
        this.headerScratch = oooOOOo;
        oooOOOo.DxDJysLV5r()[0] = -1;
        this.header = new Object();
        this.timeUs = C.TIME_UNSET;
        this.language = str;
        this.roleFlags = i;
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
                byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
                int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
                int R7N8DF4OVS = oooOOOo.R7N8DF4OVS();
                while (true) {
                    if (BsUTWEAMAI >= R7N8DF4OVS) {
                        oooOOOo.OooOooO(R7N8DF4OVS);
                        break;
                    }
                    byte b2 = DxDJysLV5r[BsUTWEAMAI];
                    boolean z2 = (b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 255;
                    boolean z3 = this.lastByteWasFF && (b2 & 224) == 224;
                    this.lastByteWasFF = z2;
                    if (z3) {
                        oooOOOo.OooOooO(BsUTWEAMAI + 1);
                        this.lastByteWasFF = false;
                        this.headerScratch.DxDJysLV5r()[1] = DxDJysLV5r[BsUTWEAMAI];
                        this.frameBytesRead = 2;
                        this.state = 1;
                        break;
                    }
                    BsUTWEAMAI++;
                }
            } else if (i == 1) {
                int min = Math.min(oooOOOo.HISPj7KHQ7(), 4 - this.frameBytesRead);
                oooOOOo.OooO00o(this.headerScratch.DxDJysLV5r(), this.frameBytesRead, min);
                int i2 = this.frameBytesRead + min;
                this.frameBytesRead = i2;
                if (i2 >= 4) {
                    this.headerScratch.OooOooO(0);
                    if (!this.header.HISPj7KHQ7(this.headerScratch.OooO0OO())) {
                        this.frameBytesRead = 0;
                        this.state = 1;
                    } else {
                        C2198OooOooo oooOooo = this.header;
                        this.frameSize = oooOooo.eyd3OXAZgV;
                        if (!this.hasOutputFormat) {
                            this.frameDurationUs = (((long) oooOooo.cWbN6pumKk) * 1000000) / ((long) oooOooo.DxDJysLV5r);
                            OooOO0O oooOO0O = new OooOO0O();
                            oooOO0O.OoooO0(this.formatId);
                            oooOO0O.OooooOo(this.header.Wja3o2vx62);
                            oooOO0O.OoooOOO(4096);
                            oooOO0O.OooOooo(this.header.BsUTWEAMAI);
                            oooOO0O.Oooooo0(this.header.DxDJysLV5r);
                            oooOO0O.o000oOoO(this.language);
                            oooOO0O.OooooO0(this.roleFlags);
                            this.output.Wja3o2vx62(new Wja3o2vx62(oooOO0O));
                            this.hasOutputFormat = true;
                        }
                        this.headerScratch.OooOooO(0);
                        this.output.eyd3OXAZgV(this.headerScratch, 4, 0);
                        this.state = 2;
                    }
                }
            } else if (i == 2) {
                int min2 = Math.min(oooOOOo.HISPj7KHQ7(), this.frameSize - this.frameBytesRead);
                this.output.eyd3OXAZgV(oooOOOo, min2, 0);
                int i3 = this.frameBytesRead + min2;
                this.frameBytesRead = i3;
                if (i3 >= this.frameSize) {
                    if (this.timeUs == C.TIME_UNSET) {
                        z = false;
                    }
                    C8253OooO0Oo.OooOOO0(z);
                    this.output.HISPj7KHQ7(this.timeUs, 1, this.frameSize, 0, (C2199Oooo) null);
                    this.timeUs += this.frameDurationUs;
                    this.frameBytesRead = 0;
                    this.state = 0;
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.timeUs = j;
    }

    public final void seek() {
        this.state = 0;
        this.frameBytesRead = 0;
        this.lastByteWasFF = false;
        this.timeUs = C.TIME_UNSET;
    }
}
