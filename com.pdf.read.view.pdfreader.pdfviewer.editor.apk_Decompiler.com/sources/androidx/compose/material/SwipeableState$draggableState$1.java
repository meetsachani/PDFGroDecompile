package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo.C2589OoooOOO;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

final class SwipeableState$draggableState$1 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ C0333OoooO00 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SwipeableState$draggableState$1(C0333OoooO00 ooooO00) {
        super(1);
        this.this$0 = ooooO00;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        float floatValue = ((Number) this.this$0.absoluteOffset.getValue()).floatValue() + f;
        float Oooo = C6676OooO0o.Oooo(floatValue, this.this$0.OooO0oO(), this.this$0.OooO0o());
        float f2 = floatValue - Oooo;
        C2589OoooOOO OooO = this.this$0.OooO();
        this.this$0.offsetState.setValue(Float.valueOf(Oooo + (OooO != null ? OooO.HISPj7KHQ7(f2) : 0.0f)));
        this.this$0.overflowState.setValue(Float.valueOf(f2));
        this.this$0.absoluteOffset.setValue(Float.valueOf(floatValue));
    }
}
