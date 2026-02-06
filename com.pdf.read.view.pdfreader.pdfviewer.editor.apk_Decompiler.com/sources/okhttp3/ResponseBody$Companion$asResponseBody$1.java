package okhttp3;

import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ResponseBody$Companion$asResponseBody$1 extends ResponseBody {
    final /* synthetic */ long $contentLength;
    final /* synthetic */ MediaType $contentType;
    final /* synthetic */ C8770OooO0O0 $this_asResponseBody;

    public ResponseBody$Companion$asResponseBody$1(MediaType mediaType, long j, C8770OooO0O0 oooO0O0) {
        this.$contentType = mediaType;
        this.$contentLength = j;
        this.$this_asResponseBody = oooO0O0;
    }

    public long contentLength() {
        return this.$contentLength;
    }

    @Nullable
    public MediaType contentType() {
        return this.$contentType;
    }

    @NotNull
    public C8770OooO0O0 source() {
        return this.$this_asResponseBody;
    }
}
