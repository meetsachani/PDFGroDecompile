package oOOO0O0O.oOo0000O;

/* renamed from: oOOO0O0O.oOo0000O.OooOOo  reason: case insensitive filesystem */
public final class C9608OooOOo {
    private final C9668o0000oo callsFailed = o00O0O00.HISPj7KHQ7();
    private final C9668o0000oo callsStarted = o00O0O00.HISPj7KHQ7();
    private final C9668o0000oo callsSucceeded = o00O0O00.HISPj7KHQ7();
    private volatile long lastCallStartedNanos;
    private final oo0oOO0 timeProvider;

    public C9608OooOOo(oo0oOO0 oo0ooo0) {
        this.timeProvider = oo0ooo0;
    }

    public final void HISPj7KHQ7(boolean z) {
        if (z) {
            this.callsSucceeded.HISPj7KHQ7();
        } else {
            this.callsFailed.HISPj7KHQ7();
        }
    }

    public final void Wja3o2vx62() {
        this.callsStarted.HISPj7KHQ7();
        this.lastCallStartedNanos = ((C9674o000O0oo) this.timeProvider).OooO0o();
    }
}
