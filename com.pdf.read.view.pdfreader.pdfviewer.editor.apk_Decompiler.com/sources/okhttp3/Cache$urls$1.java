package okhttp3;

import java.util.Iterator;
import java.util.NoSuchElementException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import okhttp3.internal.cache.DiskLruCache;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class Cache$urls$1 implements Iterator<String>, C8271HISPj7KHQ7 {
    private boolean canRemove;
    @NotNull
    private final Iterator<DiskLruCache.Snapshot> delegate;
    @Nullable
    private String nextUrl;
    final /* synthetic */ Cache this$0;

    public Cache$urls$1(Cache cache) {
        this.this$0 = cache;
        this.delegate = cache.getCache$okhttp().snapshots();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0036, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0037, code lost:
        continue;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:?, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x003a, code lost:
        throw r4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:?, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean hasNext() {
        /*
            r6 = this;
            java.lang.String r0 = r6.nextUrl
            r1 = 1
            if (r0 == 0) goto L_0x0006
            return r1
        L_0x0006:
            r0 = 0
            r6.canRemove = r0
        L_0x0009:
            java.util.Iterator<okhttp3.internal.cache.DiskLruCache$Snapshot> r2 = r6.delegate
            boolean r2 = r2.hasNext()
            if (r2 == 0) goto L_0x003b
            java.util.Iterator<okhttp3.internal.cache.DiskLruCache$Snapshot> r2 = r6.delegate     // Catch:{ IOException -> 0x0009 }
            java.lang.Object r2 = r2.next()     // Catch:{ IOException -> 0x0009 }
            java.io.Closeable r2 = (java.io.Closeable) r2     // Catch:{ IOException -> 0x0009 }
            r3 = r2
            okhttp3.internal.cache.DiskLruCache$Snapshot r3 = (okhttp3.internal.cache.DiskLruCache.Snapshot) r3     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oO0oooOO.Oooo000 r3 = r3.getSource(r0)     // Catch:{ all -> 0x0034 }
            oOOO0O0O.oO0oooOO.OooOoOO r3 = oOOO0O0O.o00O0O.SJowARcXwM.OooO0Oo(r3)     // Catch:{ all -> 0x0034 }
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            java.lang.String r3 = r3.OooOo0(r4)     // Catch:{ all -> 0x0034 }
            r6.nextUrl = r3     // Catch:{ all -> 0x0034 }
            r3 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r3)     // Catch:{ IOException -> 0x0009 }
            return r1
        L_0x0034:
            r3 = move-exception
            throw r3     // Catch:{ all -> 0x0036 }
        L_0x0036:
            r4 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r2, r3)     // Catch:{ IOException -> 0x0009 }
            throw r4     // Catch:{ IOException -> 0x0009 }
        L_0x003b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Cache$urls$1.hasNext():boolean");
    }

    public void remove() {
        if (this.canRemove) {
            this.delegate.remove();
            return;
        }
        throw new IllegalStateException("remove() before next()".toString());
    }

    @NotNull
    public String next() {
        if (hasNext()) {
            String str = this.nextUrl;
            C8255OooO0o0.OooOO0(str);
            this.nextUrl = null;
            this.canRemove = true;
            return str;
        }
        throw new NoSuchElementException();
    }
}
