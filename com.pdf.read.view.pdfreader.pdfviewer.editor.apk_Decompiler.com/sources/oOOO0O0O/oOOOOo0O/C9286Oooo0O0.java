package oOOO0O0O.oOOOOo0o;

import oOOO0O0O.oO0oooOO.C8769OooO00o;
import okhttp3.MediaType;
import okhttp3.RequestBody;

/* renamed from: oOOO0O0O.oOOOOo0o.Oooo0O0  reason: case insensitive filesystem */
public final class C9286Oooo0O0 extends RequestBody {
    private final MediaType contentType;
    private final RequestBody delegate;

    public C9286Oooo0O0(RequestBody requestBody, MediaType mediaType) {
        this.delegate = requestBody;
        this.contentType = mediaType;
    }

    public final long contentLength() {
        return this.delegate.contentLength();
    }

    public final MediaType contentType() {
        return this.contentType;
    }

    public final void writeTo(C8769OooO00o oooO00o) {
        this.delegate.writeTo(oooO00o);
    }
}
