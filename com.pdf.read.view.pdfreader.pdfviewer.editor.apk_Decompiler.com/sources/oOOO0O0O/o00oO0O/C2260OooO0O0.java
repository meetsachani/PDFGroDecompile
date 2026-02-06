package oOOO0O0O.o00OO0o;

import androidx.media3.common.ParserException;
import androidx.media3.common.Wja3o2vx62;
import com.google.common.primitives.HISPj7KHQ7;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2197OooOooO;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00OO0o.OooO0O0  reason: case insensitive filesystem */
public final class C2260OooO0O0 implements C2185OooOOOo {
    private static final int DEFAULT_BUFFER_SIZE = 1024;
    private static final int STATE_CREATED = 0;
    private static final int STATE_EXTRACTING = 2;
    private static final int STATE_FINISHED = 4;
    private static final int STATE_INITIALIZED = 1;
    private static final int STATE_RELEASED = 5;
    private static final int STATE_SEEKING = 3;
    private int bytesRead;
    private final C2272Wja3o2vx62 cueEncoder = new Object();
    private final Wja3o2vx62 format;
    private final List<C2259OooO00o> samples;
    private final C1913OooOOOo scratchSampleArray = new C1913OooOOOo();
    private long seekTimeUs;
    private int state;
    private byte[] subtitleData = C1919OooOo0o.R7N8DF4OVS;
    private final C2266OooO0oo subtitleParser;
    private long[] timestamps;
    private C2210OoooO00 trackOutput;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o00OO0o.Wja3o2vx62, java.lang.Object] */
    public C2260OooO0O0(C2266OooO0oo oooO0oo, Wja3o2vx62 wja3o2vx62) {
        this.subtitleParser = oooO0oo;
        wja3o2vx62.getClass();
        OooOO0O oooOO0O = new OooOO0O(wja3o2vx62);
        oooOO0O.OooooOo("application/x-media3-cues");
        oooOO0O.Oooo000(wja3o2vx62.OooO0o0);
        oooOO0O.Oooo0O0(oooO0oo.eyd3OXAZgV());
        this.format = new Wja3o2vx62(oooOO0O);
        this.samples = new ArrayList();
        this.state = 0;
        this.timestamps = C1919OooOo0o.cWbN6pumKk;
        this.seekTimeUs = C.TIME_UNSET;
    }

    public static /* synthetic */ void HISPj7KHQ7(C2260OooO0O0 oooO0O0, C2274eyd3OXAZgV eyd3oxazgv) {
        oooO0O0.getClass();
        long j = eyd3oxazgv.Wja3o2vx62;
        oooO0O0.cueEncoder.getClass();
        C2259OooO00o oooO00o = new C2259OooO00o(j, C2272Wja3o2vx62.HISPj7KHQ7(eyd3oxazgv.eyd3OXAZgV, eyd3oxazgv.HISPj7KHQ7));
        oooO0O0.samples.add(oooO00o);
        long j2 = oooO0O0.seekTimeUs;
        if (j2 == C.TIME_UNSET || eyd3oxazgv.Wja3o2vx62 >= j2) {
            oooO0O0.cWbN6pumKk(oooO00o);
        }
    }

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        return true;
    }

    public final int Wja3o2vx62(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        C2187OooOOo0 oooOOo02 = oooOOo0;
        int i = this.state;
        C8253OooO0Oo.OooOOO0((i == 0 || i == 5) ? false : true);
        if (this.state == 1) {
            int Wja3o2vx62 = oooOOo0.getLength() != -1 ? HISPj7KHQ7.Wja3o2vx62(oooOOo0.getLength()) : 1024;
            if (Wja3o2vx62 > this.subtitleData.length) {
                this.subtitleData = new byte[Wja3o2vx62];
            }
            this.bytesRead = 0;
            this.state = 2;
        }
        if (this.state == 2) {
            byte[] bArr = this.subtitleData;
            if (bArr.length == this.bytesRead) {
                this.subtitleData = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.subtitleData;
            int i2 = this.bytesRead;
            int read = oooOOo02.read(bArr2, i2, bArr2.length - i2);
            if (read != -1) {
                this.bytesRead += read;
            }
            long length = oooOOo0.getLength();
            if ((length != -1 && ((long) this.bytesRead) == length) || read == -1) {
                try {
                    long j = this.seekTimeUs;
                    this.subtitleParser.HISPj7KHQ7(this.subtitleData, 0, this.bytesRead, j != C.TIME_UNSET ? new C2265OooO0oO(j, true) : C2265OooO0oO.Wja3o2vx62(), new com.facebook.gamingservices.Wja3o2vx62(this, 19));
                    Collections.sort(this.samples);
                    this.timestamps = new long[this.samples.size()];
                    for (int i3 = 0; i3 < this.samples.size(); i3++) {
                        this.timestamps[i3] = this.samples.get(i3).timeUs;
                    }
                    this.subtitleData = C1919OooOo0o.R7N8DF4OVS;
                    this.state = 4;
                } catch (RuntimeException e) {
                    throw ParserException.createForMalformedContainer("SubtitleParser failed.", e);
                }
            }
        }
        if (this.state == 3) {
            if (oooOOo02.skip(oooOOo0.getLength() != -1 ? HISPj7KHQ7.Wja3o2vx62(oooOOo0.getLength()) : 1024) == -1) {
                long j2 = this.seekTimeUs;
                for (int BsUTWEAMAI = j2 == C.TIME_UNSET ? 0 : C1919OooOo0o.BsUTWEAMAI(this.timestamps, j2, true); BsUTWEAMAI < this.samples.size(); BsUTWEAMAI++) {
                    cWbN6pumKk(this.samples.get(BsUTWEAMAI));
                }
                this.state = 4;
            }
        }
        return this.state == 4 ? -1 : 0;
    }

    public final void cWbN6pumKk(C2259OooO00o oooO00o) {
        C8253OooO0Oo.OooOOOO(this.trackOutput);
        int length = oooO00o.data.length;
        C1913OooOOOo oooOOOo = this.scratchSampleArray;
        byte[] Wja3o2vx62 = oooO00o.data;
        oooOOOo.getClass();
        oooOOOo.OooOoo0(Wja3o2vx62, Wja3o2vx62.length);
        this.trackOutput.eyd3OXAZgV(this.scratchSampleArray, length, 0);
        this.trackOutput.HISPj7KHQ7(oooO00o.timeUs, 1, length, 0, (C2199Oooo) null);
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        C8253OooO0Oo.OooOOO0(this.state == 0);
        C2210OoooO00 track = oooOOo.track(0, 3);
        this.trackOutput = track;
        track.Wja3o2vx62(this.format);
        oooOOo.endTracks();
        oooOOo.SJowARcXwM(new C2197OooOooO(new long[]{0}, new long[]{0}, C.TIME_UNSET));
        this.state = 1;
    }

    public final void release() {
        if (this.state != 5) {
            this.subtitleParser.reset();
            this.state = 5;
        }
    }

    public final void seek(long j, long j2) {
        int i = this.state;
        C8253OooO0Oo.OooOOO0((i == 0 || i == 5) ? false : true);
        this.seekTimeUs = j2;
        if (this.state == 2) {
            this.state = 1;
        }
        if (this.state == 4) {
            this.state = 3;
        }
    }
}
