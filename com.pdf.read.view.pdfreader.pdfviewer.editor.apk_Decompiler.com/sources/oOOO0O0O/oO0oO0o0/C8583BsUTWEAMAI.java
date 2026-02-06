package oOOO0O0O.oO0oo0O0;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.selects.Wja3o2vx62;
import kotlinx.coroutines.selects.eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oo00O.C8566OooOOO;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oo0O0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8583BsUTWEAMAI {
    public final /* synthetic */ Wja3o2vx62 BsUTWEAMAI;
    public int DxDJysLV5r = -1;
    public final Object HISPj7KHQ7;
    public final Function3 Wja3o2vx62;
    @NotNull
    private final Object block;
    public Object eyd3OXAZgV;
    @Nullable
    private final Object param;
    @NotNull
    private final Function3<Object, Object, Object, Object> processResFunc;
    @NotNull
    private final Function3<Object, C8586R7N8DF4OVS, Object, Unit> regFunc;

    public C8583BsUTWEAMAI(Wja3o2vx62 wja3o2vx62, Object obj, Function3 function3, Function3 function32, C8569OooOOOo oooOOOo, SuspendLambda suspendLambda, Function3 function33) {
        this.BsUTWEAMAI = wja3o2vx62;
        this.HISPj7KHQ7 = obj;
        this.regFunc = function3;
        this.processResFunc = function32;
        this.param = oooOOOo;
        this.block = suspendLambda;
        this.Wja3o2vx62 = function33;
    }

    public final boolean BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        this.regFunc.invoke(this.HISPj7KHQ7, wja3o2vx62, this.param);
        return wja3o2vx62.internalResult == eyd3OXAZgV.NO_RESULT;
    }

    public final Object DxDJysLV5r(Object obj) {
        return this.processResFunc.invoke(this.HISPj7KHQ7, this.param, obj);
    }

    public final Function1 HISPj7KHQ7(Object obj, C8586R7N8DF4OVS r7n8df4ovs) {
        Function3 function3 = this.Wja3o2vx62;
        if (function3 != null) {
            return (Function1) function3.invoke(r7n8df4ovs, this.param, obj);
        }
        return null;
    }

    public final void Wja3o2vx62() {
        Object obj = this.eyd3OXAZgV;
        if (obj instanceof C8566OooOOO) {
            ((C8566OooOOO) obj).OooO0O0(this.DxDJysLV5r, this.BsUTWEAMAI.getContext());
            return;
        }
        C8378Oooo000 oooo000 = obj instanceof C8378Oooo000 ? (C8378Oooo000) obj : null;
        if (oooo000 != null) {
            oooo000.dispose();
        }
    }

    public final Object eyd3OXAZgV(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        Object obj2 = this.block;
        if (this.param == eyd3OXAZgV.R7N8DF4OVS()) {
            C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((Function1) obj2).invoke(eyd3oxazgv);
        }
        C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
        return ((Function2) obj2).invoke(obj, eyd3oxazgv);
    }
}
