package oOOO0O0O.o0Oo0Oo;

import android.os.SystemClock;
import oOOO0O0O.o0OOo0O.o00Ooo;

public final class Oooo000 implements C4633OooOOo {
    private long baseElapsedMs;
    private long baseUs;
    private final C4652eyd3OXAZgV clock;
    private o00Ooo playbackParameters = o00Ooo.o0000OOO;
    private boolean started;

    public Oooo000(C4646Oooo00O oooo00O) {
        this.clock = oooo00O;
    }

    public final void DxDJysLV5r() {
        if (this.started) {
            HISPj7KHQ7(getPositionUs());
            this.started = false;
        }
    }

    public final void HISPj7KHQ7(long j) {
        this.baseUs = j;
        if (this.started) {
            ((C4646Oooo00O) this.clock).getClass();
            this.baseElapsedMs = SystemClock.elapsedRealtime();
        }
    }

    public final void Wja3o2vx62() {
        if (!this.started) {
            ((C4646Oooo00O) this.clock).getClass();
            this.baseElapsedMs = SystemClock.elapsedRealtime();
            this.started = true;
        }
    }

    public final void eyd3OXAZgV(o00Ooo o00ooo) {
        if (this.started) {
            HISPj7KHQ7(getPositionUs());
        }
        this.playbackParameters = o00ooo;
    }

    public final o00Ooo getPlaybackParameters() {
        return this.playbackParameters;
    }

    public final long getPositionUs() {
        long j = this.baseUs;
        if (!this.started) {
            return j;
        }
        ((C4646Oooo00O) this.clock).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.baseElapsedMs;
        o00Ooo o00ooo = this.playbackParameters;
        return j + (o00ooo.o0000OO0 == 1.0f ? C4650Oooo0o0.OooOo00(elapsedRealtime) : o00ooo.HISPj7KHQ7(elapsedRealtime));
    }
}
