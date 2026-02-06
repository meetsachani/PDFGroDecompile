package okhttp3.internal.cache;

import kotlin.Unit;
import oOOO0O0O.oO0oooOO.C8779OooOO0o;
import oOOO0O0O.oO0oooOO.Oooo000;
import okhttp3.internal.cache.DiskLruCache;

public final class DiskLruCache$Entry$newSource$1 extends C8779OooOO0o {
    final /* synthetic */ Oooo000 $fileSource;
    private boolean closed;
    final /* synthetic */ DiskLruCache this$0;
    final /* synthetic */ DiskLruCache.Entry this$1;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DiskLruCache$Entry$newSource$1(Oooo000 oooo000, DiskLruCache diskLruCache, DiskLruCache.Entry entry) {
        super(oooo000);
        this.$fileSource = oooo000;
        this.this$0 = diskLruCache;
        this.this$1 = entry;
    }

    public void close() {
        super.close();
        if (!this.closed) {
            this.closed = true;
            DiskLruCache diskLruCache = this.this$0;
            DiskLruCache.Entry entry = this.this$1;
            synchronized (diskLruCache) {
                try {
                    entry.setLockingSourceCount$okhttp(entry.getLockingSourceCount$okhttp() - 1);
                    if (entry.getLockingSourceCount$okhttp() == 0 && entry.getZombie$okhttp()) {
                        diskLruCache.removeEntry$okhttp(entry);
                    }
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
