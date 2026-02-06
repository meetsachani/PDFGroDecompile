package oOOO0O0O.oO0oOoO0;

import kotlin.Unit;
import kotlinx.coroutines.OyIbF7L6XB;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oOoO0.OooooOO  reason: case insensitive filesystem */
public final class C8400OooooOO extends C8398Ooooo0o {
    @NotNull
    private final C8352OooO0oO child;
    @NotNull
    private final OyIbF7L6XB parent;
    @Nullable
    private final Object proposedUpdate;
    @NotNull
    private final C8401OooooOo state;

    public C8400OooooOO(OyIbF7L6XB oyIbF7L6XB, C8401OooooOo oooooOo, C8352OooO0oO oooO0oO, Object obj) {
        this.parent = oyIbF7L6XB;
        this.state = oooooOo;
        this.child = oooO0oO;
        this.proposedUpdate = obj;
    }

    public final void OooO0o0(Throwable th) {
        OyIbF7L6XB oyIbF7L6XB = this.parent;
        C8401OooooOo oooooOo = this.state;
        C8352OooO0oO oooO0oO = this.child;
        Object obj = this.proposedUpdate;
        oyIbF7L6XB.getClass();
        C8352OooO0oO OoooOoo = OyIbF7L6XB.OoooOoo(oooO0oO);
        if (OoooOoo != null) {
            do {
                if (HISPj7KHQ7.OooOo00(OoooOoo.o0000OO, false, new C8400OooooOO(oyIbF7L6XB, oooooOo, OoooOoo, obj), 1) == C8413o00o0O.o0000OO0) {
                    OoooOoo = OyIbF7L6XB.OoooOoo(OoooOoo);
                } else {
                    return;
                }
            } while (OoooOoo != null);
        }
        oyIbF7L6XB.OooOOO0(oyIbF7L6XB.OooOoo(oooooOo, obj));
    }

    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        OooO0o0((Throwable) obj);
        return Unit.INSTANCE;
    }
}
