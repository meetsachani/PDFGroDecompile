package oOOO0O0O.o00OO0o;

import androidx.media3.common.Wja3o2vx62;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import oOOO0O0O.o00O000.C1866OooO0Oo;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o.C1940OooO0O0;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00OO0o.OooOO0O  reason: case insensitive filesystem */
public final class C2268OooOO0O implements C2210OoooO00 {
    private final C2272Wja3o2vx62 cueEncoder = new Object();
    private Wja3o2vx62 currentFormat;
    private C2266OooO0oo currentSubtitleParser;
    private final C2210OoooO00 delegate;
    private final C1913OooOOOo parsableScratch = new C1913OooOOOo();
    private byte[] sampleData = C1919OooOo0o.R7N8DF4OVS;
    private int sampleDataEnd = 0;
    private int sampleDataStart = 0;
    private final C2263OooO0o subtitleParserFactory;

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o00OO0o.Wja3o2vx62, java.lang.Object] */
    public C2268OooOO0O(C2210OoooO00 ooooO00, C2263OooO0o oooO0o) {
        this.delegate = ooooO00;
        this.subtitleParserFactory = oooO0o;
    }

    public static void BsUTWEAMAI(C2268OooOO0O oooOO0O, long j, int i, C2274eyd3OXAZgV eyd3oxazgv) {
        C8253OooO0Oo.OooOOOO(oooOO0O.currentFormat);
        C2272Wja3o2vx62 wja3o2vx62 = oooOO0O.cueEncoder;
        ImmutableList immutableList = eyd3oxazgv.HISPj7KHQ7;
        wja3o2vx62.getClass();
        byte[] HISPj7KHQ7 = C2272Wja3o2vx62.HISPj7KHQ7(eyd3oxazgv.eyd3OXAZgV, immutableList);
        C1913OooOOOo oooOOOo = oooOO0O.parsableScratch;
        oooOOOo.getClass();
        oooOOOo.OooOoo0(HISPj7KHQ7, HISPj7KHQ7.length);
        boolean z = false;
        oooOO0O.delegate.eyd3OXAZgV(oooOO0O.parsableScratch, HISPj7KHQ7.length, 0);
        long j2 = eyd3oxazgv.Wja3o2vx62;
        if (j2 == C.TIME_UNSET) {
            if (oooOO0O.currentFormat.OooOO0 == Long.MAX_VALUE) {
                z = true;
            }
            C8253OooO0Oo.OooOOO0(z);
        } else {
            long j3 = oooOO0O.currentFormat.OooOO0;
            j = j3 == Long.MAX_VALUE ? j + j2 : j2 + j3;
        }
        oooOO0O.delegate.HISPj7KHQ7(j, i, HISPj7KHQ7.length, 0, (C2199Oooo) null);
    }

    public final int DxDJysLV5r(C1866OooO0Oo oooO0Oo, int i, boolean z) {
        if (this.currentSubtitleParser == null) {
            return this.delegate.DxDJysLV5r(oooO0Oo, i, z);
        }
        R7N8DF4OVS(i);
        int read = oooO0Oo.read(this.sampleData, this.sampleDataEnd, i);
        if (read != -1) {
            this.sampleDataEnd += read;
            return read;
        } else if (z) {
            return -1;
        } else {
            throw new EOFException();
        }
    }

    public final void HISPj7KHQ7(long j, int i, int i2, int i3, C2199Oooo oooo) {
        if (this.currentSubtitleParser == null) {
            this.delegate.HISPj7KHQ7(j, i, i2, i3, oooo);
            return;
        }
        C8253OooO0Oo.OooO(oooo == null, "DRM on subtitles is not supported");
        int i4 = (this.sampleDataEnd - i3) - i2;
        this.currentSubtitleParser.HISPj7KHQ7(this.sampleData, i4, i2, C2265OooO0oO.Wja3o2vx62(), new C1940OooO0O0(this, j, i));
        int i5 = i4 + i2;
        this.sampleDataStart = i5;
        if (i5 == this.sampleDataEnd) {
            this.sampleDataStart = 0;
            this.sampleDataEnd = 0;
        }
    }

    public final void R7N8DF4OVS(int i) {
        int length = this.sampleData.length;
        int i2 = this.sampleDataEnd;
        if (length - i2 < i) {
            int i3 = i2 - this.sampleDataStart;
            int max = Math.max(i3 * 2, i + i3);
            byte[] bArr = this.sampleData;
            byte[] bArr2 = max <= bArr.length ? bArr : new byte[max];
            System.arraycopy(bArr, this.sampleDataStart, bArr2, 0, i3);
            this.sampleDataStart = 0;
            this.sampleDataEnd = i3;
            this.sampleData = bArr2;
        }
    }

    public final void Wja3o2vx62(Wja3o2vx62 wja3o2vx62) {
        wja3o2vx62.OooO0o0.getClass();
        String str = wja3o2vx62.OooO0o0;
        C8253OooO0Oo.OooO0oo(C1886Oooo00O.BsUTWEAMAI(str) == 3);
        if (!wja3o2vx62.equals(this.currentFormat)) {
            this.currentFormat = wja3o2vx62;
            this.currentSubtitleParser = this.subtitleParserFactory.BsUTWEAMAI(wja3o2vx62) ? this.subtitleParserFactory.OooOO0O(wja3o2vx62) : null;
        }
        if (this.currentSubtitleParser == null) {
            this.delegate.Wja3o2vx62(wja3o2vx62);
            return;
        }
        C2210OoooO00 ooooO00 = this.delegate;
        OooOO0O oooOO0O = new OooOO0O(wja3o2vx62);
        oooOO0O.OooooOo("application/x-media3-cues");
        oooOO0O.Oooo000(str);
        oooOO0O.Ooooooo(Long.MAX_VALUE);
        oooOO0O.Oooo0O0(this.subtitleParserFactory.OooO0OO(wja3o2vx62));
        ooooO00.Wja3o2vx62(new Wja3o2vx62(oooOO0O));
    }

    public final void cWbN6pumKk() {
        C2266OooO0oo oooO0oo = this.currentSubtitleParser;
        if (oooO0oo != null) {
            oooO0oo.reset();
        }
    }

    public final void eyd3OXAZgV(C1913OooOOOo oooOOOo, int i, int i2) {
        if (this.currentSubtitleParser == null) {
            this.delegate.eyd3OXAZgV(oooOOOo, i, i2);
            return;
        }
        R7N8DF4OVS(i);
        oooOOOo.OooO00o(this.sampleData, this.sampleDataEnd, i);
        this.sampleDataEnd += i;
    }
}
