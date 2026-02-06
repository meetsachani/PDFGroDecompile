package oOOO0O0O.oO0oOoo0;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.OyIbF7L6XB;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.cWbN6pumKk;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlinx.coroutines.flow.C7022OooO0oO;
import kotlinx.coroutines.flow.C7027OooOOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oOoo0.OooOOo0  reason: case insensitive filesystem */
public final class C8462OooOOo0 implements C8507R7N8DF4OVS {
    public final /* synthetic */ C8507R7N8DF4OVS o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Object o0000OOO;

    public /* synthetic */ C8462OooOOo0(C8507R7N8DF4OVS r7n8df4ovs, Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = r7n8df4ovs;
        this.o0000OOO = obj;
    }

    public final Object collect(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OO0) {
            case 0:
                Object collect = this.o0000OO.collect(new C7022OooO0oO(new Ref$BooleanRef(), cwbn6pumkk, (Function2) this.o0000OOO), eyd3oxazgv);
                return collect == CoroutineSingletons.COROUTINE_SUSPENDED ? collect : Unit.INSTANCE;
            case 1:
                Object collect2 = this.o0000OO.collect(new C7027OooOOo0((Function2) this.o0000OOO, cwbn6pumkk), eyd3oxazgv);
                return collect2 == CoroutineSingletons.COROUTINE_SUSPENDED ? collect2 : Unit.INSTANCE;
            default:
                Object collect3 = this.o0000OO.collect(new cWbN6pumKk(cwbn6pumkk, (OyIbF7L6XB) this.o0000OOO), eyd3oxazgv);
                return collect3 == CoroutineSingletons.COROUTINE_SUSPENDED ? collect3 : Unit.INSTANCE;
        }
    }
}
