package oOOO0O0O.o0OOoOo;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0Oo.C4266Wja3o2vx62;
import oOOO0O0O.o0OOo0Oo.C4268eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C4449Wja3o2vx62 implements C4411OooO00o {
    private static final int HEADER_SIZE = 128;
    private static final int STATE_FINDING_SYNC = 0;
    private static final int STATE_READING_HEADER = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private int bytesRead;
    private Oooo000 format;
    private String formatId;
    private final C4641OooOoOO headerScratchBits;
    private final C4643OooOoo0 headerScratchBytes;
    @Nullable
    private final String language;
    private boolean lastByteWas0B;
    private C4336OooOoO0 output;
    private long sampleDurationUs;
    private int sampleSize;
    private int state = 0;
    private long timeUs = C.TIME_UNSET;

    public C4449Wja3o2vx62(String str) {
        byte[] bArr = new byte[128];
        this.headerScratchBits = new C4641OooOoOO(bArr, 128);
        this.headerScratchBytes = new C4643OooOoo0(bArr);
        this.language = str;
    }

    public final void HISPj7KHQ7(C4643OooOoo0 oooOoo0) {
        C3607eyd3OXAZgV.OooO0o0(this.output);
        while (oooOoo0.HISPj7KHQ7() > 0) {
            int i = this.state;
            if (i == 0) {
                while (true) {
                    if (oooOoo0.HISPj7KHQ7() <= 0) {
                        break;
                    } else if (!this.lastByteWas0B) {
                        this.lastByteWas0B = oooOoo0.OooOOOo() == 11;
                    } else {
                        int OooOOOo = oooOoo0.OooOOOo();
                        if (OooOOOo == 119) {
                            this.lastByteWas0B = false;
                            this.state = 1;
                            this.headerScratchBytes.DxDJysLV5r()[0] = 11;
                            this.headerScratchBytes.DxDJysLV5r()[1] = 119;
                            this.bytesRead = 2;
                            break;
                        }
                        this.lastByteWas0B = OooOOOo == 11;
                    }
                }
            } else if (i == 1) {
                byte[] DxDJysLV5r = this.headerScratchBytes.DxDJysLV5r();
                int min = Math.min(oooOoo0.HISPj7KHQ7(), 128 - this.bytesRead);
                oooOoo0.OyIbF7L6XB(DxDJysLV5r, this.bytesRead, min);
                int i2 = this.bytesRead + min;
                this.bytesRead = i2;
                if (i2 == 128) {
                    this.headerScratchBits.OooO0OO(0);
                    C4266Wja3o2vx62 DxDJysLV5r2 = C4268eyd3OXAZgV.DxDJysLV5r(this.headerScratchBits);
                    Oooo000 oooo000 = this.format;
                    String str = DxDJysLV5r2.HISPj7KHQ7;
                    int i3 = DxDJysLV5r2.Wja3o2vx62;
                    int i4 = DxDJysLV5r2.eyd3OXAZgV;
                    if (oooo000 == null || i4 != oooo000.o000O00O || i3 != oooo000.o000O0 || !C4650Oooo0o0.HISPj7KHQ7(str, oooo000.o0000oO0)) {
                        C4166OooOooo oooOooo = new C4166OooOooo();
                        oooOooo.Oooo0(this.formatId);
                        oooOooo.OoooOO0(str);
                        oooOooo.OooOo(i4);
                        oooOooo.o000oOoO(i3);
                        oooOooo.Oooo0o0(this.language);
                        Oooo000 oooo0002 = new Oooo000(oooOooo);
                        this.format = oooo0002;
                        this.output.Wja3o2vx62(oooo0002);
                    }
                    this.sampleSize = DxDJysLV5r2.DxDJysLV5r;
                    this.sampleDurationUs = (((long) DxDJysLV5r2.BsUTWEAMAI) * 1000000) / ((long) this.format.o000O0);
                    this.headerScratchBytes.OooOoOO(0);
                    this.output.DxDJysLV5r(128, this.headerScratchBytes);
                    this.state = 2;
                }
            } else if (i == 2) {
                int min2 = Math.min(oooOoo0.HISPj7KHQ7(), this.sampleSize - this.bytesRead);
                this.output.DxDJysLV5r(min2, oooOoo0);
                int i5 = this.bytesRead + min2;
                this.bytesRead = i5;
                int i6 = this.sampleSize;
                if (i5 == i6) {
                    long j = this.timeUs;
                    if (j != C.TIME_UNSET) {
                        this.output.HISPj7KHQ7(j, 1, i6, 0, (C4330OooOo) null);
                        this.timeUs += this.sampleDurationUs;
                    }
                    this.state = 0;
                }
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
        this.bytesRead = 0;
        this.lastByteWas0B = false;
        this.timeUs = C.TIME_UNSET;
    }
}
