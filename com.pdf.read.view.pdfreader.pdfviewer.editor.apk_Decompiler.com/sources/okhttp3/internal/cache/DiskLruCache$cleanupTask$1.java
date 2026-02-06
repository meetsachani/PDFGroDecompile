package okhttp3.internal.cache;

import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import okhttp3.internal.concurrent.Task;

public final class DiskLruCache$cleanupTask$1 extends Task {
    final /* synthetic */ DiskLruCache this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DiskLruCache$cleanupTask$1(DiskLruCache diskLruCache, String str) {
        super(str, false, 2, (C8263OyIbF7L6XB) null);
        this.this$0 = diskLruCache;
    }

    /* JADX WARNING: type inference failed for: r1v4, types: [java.lang.Object, oOOO0O0O.oO0oooOO.OooOooO] */
    /* JADX WARNING: Code restructure failed: missing block: B:18:?, code lost:
        r0.mostRecentRebuildFailed = true;
        r0.journalWriter = oOOO0O0O.o00O0O.SJowARcXwM.OooO0OO(new java.lang.Object());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003c, code lost:
        return -1;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:11:0x0019 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:17:0x002a */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public long runOnce() {
        /*
            r5 = this;
            okhttp3.internal.cache.DiskLruCache r0 = r5.this$0
            monitor-enter(r0)
            boolean r1 = r0.initialized     // Catch:{ all -> 0x0017 }
            r2 = -1
            if (r1 == 0) goto L_0x003b
            boolean r1 = r0.getClosed$okhttp()     // Catch:{ all -> 0x0017 }
            if (r1 == 0) goto L_0x0012
            goto L_0x003b
        L_0x0012:
            r1 = 1
            r0.trimToSize()     // Catch:{ IOException -> 0x0019 }
            goto L_0x001c
        L_0x0017:
            r1 = move-exception
            goto L_0x003d
        L_0x0019:
            r0.mostRecentTrimFailed = r1     // Catch:{ all -> 0x0017 }
        L_0x001c:
            boolean r4 = r0.journalRebuildRequired()     // Catch:{ IOException -> 0x002a }
            if (r4 == 0) goto L_0x0039
            r0.rebuildJournal$okhttp()     // Catch:{ IOException -> 0x002a }
            r4 = 0
            r0.redundantOpCount = r4     // Catch:{ IOException -> 0x002a }
            goto L_0x0039
        L_0x002a:
            r0.mostRecentRebuildFailed = r1     // Catch:{ all -> 0x0017 }
            oOOO0O0O.oO0oooOO.cWbN6pumKk r1 = new oOOO0O0O.oO0oooOO.cWbN6pumKk     // Catch:{ all -> 0x0017 }
            r1.<init>()     // Catch:{ all -> 0x0017 }
            oOOO0O0O.oO0oooOO.OooOoO r1 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0OO(r1)     // Catch:{ all -> 0x0017 }
            r0.journalWriter = r1     // Catch:{ all -> 0x0017 }
        L_0x0039:
            monitor-exit(r0)
            return r2
        L_0x003b:
            monitor-exit(r0)
            return r2
        L_0x003d:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.internal.cache.DiskLruCache$cleanupTask$1.runOnce():long");
    }
}
