package kotlinx.coroutines.internal;

import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.o0OOO0o;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oO0oo00O.C8575OooOo0O;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

public abstract class eyd3OXAZgV {
    public static final C8569OooOOOo HISPj7KHQ7 = new C8569OooOOOo("NO_THREAD_ELEMENTS");
    @NotNull
    private static final Function2<Object, C9868R7N8DF4OVS, Object> countAll = ThreadContextKt$countAll$1.INSTANCE;
    @NotNull
    private static final Function2<o0OOO0o, C9868R7N8DF4OVS, o0OOO0o> findOne = ThreadContextKt$findOne$1.INSTANCE;
    @NotNull
    private static final Function2<C8575OooOo0O, C9868R7N8DF4OVS, C8575OooOo0O> updateState = ThreadContextKt$updateState$1.INSTANCE;

    public static final void HISPj7KHQ7(C9869SJowARcXwM sJowARcXwM, Object obj) {
        if (obj != HISPj7KHQ7) {
            if (obj instanceof C8575OooOo0O) {
                ((C8575OooOo0O) obj).Wja3o2vx62(sJowARcXwM);
                return;
            }
            Object fold = sJowARcXwM.fold((Object) null, findOne);
            C8255OooO0o0.OooOO0O(fold, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
            ((o0OOO0o) fold).Oooo0o0(obj);
        }
    }

    public static final Object Wja3o2vx62(C9869SJowARcXwM sJowARcXwM) {
        Object fold = sJowARcXwM.fold(0, countAll);
        C8255OooO0o0.OooOO0(fold);
        return fold;
    }

    public static final Object eyd3OXAZgV(C9869SJowARcXwM sJowARcXwM, Object obj) {
        if (obj == null) {
            obj = Wja3o2vx62(sJowARcXwM);
        }
        return obj == 0 ? HISPj7KHQ7 : obj instanceof Integer ? sJowARcXwM.fold(new C8575OooOo0O(((Number) obj).intValue(), sJowARcXwM), updateState) : ((o0OOO0o) obj).OooOOO(sJowARcXwM);
    }
}
