package oOOO0O0O.o0OOo0O;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil$DecoderQueryException;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0OO.C4223OooO0oo;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;
import oOOO0O0O.o0Oo0.C4541OoooOo0;
import oOOO0O0O.o0Oo0Oo.C4633OooOOo;

/* renamed from: oOOO0O0O.o0OOo0O.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C4197SJowARcXwM implements o0O0O00, o000OOo {
    @Nullable
    private o000000 configuration;
    private final C4168Oooo00O formatHolder = new Object();
    private int index;
    private long lastResetPositionUs;
    private C4223OooO0oo playerId;
    private long readingPositionUs = Long.MIN_VALUE;
    private int state;
    @Nullable
    private C4541OoooOo0 stream;
    @Nullable
    private Oooo000[] streamFormats;
    private boolean streamIsFinal;
    private long streamOffsetUs;
    private boolean throwRendererExceptionIsExecuting;
    private final int trackType;

    /* JADX WARNING: type inference failed for: r3v1, types: [oOOO0O0O.o0OOo0O.Oooo00O, java.lang.Object] */
    public C4197SJowARcXwM(int i) {
        this.trackType = i;
    }

    public final int OooO() {
        return this.trackType;
    }

    public final void OooO00o(o000000 o000000, Oooo000[] oooo000Arr, C4541OoooOo0 ooooOo0, long j, boolean z, boolean z2, long j2, long j3) {
        boolean z3 = z;
        C3607eyd3OXAZgV.OooO0Oo(this.state == 0);
        this.configuration = o000000;
        this.state = 1;
        OooOOOo(z, z2);
        OooOo0o(oooo000Arr, ooooOo0, j2, j3);
        long j4 = j;
        OooOoO0(j, z);
    }

    public final o000000 OooO0O0() {
        o000000 o000000 = this.configuration;
        o000000.getClass();
        return o000000;
    }

    public final C4168Oooo00O OooO0OO() {
        C4168Oooo00O oooo00O = this.formatHolder;
        oooo00O.HISPj7KHQ7 = null;
        oooo00O.Wja3o2vx62 = null;
        return oooo00O;
    }

    public final C4223OooO0oo OooO0Oo() {
        C4223OooO0oo oooO0oo = this.playerId;
        oooO0oo.getClass();
        return oooO0oo;
    }

    public final int OooO0o() {
        return this.state;
    }

    public final long OooO0o0() {
        return this.readingPositionUs;
    }

    public final C4541OoooOo0 OooO0oO() {
        return this.stream;
    }

    public final Oooo000[] OooO0oo() {
        Oooo000[] oooo000Arr = this.streamFormats;
        oooo000Arr.getClass();
        return oooo000Arr;
    }

    public final boolean OooOO0() {
        return this.readingPositionUs == Long.MIN_VALUE;
    }

    public final void OooOO0O(int i, C4223OooO0oo oooO0oo) {
        this.index = i;
        this.playerId = oooO0oo;
    }

    public final boolean OooOO0o() {
        return this.streamIsFinal;
    }

    public final void OooOOO() {
        C4541OoooOo0 ooooOo0 = this.stream;
        ooooOo0.getClass();
        ooooOo0.maybeThrowError();
    }

    public final boolean OooOOO0() {
        if (OooOO0()) {
            return this.streamIsFinal;
        }
        C4541OoooOo0 ooooOo0 = this.stream;
        ooooOo0.getClass();
        return ooooOo0.isReady();
    }

    public abstract void OooOOOO();

    public void OooOOOo(boolean z, boolean z2) {
    }

    public void OooOOo() {
    }

    public abstract void OooOOo0(long j, boolean z);

    public void OooOOoo() {
    }

    public final void OooOo() {
        C3607eyd3OXAZgV.OooO0Oo(this.state == 0);
        C4168Oooo00O oooo00O = this.formatHolder;
        oooo00O.HISPj7KHQ7 = null;
        oooo00O.Wja3o2vx62 = null;
        OooOOo();
    }

    public abstract void OooOo0(Oooo000[] oooo000Arr, long j, long j2);

    public void OooOo00() {
    }

    public final int OooOo0O(C4168Oooo00O oooo00O, C4306cWbN6pumKk cwbn6pumkk, int i) {
        C4541OoooOo0 ooooOo0 = this.stream;
        ooooOo0.getClass();
        int BsUTWEAMAI = ooooOo0.BsUTWEAMAI(oooo00O, cwbn6pumkk, i);
        if (BsUTWEAMAI == -4) {
            if (cwbn6pumkk.DxDJysLV5r(4)) {
                this.readingPositionUs = Long.MIN_VALUE;
                return this.streamIsFinal ? -4 : -3;
            }
            long j = cwbn6pumkk.o0000OOo + this.streamOffsetUs;
            cwbn6pumkk.o0000OOo = j;
            this.readingPositionUs = Math.max(this.readingPositionUs, j);
        } else if (BsUTWEAMAI == -5) {
            Oooo000 oooo000 = oooo00O.Wja3o2vx62;
            oooo000.getClass();
            long j2 = oooo000.o0000ooO;
            if (j2 != Long.MAX_VALUE) {
                C4166OooOooo oooOooo = new C4166OooOooo(oooo000);
                oooOooo.OoooOo0(j2 + this.streamOffsetUs);
                oooo00O.Wja3o2vx62 = new Oooo000(oooOooo);
            }
        }
        return BsUTWEAMAI;
    }

    public final void OooOo0o(Oooo000[] oooo000Arr, C4541OoooOo0 ooooOo0, long j, long j2) {
        C3607eyd3OXAZgV.OooO0Oo(!this.streamIsFinal);
        this.stream = ooooOo0;
        if (this.readingPositionUs == Long.MIN_VALUE) {
            this.readingPositionUs = j;
        }
        this.streamFormats = oooo000Arr;
        this.streamOffsetUs = j2;
        OooOo0(oooo000Arr, j, j2);
    }

    public final void OooOoO() {
        this.streamIsFinal = true;
    }

    public final void OooOoO0(long j, boolean z) {
        this.streamIsFinal = false;
        this.lastResetPositionUs = j;
        this.readingPositionUs = j;
        OooOOo0(j, z);
    }

    public final int OooOoOO(long j) {
        C4541OoooOo0 ooooOo0 = this.stream;
        ooooOo0.getClass();
        return ooooOo0.skipData(j - this.streamOffsetUs);
    }

    public final void OooOoo() {
        C3607eyd3OXAZgV.OooO0Oo(this.state == 2);
        this.state = 1;
        OooOo00();
    }

    public final void OooOoo0() {
        boolean z = true;
        if (this.state != 1) {
            z = false;
        }
        C3607eyd3OXAZgV.OooO0Oo(z);
        this.state = 2;
        OooOOoo();
    }

    public final void OyIbF7L6XB() {
        boolean z = true;
        if (this.state != 1) {
            z = false;
        }
        C3607eyd3OXAZgV.OooO0Oo(z);
        C4168Oooo00O oooo00O = this.formatHolder;
        oooo00O.HISPj7KHQ7 = null;
        oooo00O.Wja3o2vx62 = null;
        this.state = 0;
        this.stream = null;
        this.streamFormats = null;
        this.streamIsFinal = false;
        OooOOOO();
    }

    public final ExoPlaybackException SJowARcXwM(Exception exc, Oooo000 oooo000, boolean z, int i) {
        int i2;
        if (oooo000 != null && !this.throwRendererExceptionIsExecuting) {
            this.throwRendererExceptionIsExecuting = true;
            try {
                i2 = DxDJysLV5r(oooo000) & 7;
            } catch (ExoPlaybackException unused) {
            } finally {
                this.throwRendererExceptionIsExecuting = false;
            }
            return ExoPlaybackException.createForRenderer(exc, getName(), this.index, oooo000, i2, z, i);
        }
        i2 = 4;
        return ExoPlaybackException.createForRenderer(exc, getName(), this.index, oooo000, i2, z, i);
    }

    public final ExoPlaybackException cWbN6pumKk(MediaCodecUtil$DecoderQueryException mediaCodecUtil$DecoderQueryException, Oooo000 oooo000) {
        return SJowARcXwM(mediaCodecUtil$DecoderQueryException, oooo000, false, 4002);
    }

    public C4633OooOOo getMediaClock() {
        return null;
    }

    public void handleMessage(int i, Object obj) {
    }

    public boolean isEnded() {
        return OooOO0();
    }

    public int supportsMixedMimeTypeAdaptation() {
        return 0;
    }
}
