package oOOO0O0O.o0000oo0;

import androidx.compose.ui.text.input.DxDJysLV5r;
import androidx.compose.ui.text.input.Wja3o2vx62;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oo0.OooOOO  reason: case insensitive filesystem */
public final class C1382OooOOO {
    private final AtomicReference<C1384OooOOOO> _currentInputSession = new AtomicReference<>((Object) null);
    private final C1370OooO platformTextInputService;

    public C1382OooOOO(C1370OooO oooO) {
        C8255OooO0o0.OooOOO0(oooO, "platformTextInputService");
        this.platformTextInputService = oooO;
    }

    public final C1384OooOOOO HISPj7KHQ7() {
        return this._currentInputSession.get();
    }

    public final C1384OooOOOO Wja3o2vx62(Wja3o2vx62 wja3o2vx62, C1371OooO00o oooO00o, Function1 function1, Function1 function12) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "value");
        C8255OooO0o0.OooOOO0(oooO00o, "imeOptions");
        ((DxDJysLV5r) this.platformTextInputService).OyIbF7L6XB(wja3o2vx62, oooO00o, function1, function12);
        C1384OooOOOO oooOOOO = new C1384OooOOOO(this, this.platformTextInputService);
        this._currentInputSession.set(oooOOOO);
        return oooOOOO;
    }

    public final void eyd3OXAZgV(C1384OooOOOO oooOOOO) {
        C8255OooO0o0.OooOOO0(oooOOOO, "session");
        AtomicReference<C1384OooOOOO> atomicReference = this._currentInputSession;
        while (!atomicReference.compareAndSet(oooOOOO, (Object) null)) {
            if (atomicReference.get() != oooOOOO) {
                return;
            }
        }
        ((DxDJysLV5r) this.platformTextInputService).OooO00o();
    }
}
