package oOOO0O0O.oO0oOooo;

import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oo00O.C8553HISPj7KHQ7;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOooo.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C8533eyd3OXAZgV {
    private static final long BUFFER_END_RENDEZVOUS = 0;
    private static final long BUFFER_END_UNLIMITED = Long.MAX_VALUE;
    @NotNull
    private static final C8569OooOOOo CHANNEL_CLOSED = new C8569OooOOOo("CHANNEL_CLOSED");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo CLOSE_HANDLER_CLOSED = new C8569OooOOOo("CLOSE_HANDLER_CLOSED");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo CLOSE_HANDLER_INVOKED = new C8569OooOOOo("CLOSE_HANDLER_INVOKED");
    private static final int CLOSE_STATUS_ACTIVE = 0;
    private static final int CLOSE_STATUS_CANCELLATION_STARTED = 1;
    private static final int CLOSE_STATUS_CANCELLED = 3;
    private static final int CLOSE_STATUS_CLOSED = 2;
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo DONE_RCV = new C8569OooOOOo("DONE_RCV");
    private static final long EB_COMPLETED_COUNTER_MASK = 4611686018427387903L;
    private static final long EB_COMPLETED_PAUSE_EXPAND_BUFFERS_BIT = 4611686018427387904L;
    /* access modifiers changed from: private */
    public static final int EXPAND_BUFFER_COMPLETION_WAIT_ITERATIONS = C8553HISPj7KHQ7.cWbN6pumKk("kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations", 10000, 0, 0, 12);
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo FAILED = new C8569OooOOOo("FAILED");
    public static final int HISPj7KHQ7 = C8553HISPj7KHQ7.cWbN6pumKk("kotlinx.coroutines.bufferedChannel.segmentSize", 32, 0, 0, 12);
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo INTERRUPTED_RCV = new C8569OooOOOo("INTERRUPTED_RCV");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo INTERRUPTED_SEND = new C8569OooOOOo("INTERRUPTED_SEND");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo IN_BUFFER = new C8569OooOOOo("SHOULD_BUFFER");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo NO_CLOSE_CAUSE = new C8569OooOOOo("NO_CLOSE_CAUSE");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo NO_RECEIVE_RESULT = new C8569OooOOOo("NO_RECEIVE_RESULT");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8519OooO00o NULL_SEGMENT = new C8519OooO00o(-1, (C8519OooO00o) null, (HISPj7KHQ7) null, 0);
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo POISONED = new C8569OooOOOo("POISONED");
    private static final int RESULT_BUFFERED = 1;
    private static final int RESULT_CLOSED = 4;
    private static final int RESULT_FAILED = 5;
    private static final int RESULT_RENDEZVOUS = 0;
    private static final int RESULT_SUSPEND = 2;
    private static final int RESULT_SUSPEND_NO_WAITER = 3;
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo RESUMING_BY_EB = new C8569OooOOOo("RESUMING_BY_EB");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo RESUMING_BY_RCV = new C8569OooOOOo("S_RESUMING_BY_RCV");
    private static final int SENDERS_CLOSE_STATUS_SHIFT = 60;
    private static final long SENDERS_COUNTER_MASK = 1152921504606846975L;
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo SUSPEND = new C8569OooOOOo("SUSPEND");
    /* access modifiers changed from: private */
    @NotNull
    public static final C8569OooOOOo SUSPEND_NO_WAITER = new C8569OooOOOo("SUSPEND_NO_WAITER");
    public static final C8569OooOOOo Wja3o2vx62 = new C8569OooOOOo("BUFFERED");

    public static final boolean OooO(C8346OooO00o oooO00o, Object obj, Function1 function1) {
        C8569OooOOOo OooO00o = oooO00o.OooO00o(function1, obj);
        if (OooO00o == null) {
            return false;
        }
        oooO00o.OooOoo0(OooO00o);
        return true;
    }

    public static final C8569OooOOOo OooO0oo() {
        return CHANNEL_CLOSED;
    }
}
