package oOOO0O0O.oO0OoooO;

import java.io.IOException;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import okhttp3.MediaType;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0OoooO.OooO00o  reason: case insensitive filesystem */
public final class C8039OooO00o extends ResponseBody {
    @NotNull
    private final ResponseBody delegate;
    @NotNull
    private final C8770OooO0O0 delegateSource;
    @Nullable
    private IOException thrownException;

    public C8039OooO00o(@NotNull ResponseBody responseBody) {
        C8255OooO0o0.OooOOO0(responseBody, "delegate");
        this.delegate = responseBody;
        this.delegateSource = SJowARcXwM.OooO0Oo(new C8054OyIbF7L6XB(this, responseBody.source()));
    }

    public void close() {
        this.delegate.close();
    }

    public long contentLength() {
        return this.delegate.contentLength();
    }

    @Nullable
    public MediaType contentType() {
        return this.delegate.contentType();
    }

    @Nullable
    public final IOException getThrownException() {
        return this.thrownException;
    }

    public final void setThrownException(@Nullable IOException iOException) {
        this.thrownException = iOException;
    }

    @NotNull
    public C8770OooO0O0 source() {
        return this.delegateSource;
    }

    public final void throwIfCaught() throws IOException {
        IOException iOException = this.thrownException;
        if (iOException != null) {
            throw iOException;
        }
    }
}
