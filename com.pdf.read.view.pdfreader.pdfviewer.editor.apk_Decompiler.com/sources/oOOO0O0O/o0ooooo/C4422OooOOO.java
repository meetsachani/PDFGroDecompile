package oOOO0O0O.o0OOoOo;

import androidx.annotation.Nullable;
import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0Oo.C4256Oooo0OO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo.OooOOO  reason: case insensitive filesystem */
public final class C4422OooOOO implements C4411OooO00o {
    private static final int HEADER_SIZE = 4;
    private static final int STATE_FINDING_HEADER = 0;
    private static final int STATE_READING_FRAME = 2;
    private static final int STATE_READING_HEADER = 1;
    private String formatId;
    private int frameBytesRead;
    private long frameDurationUs;
    private int frameSize;
    private boolean hasOutputFormat;
    private final C4256Oooo0OO header;
    private final C4643OooOoo0 headerScratch;
    @Nullable
    private final String language;
    private boolean lastByteWasFF;
    private C4336OooOoO0 output;
    private int state = 0;
    private long timeUs;

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.o0OOo0Oo.Oooo0OO] */
    public C4422OooOOO(String str) {
        C4643OooOoo0 oooOoo0 = new C4643OooOoo0(4);
        this.headerScratch = oooOoo0;
        oooOoo0.DxDJysLV5r()[0] = -1;
        this.header = new Object();
        this.timeUs = C.TIME_UNSET;
        this.language = str;
    }

    public final void HISPj7KHQ7(C4643OooOoo0 oooOoo0) {
        C3607eyd3OXAZgV.OooO0o0(this.output);
        while (oooOoo0.HISPj7KHQ7() > 0) {
            int i = this.state;
            if (i == 0) {
                byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
                int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
                int R7N8DF4OVS = oooOoo0.R7N8DF4OVS();
                while (true) {
                    if (BsUTWEAMAI >= R7N8DF4OVS) {
                        oooOoo0.OooOoOO(R7N8DF4OVS);
                        break;
                    }
                    byte b2 = DxDJysLV5r[BsUTWEAMAI];
                    boolean z = (b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) == 255;
                    boolean z2 = this.lastByteWasFF && (b2 & 224) == 224;
                    this.lastByteWasFF = z;
                    if (z2) {
                        oooOoo0.OooOoOO(BsUTWEAMAI + 1);
                        this.lastByteWasFF = false;
                        this.headerScratch.DxDJysLV5r()[1] = DxDJysLV5r[BsUTWEAMAI];
                        this.frameBytesRead = 2;
                        this.state = 1;
                        break;
                    }
                    BsUTWEAMAI++;
                }
            } else if (i == 1) {
                int min = Math.min(oooOoo0.HISPj7KHQ7(), 4 - this.frameBytesRead);
                oooOoo0.OyIbF7L6XB(this.headerScratch.DxDJysLV5r(), this.frameBytesRead, min);
                int i2 = this.frameBytesRead + min;
                this.frameBytesRead = i2;
                if (i2 >= 4) {
                    this.headerScratch.OooOoOO(0);
                    if (!this.header.HISPj7KHQ7(this.headerScratch.OooO00o())) {
                        this.frameBytesRead = 0;
                        this.state = 1;
                    } else {
                        C4256Oooo0OO oooo0OO = this.header;
                        this.frameSize = oooo0OO.eyd3OXAZgV;
                        if (!this.hasOutputFormat) {
                            this.frameDurationUs = (((long) oooo0OO.cWbN6pumKk) * 1000000) / ((long) oooo0OO.DxDJysLV5r);
                            C4166OooOooo oooOooo = new C4166OooOooo();
                            oooOooo.Oooo0(this.formatId);
                            oooOooo.OoooOO0(this.header.Wja3o2vx62);
                            oooOooo.Oooo0o(4096);
                            oooOooo.OooOo(this.header.BsUTWEAMAI);
                            oooOooo.o000oOoO(this.header.DxDJysLV5r);
                            oooOooo.Oooo0o0(this.language);
                            this.output.Wja3o2vx62(new Oooo000(oooOooo));
                            this.hasOutputFormat = true;
                        }
                        this.headerScratch.OooOoOO(0);
                        this.output.DxDJysLV5r(4, this.headerScratch);
                        this.state = 2;
                    }
                }
            } else if (i == 2) {
                int min2 = Math.min(oooOoo0.HISPj7KHQ7(), this.frameSize - this.frameBytesRead);
                this.output.DxDJysLV5r(min2, oooOoo0);
                int i3 = this.frameBytesRead + min2;
                this.frameBytesRead = i3;
                int i4 = this.frameSize;
                if (i3 >= i4) {
                    long j = this.timeUs;
                    if (j != C.TIME_UNSET) {
                        this.output.HISPj7KHQ7(j, 1, i4, 0, (C4330OooOo) null);
                        this.timeUs += this.frameDurationUs;
                    }
                    this.frameBytesRead = 0;
                    this.state = 0;
                }
            } else {
                throw new IllegalStateException();
            }
        }
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        oooo0.HISPj7KHQ7();
        this.formatId = oooo0.Wja3o2vx62();
        this.output = oooO0oo.track(oooo0.eyd3OXAZgV(), 1);
    }

    public final void eyd3OXAZgV(int i, long j) {
        if (j != C.TIME_UNSET) {
            this.timeUs = j;
        }
    }

    public final void packetFinished() {
    }

    public final void seek() {
        this.state = 0;
        this.frameBytesRead = 0;
        this.lastByteWasFF = false;
        this.timeUs = C.TIME_UNSET;
    }
}
