package androidx.compose.material;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo.C2567OooOoO0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

public final class DrawerKt$ModalDrawer$1$2$3$1 extends Lambda implements Function0<Float> {
    final /* synthetic */ C2567OooOoO0 $drawerState;
    final /* synthetic */ float $maxValue;
    final /* synthetic */ float $minValue;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DrawerKt$ModalDrawer$1$2$3$1(float f, float f2, C2567OooOoO0 oooOoO0) {
        super(0);
        this.$minValue = f;
        this.$maxValue = f2;
        this.$drawerState = oooOoO0;
    }

    public final Float invoke() {
        float f = this.$minValue;
        float f2 = this.$maxValue;
        float floatValue = ((Number) this.$drawerState.eyd3OXAZgV().getValue()).floatValue();
        int i = C0308OooOOOo.HISPj7KHQ7;
        return Float.valueOf(C6676OooO0o.Oooo((floatValue - f) / (f2 - f), 0.0f, 1.0f));
    }
}
