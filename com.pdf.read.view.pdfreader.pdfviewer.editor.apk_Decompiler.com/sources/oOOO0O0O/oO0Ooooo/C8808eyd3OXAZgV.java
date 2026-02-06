package oOOO0O0O.oO0oooOO;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oooOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8808eyd3OXAZgV {
    public static C8804R7N8DF4OVS HISPj7KHQ7() {
        C8804R7N8DF4OVS access$getHead$cp = C8804R7N8DF4OVS.head;
        C8255OooO0o0.OooOO0(access$getHead$cp);
        C8804R7N8DF4OVS access$getNext$p = access$getHead$cp.next;
        if (access$getNext$p == null) {
            long nanoTime = System.nanoTime();
            C8804R7N8DF4OVS.condition.await(C8804R7N8DF4OVS.IDLE_TIMEOUT_MILLIS, TimeUnit.MILLISECONDS);
            C8804R7N8DF4OVS access$getHead$cp2 = C8804R7N8DF4OVS.head;
            C8255OooO0o0.OooOO0(access$getHead$cp2);
            if (access$getHead$cp2.next != null || System.nanoTime() - nanoTime < C8804R7N8DF4OVS.IDLE_TIMEOUT_NANOS) {
                return null;
            }
            return C8804R7N8DF4OVS.head;
        }
        long access$remainingNanos = C8804R7N8DF4OVS.access$remainingNanos(access$getNext$p, System.nanoTime());
        if (access$remainingNanos > 0) {
            C8804R7N8DF4OVS.condition.await(access$remainingNanos, TimeUnit.NANOSECONDS);
            return null;
        }
        C8804R7N8DF4OVS access$getHead$cp3 = C8804R7N8DF4OVS.head;
        C8255OooO0o0.OooOO0(access$getHead$cp3);
        access$getHead$cp3.next = access$getNext$p.next;
        access$getNext$p.next = null;
        return access$getNext$p;
    }
}
