package oOOO0O0O.oOo0000O;

import io.grpc.internal.OooO00o;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.LogRecord;

/* renamed from: oOOO0O0O.oOo0000O.o0000ooO  reason: case insensitive filesystem */
public final class C9670o0000ooO extends WeakReference {
    private static final String ALLOCATION_SITE_PROPERTY_NAME = "io.grpc.ManagedChannel.enableAllocationTracking";
    private static final boolean ENABLE_ALLOCATION_TRACKING = Boolean.parseBoolean(System.getProperty(ALLOCATION_SITE_PROPERTY_NAME, "true"));
    private static final RuntimeException missingCallSite;
    private final Reference<RuntimeException> allocationSite;
    private final String channelStr;
    private final ReferenceQueue<o000> refqueue;
    private final ConcurrentMap<C9670o0000ooO, C9670o0000ooO> refs;
    private final AtomicBoolean shutdown = new AtomicBoolean();

    static {
        RuntimeException runtimeException = new RuntimeException("ManagedChannel allocation site not recorded.  Set -Dio.grpc.ManagedChannel.enableAllocationTracking=true to enable it");
        runtimeException.setStackTrace(new StackTraceElement[0]);
        missingCallSite = runtimeException;
    }

    public C9670o0000ooO(o000 o000, OooO00o oooO00o, ReferenceQueue referenceQueue, ConcurrentMap concurrentMap) {
        super(o000, referenceQueue);
        this.allocationSite = new SoftReference(ENABLE_ALLOCATION_TRACKING ? new RuntimeException("ManagedChannel allocation site") : missingCallSite);
        this.channelStr = oooO00o.toString();
        this.refqueue = referenceQueue;
        this.refs = concurrentMap;
        concurrentMap.put(this, this);
        HISPj7KHQ7(referenceQueue);
    }

    public static void HISPj7KHQ7(ReferenceQueue referenceQueue) {
        while (true) {
            C9670o0000ooO o0000ooo = (C9670o0000ooO) referenceQueue.poll();
            if (o0000ooo != null) {
                RuntimeException runtimeException = o0000ooo.allocationSite.get();
                super.clear();
                o0000ooo.refs.remove(o0000ooo);
                o0000ooo.allocationSite.clear();
                if (!o0000ooo.shutdown.get()) {
                    Level level = Level.SEVERE;
                    if (o000.logger.isLoggable(level)) {
                        LogRecord logRecord = new LogRecord(level, "*~*~*~ Previous channel {0} was garbage collected without being shut down! ~*~*~*" + System.getProperty("line.separator") + "    Make sure to call shutdown()/shutdownNow()");
                        logRecord.setLoggerName(o000.logger.getName());
                        logRecord.setParameters(new Object[]{o0000ooo.channelStr});
                        logRecord.setThrown(runtimeException);
                        o000.logger.log(logRecord);
                    }
                }
            } else {
                return;
            }
        }
    }

    public final void clear() {
        super.clear();
        this.refs.remove(this);
        this.allocationSite.clear();
        HISPj7KHQ7(this.refqueue);
    }
}
