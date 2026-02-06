package oOOO0O0O.oOOOOo0o;

import java.io.IOException;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okhttp3.MediaType;
import okhttp3.ResponseBody;

/* renamed from: oOOO0O0O.oOOOOo0o.OooOO0o  reason: case insensitive filesystem */
public final class C9268OooOO0o extends ResponseBody {
    private final ResponseBody delegate;
    private final C8770OooO0O0 delegateSource;
    public IOException o0000OO0;

    public C9268OooOO0o(ResponseBody responseBody) {
        this.delegate = responseBody;
        this.delegateSource = SJowARcXwM.OooO0Oo(new OooOO0O(this, responseBody.source()));
    }

    public final void close() {
        this.delegate.close();
    }

    public final long contentLength() {
        return this.delegate.contentLength();
    }

    public final MediaType contentType() {
        return this.delegate.contentType();
    }

    public final C8770OooO0O0 source() {
        return this.delegateSource;
    }
}
