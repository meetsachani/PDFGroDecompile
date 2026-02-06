package oOOO0O0O.oOo0000O;

import oOOO0O0O.o0ooO00O.C6668Wja3o2vx62;

/* renamed from: oOOO0O0O.oOo0000O.o00O0o00  reason: case insensitive filesystem */
public final class C9724o00O0o00 {
    private static final C9721o00O0OoO DEFAULT_FACTORY = new C9721o00O0OoO();
    private C9722o00O0Ooo flowControlWindowReader;
    private long keepAlivesSent;
    private long lastLocalStreamCreatedTimeNanos;
    private volatile long lastMessageReceivedTimeNanos;
    private long lastMessageSentTimeNanos;
    private long lastRemoteStreamCreatedTimeNanos;
    private final C9668o0000oo messagesReceived = o00O0O00.HISPj7KHQ7();
    private long messagesSent;
    private long streamsFailed;
    private long streamsStarted;
    private long streamsSucceeded;
    private final oo0oOO0 timeProvider;

    public C9724o00O0o00(oo0oOO0 oo0ooo0) {
        this.timeProvider = oo0ooo0;
    }

    public static C9721o00O0OoO HISPj7KHQ7() {
        return DEFAULT_FACTORY;
    }

    public final void BsUTWEAMAI(int i) {
        if (i != 0) {
            this.messagesSent += (long) i;
            this.lastMessageSentTimeNanos = ((C9674o000O0oo) this.timeProvider).OooO0o();
        }
    }

    public final void DxDJysLV5r() {
        this.messagesReceived.HISPj7KHQ7();
        this.lastMessageReceivedTimeNanos = ((C9674o000O0oo) this.timeProvider).OooO0o();
    }

    public final void R7N8DF4OVS(boolean z) {
        if (z) {
            this.streamsSucceeded++;
        } else {
            this.streamsFailed++;
        }
    }

    public final void Wja3o2vx62() {
        this.keepAlivesSent++;
    }

    public final void cWbN6pumKk(C6668Wja3o2vx62 wja3o2vx62) {
        this.flowControlWindowReader = wja3o2vx62;
    }

    public final void eyd3OXAZgV() {
        this.streamsStarted++;
        this.lastLocalStreamCreatedTimeNanos = ((C9674o000O0oo) this.timeProvider).OooO0o();
    }
}
