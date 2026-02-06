package oOOO0O0O.OoooOoo;

import kotlin.jvm.functions.Function2;
import oOOO0O0O.Ooooo00.C0844OooOO0O;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOoo.OooOOOO  reason: case insensitive filesystem */
public final class C0819OooOOOO implements C0817OooOOO {
    private final boolean clip;
    private final Function2<C1488OyIbF7L6XB, C1488OyIbF7L6XB, C0844OooOO0O> sizeAnimationSpec;

    public C0819OooOOOO(boolean z, Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "sizeAnimationSpec");
        this.clip = z;
        this.sizeAnimationSpec = function2;
    }

    public final C0844OooOO0O HISPj7KHQ7(long j, long j2) {
        return this.sizeAnimationSpec.invoke(new C1488OyIbF7L6XB(j), new C1488OyIbF7L6XB(j2));
    }

    public final boolean Wja3o2vx62() {
        return this.clip;
    }
}
