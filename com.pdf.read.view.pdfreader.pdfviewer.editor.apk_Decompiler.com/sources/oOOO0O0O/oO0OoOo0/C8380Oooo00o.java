package oOOO0O0O.oO0oOoO0;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.Oooo00o  reason: case insensitive filesystem */
public final class C8380Oooo00o extends C8398Ooooo0o {
    @NotNull
    private final C8378Oooo000 handle;

    public C8380Oooo00o(C8378Oooo000 oooo000) {
        this.handle = oooo000;
    }

    public final void OooO0o0(Throwable th) {
        this.handle.dispose();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        OooO0o0((Throwable) obj);
        return Unit.INSTANCE;
    }
}
