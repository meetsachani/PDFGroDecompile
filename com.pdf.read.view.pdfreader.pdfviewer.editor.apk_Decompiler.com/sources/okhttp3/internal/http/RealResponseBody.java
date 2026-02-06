package okhttp3.internal.http;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class RealResponseBody extends ResponseBody {
    private final long contentLength;
    @Nullable
    private final String contentTypeString;
    @NotNull
    private final C8770OooO0O0 source;

    public RealResponseBody(@Nullable String str, long j, @NotNull C8770OooO0O0 oooO0O0) {
        C8255OooO0o0.OooOOO0(oooO0O0, "source");
        this.contentTypeString = str;
        this.contentLength = j;
        this.source = oooO0O0;
    }

    public long contentLength() {
        return this.contentLength;
    }

    @Nullable
    public MediaType contentType() {
        String str = this.contentTypeString;
        if (str == null) {
            return null;
        }
        return MediaType.Companion.parse(str);
    }

    @NotNull
    public C8770OooO0O0 source() {
        return this.source;
    }
}
