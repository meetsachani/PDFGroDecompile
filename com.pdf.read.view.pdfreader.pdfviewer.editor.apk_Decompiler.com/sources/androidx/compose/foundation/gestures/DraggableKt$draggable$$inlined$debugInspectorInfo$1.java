package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o0000Oo0.C1247Oooo0oo;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DraggableKt$draggable$$inlined$debugInspectorInfo$1 extends Lambda implements Function1<C1247Oooo0oo, Unit> {
    final /* synthetic */ Function1 $canDrag$inlined;
    final /* synthetic */ boolean $enabled$inlined;
    final /* synthetic */ C0933OooO0OO $interactionSource$inlined;
    final /* synthetic */ Function3 $onDragStarted$inlined;
    final /* synthetic */ Function3 $onDragStopped$inlined;
    final /* synthetic */ Orientation $orientation$inlined;
    final /* synthetic */ boolean $reverseDirection$inlined;
    final /* synthetic */ Function0 $startDragImmediately$inlined;
    final /* synthetic */ Function2 $stateFactory$inlined;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DraggableKt$draggable$$inlined$debugInspectorInfo$1(Function1 function1, Orientation orientation, boolean z, boolean z2, C0933OooO0OO oooO0OO, Function0 function0, Function3 function3, Function3 function32, Function2 function2) {
        super(1);
        this.$canDrag$inlined = function1;
        this.$orientation$inlined = orientation;
        this.$enabled$inlined = z;
        this.$reverseDirection$inlined = z2;
        this.$interactionSource$inlined = oooO0OO;
        this.$startDragImmediately$inlined = function0;
        this.$onDragStarted$inlined = function3;
        this.$onDragStopped$inlined = function32;
        this.$stateFactory$inlined = function2;
    }

    public final void invoke(C1247Oooo0oo oooo0oo) {
        C8255OooO0o0.OooOOO0(oooo0oo, "$this$null");
        throw null;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C2371HISPj7KHQ7.OooOo00(obj);
        invoke((C1247Oooo0oo) null);
        return Unit.INSTANCE;
    }
}
