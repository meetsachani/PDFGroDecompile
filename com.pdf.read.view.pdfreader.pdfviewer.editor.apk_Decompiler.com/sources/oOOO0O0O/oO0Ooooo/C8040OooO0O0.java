package oOOO0O0O.oO0OoooO;

import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OoooO.OooO0O0  reason: case insensitive filesystem */
public final class C8040OooO0O0 extends ResponseBody {
    private final long contentLength;
    @Nullable
    private final MediaType contentType;

    public C8040OooO0O0(@Nullable MediaType mediaType, long j) {
        this.contentType = mediaType;
        this.contentLength = j;
    }

    public long contentLength() {
        return this.contentLength;
    }

    @Nullable
    public MediaType contentType() {
        return this.contentType;
    }

    @NotNull
    public C8770OooO0O0 source() {
        throw new IllegalStateException("Cannot read raw response body of a converted body.");
    }
}
