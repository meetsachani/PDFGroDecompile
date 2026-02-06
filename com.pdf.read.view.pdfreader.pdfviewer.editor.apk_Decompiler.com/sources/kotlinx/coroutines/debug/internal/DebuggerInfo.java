package kotlinx.coroutines.debug.internal;

import java.io.Serializable;
import java.util.List;
import oOOO0O0O.oO0oOoO0.C8363OooOOoo;
import oOOO0O0O.oO0oOoO0.C8366OooOo00;
import oOOO0O0O.oO0oOoOo.C8432R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9863BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9864DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class DebuggerInfo implements Serializable {
    @Nullable
    private final Long coroutineId = null;
    @Nullable
    private final String dispatcher;
    @NotNull
    private final List<StackTraceElement> lastObservedStackTrace;
    @Nullable
    private final String lastObservedThreadName;
    @Nullable
    private final String lastObservedThreadState;
    @Nullable
    private final String name;
    private final long sequenceNumber;
    @NotNull
    private final String state;

    public DebuggerInfo(@NotNull C8432R7N8DF4OVS r7n8df4ovs, @NotNull C9869SJowARcXwM sJowARcXwM) {
        C8363OooOOoo oooOOoo = (C8363OooOOoo) sJowARcXwM.get(C8363OooOOoo.o0000OO0);
        C9863BsUTWEAMAI bsUTWEAMAI = (C9863BsUTWEAMAI) sJowARcXwM.get(C9864DxDJysLV5r.o0000OO0);
        this.dispatcher = bsUTWEAMAI != null ? bsUTWEAMAI.toString() : null;
        C8366OooOo00 oooOo00 = (C8366OooOo00) sJowARcXwM.get(C8366OooOo00.o0000OO0);
        this.name = oooOo00 != null ? oooOo00.OooO0O0() : null;
        throw null;
    }

    @Nullable
    public final Long getCoroutineId() {
        return this.coroutineId;
    }

    @Nullable
    public final String getDispatcher() {
        return this.dispatcher;
    }

    @NotNull
    public final List<StackTraceElement> getLastObservedStackTrace() {
        return this.lastObservedStackTrace;
    }

    @Nullable
    public final String getLastObservedThreadName() {
        return this.lastObservedThreadName;
    }

    @Nullable
    public final String getLastObservedThreadState() {
        return this.lastObservedThreadState;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    public final long getSequenceNumber() {
        return this.sequenceNumber;
    }

    @NotNull
    public final String getState() {
        return this.state;
    }
}
