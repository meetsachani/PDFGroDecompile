package oOOO0O0O.oO0oo0OO;

import java.util.concurrent.atomic.AtomicReferenceArray;
import oOOO0O0O.oO0oo00O.C8566OooOOO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

/* renamed from: oOOO0O0O.oO0oo0OO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C8594R7N8DF4OVS extends C8566OooOOO {
    private final /* synthetic */ AtomicReferenceArray acquirers = new AtomicReferenceArray(C8591BsUTWEAMAI.SEGMENT_SIZE);

    public C8594R7N8DF4OVS(long j, C8594R7N8DF4OVS r7n8df4ovs, int i) {
        super(j, r7n8df4ovs, i);
    }

    public final int OooO00o() {
        return C8591BsUTWEAMAI.SEGMENT_SIZE;
    }

    public final void OooO0O0(int i, C9869SJowARcXwM sJowARcXwM) {
        this.acquirers.set(i, C8591BsUTWEAMAI.CANCELLED);
        OooO0OO();
    }

    public final /* synthetic */ AtomicReferenceArray OooO0o0() {
        return this.acquirers;
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.o0000OO0 + ", hashCode=" + hashCode() + ']';
    }
}
