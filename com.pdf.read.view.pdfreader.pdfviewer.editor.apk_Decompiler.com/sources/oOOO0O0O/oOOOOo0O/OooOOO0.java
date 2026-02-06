package oOOO0O0O.oOOOOo0o;

import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okhttp3.MediaType;
import okhttp3.ResponseBody;

public final class OooOOO0 extends ResponseBody {
    private final long contentLength;
    private final MediaType contentType;

    public OooOOO0(MediaType mediaType, long j) {
        this.contentType = mediaType;
        this.contentLength = j;
    }

    public final long contentLength() {
        return this.contentLength;
    }

    public final MediaType contentType() {
        return this.contentType;
    }

    public final C8770OooO0O0 source() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
