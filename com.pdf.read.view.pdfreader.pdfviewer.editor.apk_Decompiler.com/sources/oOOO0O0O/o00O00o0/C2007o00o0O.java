package oOOO0O0O.o00O00o0;

import android.os.SystemClock;
import oOOO0O0O.o00O000.C1887Oooo00o;
import oOOO0O0O.o00O00O.C1914OooOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.Wja3o2vx62;

/* renamed from: oOOO0O0O.o00O00o0.o00o0O  reason: case insensitive filesystem */
public final class C2007o00o0O implements C1987Oooo0oo {
    private long baseElapsedMs;
    private long baseUs;
    private final Wja3o2vx62 clock;
    private C1887Oooo00o playbackParameters = C1887Oooo00o.eyd3OXAZgV;
    private boolean started;

    public C2007o00o0O(C1914OooOOo oooOOo) {
        this.clock = oooOOo;
    }

    public final void HISPj7KHQ7(long j) {
        this.baseUs = j;
        if (this.started) {
            ((C1914OooOOo) this.clock).getClass();
            this.baseElapsedMs = SystemClock.elapsedRealtime();
        }
    }

    public final void OyIbF7L6XB(C1887Oooo00o oooo00o) {
        if (this.started) {
            HISPj7KHQ7(getPositionUs());
        }
        this.playbackParameters = oooo00o;
    }

    public final void Wja3o2vx62() {
        if (!this.started) {
            ((C1914OooOOo) this.clock).getClass();
            this.baseElapsedMs = SystemClock.elapsedRealtime();
            this.started = true;
        }
    }

    public final void eyd3OXAZgV() {
        if (this.started) {
            HISPj7KHQ7(getPositionUs());
            this.started = false;
        }
    }

    public final C1887Oooo00o getPlaybackParameters() {
        return this.playbackParameters;
    }

    public final long getPositionUs() {
        long j = this.baseUs;
        if (!this.started) {
            return j;
        }
        ((C1914OooOOo) this.clock).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.baseElapsedMs;
        C1887Oooo00o oooo00o = this.playbackParameters;
        return j + (oooo00o.HISPj7KHQ7 == 1.0f ? C1919OooOo0o.OooOo0O(elapsedRealtime) : oooo00o.HISPj7KHQ7(elapsedRealtime));
    }
}
