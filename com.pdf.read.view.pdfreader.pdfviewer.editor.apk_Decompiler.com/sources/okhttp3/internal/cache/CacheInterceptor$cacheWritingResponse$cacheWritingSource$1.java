package okhttp3.internal.cache;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8769OooO00o;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.Oooo0;
import oOOO0O0O.oO0oooOO.Oooo000;
import okhttp3.internal.Util;
import org.jetbrains.annotations.NotNull;

public final class CacheInterceptor$cacheWritingResponse$cacheWritingSource$1 implements Oooo000 {
    final /* synthetic */ C8769OooO00o $cacheBody;
    final /* synthetic */ CacheRequest $cacheRequest;
    final /* synthetic */ C8770OooO0O0 $source;
    private boolean cacheRequestClosed;

    public CacheInterceptor$cacheWritingResponse$cacheWritingSource$1(C8770OooO0O0 oooO0O0, CacheRequest cacheRequest, C8769OooO00o oooO00o) {
        this.$source = oooO0O0;
        this.$cacheRequest = cacheRequest;
        this.$cacheBody = oooO00o;
    }

    public void close() throws IOException {
        if (!this.cacheRequestClosed && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
            this.cacheRequestClosed = true;
            this.$cacheRequest.abort();
        }
        this.$source.close();
    }

    public long read(@NotNull C8803OyIbF7L6XB oyIbF7L6XB, long j) throws IOException {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        try {
            long read = this.$source.read(oyIbF7L6XB, j);
            if (read == -1) {
                if (!this.cacheRequestClosed) {
                    this.cacheRequestClosed = true;
                    this.$cacheBody.close();
                }
                return -1;
            }
            C8803OyIbF7L6XB oyIbF7L6XB2 = oyIbF7L6XB;
            oyIbF7L6XB2.OyIbF7L6XB(oyIbF7L6XB.o000oOoO() - read, this.$cacheBody.HISPj7KHQ7(), read);
            this.$cacheBody.OooOOo();
            return read;
        } catch (IOException e) {
            if (!this.cacheRequestClosed) {
                this.cacheRequestClosed = true;
                this.$cacheRequest.abort();
            }
            throw e;
        }
    }

    @NotNull
    public Oooo0 timeout() {
        return this.$source.timeout();
    }
}
