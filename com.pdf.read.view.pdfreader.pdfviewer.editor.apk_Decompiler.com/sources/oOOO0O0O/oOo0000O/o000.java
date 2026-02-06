package oOOO0O0O.oOo0000O;

import io.grpc.internal.OooO00o;
import java.lang.ref.ReferenceQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Logger;

public final class o000 extends o0OoOo0 {
    /* access modifiers changed from: private */
    public static final Logger logger = Logger.getLogger(o000.class.getName());
    private static final ReferenceQueue<o000> refqueue = new ReferenceQueue<>();
    private static final ConcurrentMap<C9670o0000ooO, C9670o0000ooO> refs = new ConcurrentHashMap();
    private final C9670o0000ooO phantom;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public o000(OooO00o oooO00o) {
        super(oooO00o);
        ReferenceQueue<o000> referenceQueue = refqueue;
        ConcurrentMap<C9670o0000ooO, C9670o0000ooO> concurrentMap = refs;
        this.phantom = new C9670o0000ooO(this, oooO00o, referenceQueue, concurrentMap);
    }
}
