package androidx.compose.ui.input.pointer;

import java.util.concurrent.CancellationException;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public final class PointerEventTimeoutCancellationException extends CancellationException {
    public static final int $stable = 0;

    public PointerEventTimeoutCancellationException(long j) {
        super(C0810OooO0o.OooO0oO("Timed out waiting for ", " ms", j));
    }
}
