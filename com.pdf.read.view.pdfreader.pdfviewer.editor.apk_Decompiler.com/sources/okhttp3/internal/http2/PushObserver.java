package okhttp3.internal.http2;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.io.IOException;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oooOO.C8770OooO0O0;
import org.jetbrains.annotations.NotNull;

public interface PushObserver {
    @NotNull
    public static final PushObserver CANCEL = new Companion.PushObserverCancel();
    @NotNull
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public static final class PushObserverCancel implements PushObserver {
            public boolean onData(int i, @NotNull C8770OooO0O0 oooO0O0, int i2, boolean z) throws IOException {
                C8255OooO0o0.OooOOO0(oooO0O0, "source");
                oooO0O0.skip((long) i2);
                return true;
            }

            public boolean onHeaders(int i, @NotNull List<Header> list, boolean z) {
                C8255OooO0o0.OooOOO0(list, "responseHeaders");
                return true;
            }

            public boolean onRequest(int i, @NotNull List<Header> list) {
                C8255OooO0o0.OooOOO0(list, "requestHeaders");
                return true;
            }

            public void onReset(int i, @NotNull ErrorCode errorCode) {
                C8255OooO0o0.OooOOO0(errorCode, IronSourceConstants.EVENTS_ERROR_CODE);
            }
        }

        private Companion() {
        }
    }

    boolean onData(int i, @NotNull C8770OooO0O0 oooO0O0, int i2, boolean z) throws IOException;

    boolean onHeaders(int i, @NotNull List<Header> list, boolean z);

    boolean onRequest(int i, @NotNull List<Header> list);

    void onReset(int i, @NotNull ErrorCode errorCode);
}
