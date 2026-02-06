package androidx.compose.foundation.gestures;

import java.util.concurrent.CancellationException;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;

public final class GestureCancellationException extends CancellationException {
    public static final int $stable = 0;

    public GestureCancellationException() {
        this((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    public GestureCancellationException(String str) {
        super(str);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ GestureCancellationException(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : str);
    }
}
