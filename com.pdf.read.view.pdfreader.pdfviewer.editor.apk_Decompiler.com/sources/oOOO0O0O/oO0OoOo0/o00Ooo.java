package oOOO0O0O.oO0oOoO0;

import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.OyIbF7L6XB;
import oOOO0O0O.oOo00OoO.C9865HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class o00Ooo extends C9865HISPj7KHQ7 implements C8395OoooOoO {
    @NotNull
    private static final String message = "NonCancellable can be used only as an argument for 'withContext', direct usages of its API are prohibited";
    public static final o00Ooo o0000OO0 = new C9865HISPj7KHQ7(C8362OooOOo0.o0000OO);

    public final C8378Oooo000 OooOOOo(boolean z, boolean z2, Function1 function1) {
        return C8413o00o0O.o0000OO0;
    }

    public final CancellationException OooOOoo() {
        throw new IllegalStateException("This job is always active");
    }

    public final C8350OooO0o OooOo0o(OyIbF7L6XB oyIbF7L6XB) {
        return C8413o00o0O.o0000OO0;
    }

    public final C8378Oooo000 Oooo000(Function1 function1) {
        return C8413o00o0O.o0000OO0;
    }

    public final Object OoooOoO(C9872eyd3OXAZgV eyd3oxazgv) {
        throw new UnsupportedOperationException("This job is always active");
    }

    public final void Wja3o2vx62(CancellationException cancellationException) {
    }

    public final C8395OoooOoO getParent() {
        return null;
    }

    public final boolean isActive() {
        return true;
    }

    public final boolean o00000o0() {
        return false;
    }

    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }
}
