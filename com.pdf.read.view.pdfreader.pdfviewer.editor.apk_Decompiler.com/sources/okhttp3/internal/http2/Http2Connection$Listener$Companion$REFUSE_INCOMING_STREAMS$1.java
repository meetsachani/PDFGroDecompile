package okhttp3.internal.http2;

import java.io.IOException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import okhttp3.internal.http2.Http2Connection;
import org.jetbrains.annotations.NotNull;

public final class Http2Connection$Listener$Companion$REFUSE_INCOMING_STREAMS$1 extends Http2Connection.Listener {
    public void onStream(@NotNull Http2Stream http2Stream) throws IOException {
        C8255OooO0o0.OooOOO0(http2Stream, "stream");
        http2Stream.close(ErrorCode.REFUSED_STREAM, (IOException) null);
    }
}
