package kotlinx.coroutines.flow;

import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.DxDJysLV5r;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOoo.C8439OooO0o0;
import oOOO0O0O.oO0oOoo0.C8462OooOOo0;
import oOOO0O0O.oO0oOoo0.C8465OooOo0;
import oOOO0O0O.oO0oOoo0.C8500OooooOO;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: kotlinx.coroutines.flow.OooOo0O  reason: case insensitive filesystem */
public final class C7030OooOo0O implements C8500OooooOO {
    /* access modifiers changed from: private */
    public final long replayExpiration;
    /* access modifiers changed from: private */
    public final long stopTimeout;

    public C7030OooOo0O(long j, long j2) {
        this.stopTimeout = j;
        this.replayExpiration = j2;
        if (j < 0) {
            throw new IllegalArgumentException(C0810OooO0o.OooO0oO("stopTimeout(", " ms) cannot be negative", j).toString());
        } else if (j2 < 0) {
            throw new IllegalArgumentException(C0810OooO0o.OooO0oO("replayExpiration(", " ms) cannot be negative", j2).toString());
        }
    }

    public final C8507R7N8DF4OVS HISPj7KHQ7(C8439OooO0o0 oooO0o0) {
        StartedWhileSubscribed$command$1 startedWhileSubscribed$command$1 = new StartedWhileSubscribed$command$1(this, (C9872eyd3OXAZgV<? super StartedWhileSubscribed$command$1>) null);
        int i = C8465OooOo0.HISPj7KHQ7;
        return OyIbF7L6XB.HISPj7KHQ7(new C8462OooOOo0(new DxDJysLV5r(startedWhileSubscribed$command$1, oooO0o0, EmptyCoroutineContext.INSTANCE, -2, BufferOverflow.SUSPEND), new StartedWhileSubscribed$command$2((C9872eyd3OXAZgV<? super StartedWhileSubscribed$command$2>) null), 0));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7030OooOo0O) {
            C7030OooOo0O oooOo0O = (C7030OooOo0O) obj;
            return this.stopTimeout == oooOo0O.stopTimeout && this.replayExpiration == oooOo0O.replayExpiration;
        }
    }

    public final int hashCode() {
        return Long.hashCode(this.replayExpiration) + (Long.hashCode(this.stopTimeout) * 31);
    }

    public final String toString() {
        ListBuilder listBuilder = new ListBuilder(2);
        if (this.stopTimeout > 0) {
            listBuilder.add("stopTimeout=" + this.stopTimeout + "ms");
        }
        if (this.replayExpiration < Long.MAX_VALUE) {
            listBuilder.add("replayExpiration=" + this.replayExpiration + "ms");
        }
        return OooOOO0.OooO0OO(new StringBuilder("SharingStarted.WhileSubscribed("), OooOO0.o0000O0O(listBuilder.build(), (CharSequence) null, (String) null, (String) null, (Function1) null, 63), ')');
    }
}
