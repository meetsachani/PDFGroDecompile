package oOOO0O0O.oO0oOoO0;

import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.Oooo00O  reason: case insensitive filesystem */
public final class C8379Oooo00O extends C8406OyIbF7L6XB {
    @NotNull
    private final C8378Oooo000 handle;

    public C8379Oooo00O(C8378Oooo000 oooo000) {
        this.handle = oooo000;
    }

    public final void BsUTWEAMAI(Throwable th) {
        this.handle.dispose();
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        BsUTWEAMAI((Throwable) obj);
        return Unit.INSTANCE;
    }

    public final String toString() {
        return "DisposeOnCancel[" + this.handle + ']';
    }
}
