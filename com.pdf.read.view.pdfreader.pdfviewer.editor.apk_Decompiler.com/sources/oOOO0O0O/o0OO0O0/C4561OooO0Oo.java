package oOOO0O0O.o0Oo0O0;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.primitives.HISPj7KHQ7;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4327OooOOo;
import oOOO0O0O.o0OOo0oO.C4329OooOOoo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0O0.OooO0Oo  reason: case insensitive filesystem */
public final class C4561OooO0Oo implements C4316OooO0o {
    private static final int DEFAULT_BUFFER_SIZE = 1024;
    private static final int STATE_CREATED = 0;
    private static final int STATE_EXTRACTING = 2;
    private static final int STATE_FINISHED = 4;
    private static final int STATE_INITIALIZED = 1;
    private static final int STATE_RELEASED = 5;
    private static final int STATE_SEEKING = 3;
    private int bytesRead;
    private final C4559DxDJysLV5r cueEncoder = new Object();
    private C4319OooO0oo extractorOutput;
    private final Oooo000 format;
    private final List<C4643OooOoo0> samples;
    private long seekTimeUs;
    private int state;
    private final C4643OooOoo0 subtitleData = new C4643OooOoo0();
    private final OooO0O0 subtitleDecoder;
    private final List<Long> timestamps;
    private C4336OooOoO0 trackOutput;

    /* JADX WARNING: type inference failed for: r2v1, types: [oOOO0O0O.o0Oo0O0.DxDJysLV5r, java.lang.Object] */
    public C4561OooO0Oo(OooO0O0 oooO0O0, Oooo000 oooo000) {
        this.subtitleDecoder = oooO0O0;
        oooo000.getClass();
        C4166OooOooo oooOooo = new C4166OooOooo(oooo000);
        oooOooo.OoooOO0("text/x-exoplayer-cues");
        oooOooo.OooOoO0(oooo000.o0000oO0);
        this.format = new Oooo000(oooOooo);
        this.timestamps = new ArrayList();
        this.samples = new ArrayList();
        this.state = 0;
        this.seekTimeUs = C.TIME_UNSET;
    }

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        return true;
    }

    public final void HISPj7KHQ7() {
        C3607eyd3OXAZgV.OooO0o0(this.trackOutput);
        C3607eyd3OXAZgV.OooO0Oo(this.timestamps.size() == this.samples.size());
        long j = this.seekTimeUs;
        for (int eyd3OXAZgV = j == C.TIME_UNSET ? 0 : C4650Oooo0o0.eyd3OXAZgV(this.timestamps, Long.valueOf(j), true); eyd3OXAZgV < this.samples.size(); eyd3OXAZgV++) {
            C4643OooOoo0 oooOoo0 = this.samples.get(eyd3OXAZgV);
            oooOoo0.OooOoOO(0);
            int length = oooOoo0.DxDJysLV5r().length;
            this.trackOutput.DxDJysLV5r(length, oooOoo0);
            this.trackOutput.HISPj7KHQ7(this.timestamps.get(eyd3OXAZgV).longValue(), 1, length, 0, (C4330OooOo) null);
        }
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        C3607eyd3OXAZgV.OooO0Oo(this.state == 0);
        this.extractorOutput = oooO0oo;
        this.trackOutput = oooO0oo.track(0, 3);
        this.extractorOutput.endTracks();
        this.extractorOutput.BsUTWEAMAI(new C4327OooOOo(new long[]{0}, new long[]{0}, C.TIME_UNSET));
        this.trackOutput.Wja3o2vx62(this.format);
        this.state = 1;
    }

    public final int eyd3OXAZgV(C4318OooO0oO oooO0oO, C4329OooOOoo oooOOoo) {
        int i = this.state;
        C3607eyd3OXAZgV.OooO0Oo((i == 0 || i == 5) ? false : true);
        int i2 = 1024;
        if (this.state == 1) {
            this.subtitleData.OooOo(oooO0oO.getLength() != -1 ? HISPj7KHQ7.Wja3o2vx62(oooO0oO.getLength()) : 1024);
            this.bytesRead = 0;
            this.state = 2;
        }
        if (this.state == 2) {
            int Wja3o2vx62 = this.subtitleData.Wja3o2vx62();
            int i3 = this.bytesRead;
            if (Wja3o2vx62 == i3) {
                this.subtitleData.eyd3OXAZgV(i3 + 1024);
            }
            int read = oooO0oO.read(this.subtitleData.DxDJysLV5r(), this.bytesRead, this.subtitleData.Wja3o2vx62() - this.bytesRead);
            if (read != -1) {
                this.bytesRead += read;
            }
            long length = oooO0oO.getLength();
            if ((length != -1 && ((long) this.bytesRead) == length) || read == -1) {
                try {
                    C4562OooO0o0 oooO0o0 = (C4562OooO0o0) this.subtitleDecoder.dequeueInputBuffer();
                    while (oooO0o0 == null) {
                        Thread.sleep(5);
                        oooO0o0 = (C4562OooO0o0) this.subtitleDecoder.dequeueInputBuffer();
                    }
                    oooO0o0.cWbN6pumKk(this.bytesRead);
                    oooO0o0.o0000OO.put(this.subtitleData.DxDJysLV5r(), 0, this.bytesRead);
                    oooO0o0.o0000OO.limit(this.bytesRead);
                    this.subtitleDecoder.HISPj7KHQ7(oooO0o0);
                    OooO0o oooO0o = (OooO0o) this.subtitleDecoder.dequeueOutputBuffer();
                    while (oooO0o == null) {
                        Thread.sleep(5);
                        oooO0o = (OooO0o) this.subtitleDecoder.dequeueOutputBuffer();
                    }
                    for (int i4 = 0; i4 < oooO0o.getEventTimeCount(); i4++) {
                        List cues = oooO0o.getCues(oooO0o.getEventTime(i4));
                        this.cueEncoder.getClass();
                        byte[] HISPj7KHQ7 = C4559DxDJysLV5r.HISPj7KHQ7(cues);
                        this.timestamps.add(Long.valueOf(oooO0o.getEventTime(i4)));
                        this.samples.add(new C4643OooOoo0(HISPj7KHQ7));
                    }
                    oooO0o.R7N8DF4OVS();
                    HISPj7KHQ7();
                    this.state = 4;
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    throw new InterruptedIOException();
                } catch (SubtitleDecoderException e) {
                    throw ParserException.createForMalformedContainer("SubtitleDecoder failed.", e);
                }
            }
        }
        if (this.state == 3) {
            if (oooO0oO.getLength() != -1) {
                i2 = HISPj7KHQ7.Wja3o2vx62(oooO0oO.getLength());
            }
            if (oooO0oO.skip(i2) == -1) {
                HISPj7KHQ7();
                this.state = 4;
            }
        }
        return this.state == 4 ? -1 : 0;
    }

    public final void release() {
        if (this.state != 5) {
            this.subtitleDecoder.release();
            this.state = 5;
        }
    }

    public final void seek(long j, long j2) {
        int i = this.state;
        C3607eyd3OXAZgV.OooO0Oo((i == 0 || i == 5) ? false : true);
        this.seekTimeUs = j2;
        if (this.state == 2) {
            this.state = 1;
        }
        if (this.state == 4) {
            this.state = 3;
        }
    }
}
