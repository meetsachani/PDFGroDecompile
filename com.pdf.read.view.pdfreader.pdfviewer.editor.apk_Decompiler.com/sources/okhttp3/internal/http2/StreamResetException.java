package okhttp3.internal.http2;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class StreamResetException extends IOException {
    @NotNull
    public final ErrorCode errorCode;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public StreamResetException(@NotNull ErrorCode errorCode2) {
        super(C8255OooO0o0.OoooOoO(errorCode2, "stream was reset: "));
        C8255OooO0o0.OooOOO0(errorCode2, IronSourceConstants.EVENTS_ERROR_CODE);
        this.errorCode = errorCode2;
    }
}
