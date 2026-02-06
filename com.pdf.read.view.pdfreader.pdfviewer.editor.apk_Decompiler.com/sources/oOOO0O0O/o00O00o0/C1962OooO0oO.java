package oOOO0O0O.o00O00o0;

import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.HISPj7KHQ7;
import oOOO0O0O.o00O000.C1887Oooo00o;
import oOOO0O0O.o00O00O.C1914OooOOo;
import oOOO0O0O.o00O00oO.C2051OoooO0;

/* renamed from: oOOO0O0O.o00O00o0.OooO0oO  reason: case insensitive filesystem */
public final class C1962OooO0oO implements C1987Oooo0oo {
    private boolean isUsingStandaloneClock = true;
    private final OooO0o listener;
    private C1987Oooo0oo rendererClock;
    private o0OoOo0 rendererClockSource;
    private final C2007o00o0O standaloneClock;
    private boolean standaloneClockIsStarted;

    public C1962OooO0oO(OooO0o oooO0o, C1914OooOOo oooOOo) {
        this.listener = oooO0o;
        this.standaloneClock = new C2007o00o0O(oooOOo);
    }

    public final void BsUTWEAMAI() {
        this.standaloneClockIsStarted = true;
        this.standaloneClock.Wja3o2vx62();
    }

    public final boolean DxDJysLV5r() {
        if (this.isUsingStandaloneClock) {
            this.standaloneClock.getClass();
            return false;
        }
        C1987Oooo0oo oooo0oo = this.rendererClock;
        oooo0oo.getClass();
        return oooo0oo.DxDJysLV5r();
    }

    public final void HISPj7KHQ7(o0OoOo0 o0oooo0) {
        if (o0oooo0 == this.rendererClockSource) {
            this.rendererClock = null;
            this.rendererClockSource = null;
            this.isUsingStandaloneClock = true;
        }
    }

    public final void OyIbF7L6XB(C1887Oooo00o oooo00o) {
        C1987Oooo0oo oooo0oo = this.rendererClock;
        if (oooo0oo != null) {
            oooo0oo.OyIbF7L6XB(oooo00o);
            oooo00o = this.rendererClock.getPlaybackParameters();
        }
        this.standaloneClock.OyIbF7L6XB(oooo00o);
    }

    public final void R7N8DF4OVS() {
        this.standaloneClockIsStarted = false;
        this.standaloneClock.eyd3OXAZgV();
    }

    public final void Wja3o2vx62(SJowARcXwM sJowARcXwM) {
        C1987Oooo0oo oooo0oo;
        C1987Oooo0oo mediaClock = sJowARcXwM.getMediaClock();
        if (mediaClock != null && mediaClock != (oooo0oo = this.rendererClock)) {
            if (oooo0oo == null) {
                this.rendererClock = mediaClock;
                this.rendererClockSource = sJowARcXwM;
                ((C2051OoooO0) mediaClock).OyIbF7L6XB(this.standaloneClock.getPlaybackParameters());
                return;
            }
            throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
    }

    public final long cWbN6pumKk(boolean z) {
        o0OoOo0 o0oooo0 = this.rendererClockSource;
        if (o0oooo0 == null || o0oooo0.isEnded() || ((z && ((SJowARcXwM) this.rendererClockSource).OooOOO0() != 2) || (!this.rendererClockSource.isReady() && (z || ((SJowARcXwM) this.rendererClockSource).OooOOo0())))) {
            this.isUsingStandaloneClock = true;
            if (this.standaloneClockIsStarted) {
                this.standaloneClock.Wja3o2vx62();
            }
        } else {
            C1987Oooo0oo oooo0oo = this.rendererClock;
            oooo0oo.getClass();
            long positionUs = oooo0oo.getPositionUs();
            if (this.isUsingStandaloneClock) {
                if (positionUs < this.standaloneClock.getPositionUs()) {
                    this.standaloneClock.eyd3OXAZgV();
                } else {
                    this.isUsingStandaloneClock = false;
                    if (this.standaloneClockIsStarted) {
                        this.standaloneClock.Wja3o2vx62();
                    }
                }
            }
            this.standaloneClock.HISPj7KHQ7(positionUs);
            C1887Oooo00o playbackParameters = oooo0oo.getPlaybackParameters();
            if (!playbackParameters.equals(this.standaloneClock.getPlaybackParameters())) {
                this.standaloneClock.OyIbF7L6XB(playbackParameters);
                ((HISPj7KHQ7) this.listener).OooOo(playbackParameters);
            }
        }
        return getPositionUs();
    }

    public final void eyd3OXAZgV(long j) {
        this.standaloneClock.HISPj7KHQ7(j);
    }

    public final C1887Oooo00o getPlaybackParameters() {
        C1987Oooo0oo oooo0oo = this.rendererClock;
        return oooo0oo != null ? oooo0oo.getPlaybackParameters() : this.standaloneClock.getPlaybackParameters();
    }

    public final long getPositionUs() {
        if (this.isUsingStandaloneClock) {
            return this.standaloneClock.getPositionUs();
        }
        C1987Oooo0oo oooo0oo = this.rendererClock;
        oooo0oo.getClass();
        return oooo0oo.getPositionUs();
    }
}
