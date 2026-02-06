package oOOO0O0O.o0OOOooO;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped$Reason;

/* renamed from: oOOO0O0O.o0OOOooO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4114BsUTWEAMAI {
    private long events_dropped_count_ = 0;
    private LogEventDropped$Reason reason_ = LogEventDropped$Reason.REASON_UNKNOWN;

    public final C4121R7N8DF4OVS HISPj7KHQ7() {
        return new C4121R7N8DF4OVS(this.events_dropped_count_, this.reason_);
    }

    public final void Wja3o2vx62(long j) {
        this.events_dropped_count_ = j;
    }

    public final void eyd3OXAZgV(LogEventDropped$Reason logEventDropped$Reason) {
        this.reason_ = logEventDropped$Reason;
    }
}
