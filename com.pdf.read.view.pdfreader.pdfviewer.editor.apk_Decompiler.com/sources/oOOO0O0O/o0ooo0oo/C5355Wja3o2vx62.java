package oOOO0O0O.o0Ooo0Oo;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o0OoooO0.C5475HISPj7KHQ7;
import oOOO0O0O.o0OoooO0.C5476Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.o0Ooo0Oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C5355Wja3o2vx62 implements C5475HISPj7KHQ7 {
    @NotNull
    private final Function1<C5355Wja3o2vx62, Unit> disposeAction;
    @NotNull
    private final C5475HISPj7KHQ7 listener;

    public C5355Wja3o2vx62(C5353HISPj7KHQ7 hISPj7KHQ7, Function1 function1) {
        this.listener = hISPj7KHQ7;
        this.disposeAction = function1;
    }

    public final void HISPj7KHQ7(C5476Wja3o2vx62 wja3o2vx62) {
        this.listener.HISPj7KHQ7(wja3o2vx62);
        int HISPj7KHQ7 = wja3o2vx62.HISPj7KHQ7();
        if (HISPj7KHQ7 == 0 || HISPj7KHQ7 == 11 || HISPj7KHQ7 == 5 || HISPj7KHQ7 == 6) {
            this.disposeAction.invoke(this);
        }
    }
}
