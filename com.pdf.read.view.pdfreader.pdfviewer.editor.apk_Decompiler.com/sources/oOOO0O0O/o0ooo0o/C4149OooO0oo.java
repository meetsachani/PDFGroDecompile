package oOOO0O0O.o0OOo0O;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.HISPj7KHQ7;
import oOOO0O0O.o0OOo0Oo.C4255Oooo0O0;
import oOOO0O0O.o0Oo0Oo.C4633OooOOo;
import oOOO0O0O.o0Oo0Oo.C4646Oooo00O;
import oOOO0O0O.o0Oo0Oo.Oooo000;

/* renamed from: oOOO0O0O.o0OOo0O.OooO0oo  reason: case insensitive filesystem */
public final class C4149OooO0oo implements C4633OooOOo {
    private boolean isUsingStandaloneClock = true;
    private final C4148OooO0oO listener;
    @Nullable
    private C4633OooOOo rendererClock;
    @Nullable
    private o0O0O00 rendererClockSource;
    private final Oooo000 standaloneClock;
    private boolean standaloneClockIsStarted;

    public C4149OooO0oo(C4148OooO0oO oooO0oO, C4646Oooo00O oooo00O) {
        this.listener = oooO0oO;
        this.standaloneClock = new Oooo000(oooo00O);
    }

    public final void BsUTWEAMAI() {
        this.standaloneClockIsStarted = true;
        this.standaloneClock.Wja3o2vx62();
    }

    public final void DxDJysLV5r(long j) {
        this.standaloneClock.HISPj7KHQ7(j);
    }

    public final void HISPj7KHQ7(o0O0O00 o0o0o00) {
        if (o0o0o00 == this.rendererClockSource) {
            this.rendererClock = null;
            this.rendererClockSource = null;
            this.isUsingStandaloneClock = true;
        }
    }

    public final void R7N8DF4OVS() {
        this.standaloneClockIsStarted = false;
        this.standaloneClock.DxDJysLV5r();
    }

    public final void Wja3o2vx62(C4197SJowARcXwM sJowARcXwM) {
        C4633OooOOo oooOOo;
        C4633OooOOo mediaClock = sJowARcXwM.getMediaClock();
        if (mediaClock != null && mediaClock != (oooOOo = this.rendererClock)) {
            if (oooOOo == null) {
                this.rendererClock = mediaClock;
                this.rendererClockSource = sJowARcXwM;
                ((C4255Oooo0O0) mediaClock).eyd3OXAZgV(this.standaloneClock.getPlaybackParameters());
                return;
            }
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
        }
    }

    public final long cWbN6pumKk(boolean z) {
        o0O0O00 o0o0o00 = this.rendererClockSource;
        if (o0o0o00 == null || o0o0o00.isEnded() || (!this.rendererClockSource.isReady() && (z || ((C4197SJowARcXwM) this.rendererClockSource).OooOO0()))) {
            this.isUsingStandaloneClock = true;
            if (this.standaloneClockIsStarted) {
                this.standaloneClock.Wja3o2vx62();
            }
        } else {
            C4633OooOOo oooOOo = this.rendererClock;
            oooOOo.getClass();
            long positionUs = oooOOo.getPositionUs();
            if (this.isUsingStandaloneClock) {
                if (positionUs < this.standaloneClock.getPositionUs()) {
                    this.standaloneClock.DxDJysLV5r();
                } else {
                    this.isUsingStandaloneClock = false;
                    if (this.standaloneClockIsStarted) {
                        this.standaloneClock.Wja3o2vx62();
                    }
                }
            }
            this.standaloneClock.HISPj7KHQ7(positionUs);
            o00Ooo playbackParameters = oooOOo.getPlaybackParameters();
            if (!playbackParameters.equals(this.standaloneClock.getPlaybackParameters())) {
                this.standaloneClock.eyd3OXAZgV(playbackParameters);
                ((HISPj7KHQ7) this.listener).OooOo00(playbackParameters);
            }
        }
        return getPositionUs();
    }

    public final void eyd3OXAZgV(o00Ooo o00ooo) {
        C4633OooOOo oooOOo = this.rendererClock;
        if (oooOOo != null) {
            oooOOo.eyd3OXAZgV(o00ooo);
            o00ooo = this.rendererClock.getPlaybackParameters();
        }
        this.standaloneClock.eyd3OXAZgV(o00ooo);
    }

    public final o00Ooo getPlaybackParameters() {
        C4633OooOOo oooOOo = this.rendererClock;
        return oooOOo != null ? oooOOo.getPlaybackParameters() : this.standaloneClock.getPlaybackParameters();
    }

    public final long getPositionUs() {
        if (this.isUsingStandaloneClock) {
            return this.standaloneClock.getPositionUs();
        }
        C4633OooOOo oooOOo = this.rendererClock;
        oooOOo.getClass();
        return oooOOo.getPositionUs();
    }
}
