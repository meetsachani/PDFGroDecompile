package com.moloco.sdk.internal.publisher;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.R7N8DF4OVS;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.C6926OooOo0o;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.OooO0OO;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.o0000Oo0.C1249OoooO0;
import oOOO0O0O.o000o0OO.C1612OooO0Oo;
import oOOO0O0O.oO0oO00o.C8207OooO0oO;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooOO0 implements C8510cWbN6pumKk {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ OooOO0(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        switch (this.o0000OO0) {
            case 0:
                Unit unit = (Unit) obj;
                ((C6888OooOO0o) this.o0000OO).o000Ooo.a();
                return Unit.INSTANCE;
            case 1:
                Unit unit2 = (Unit) obj;
                R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) this.o0000OO;
                if (r7n8df4ovs != null) {
                    r7n8df4ovs.a();
                }
                return Unit.INSTANCE;
            case 2:
                Unit unit3 = (Unit) obj;
                ((OooO0OO) this.o0000OO).a();
                return Unit.INSTANCE;
            case 3:
                Object OooO0Oo = ((C8529R7N8DF4OVS) ((C8524OooO0o0) this.o0000OO)).OooO0Oo(new C8207OooO0oO(((C8207OooO0oO) obj).HISPj7KHQ7()), eyd3oxazgv);
                return OooO0Oo == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0Oo : Unit.INSTANCE;
            case 4:
                Unit unit4 = (Unit) obj;
                R7N8DF4OVS adShowListener = ((C6926OooOo0o) this.o0000OO).getAdShowListener();
                if (adShowListener != null) {
                    adShowListener.a();
                }
                return Unit.INSTANCE;
            case 5:
                ((C1249OoooO0) this.o0000OO).eyd3OXAZgV(((Number) obj).floatValue());
                return Unit.INSTANCE;
            default:
                Unit unit5 = (Unit) obj;
                androidx.datastore.core.R7N8DF4OVS r7n8df4ovs2 = (androidx.datastore.core.R7N8DF4OVS) this.o0000OO;
                if (r7n8df4ovs2.inMemoryCache.HISPj7KHQ7() instanceof C1612OooO0Oo) {
                    return Unit.INSTANCE;
                }
                Object OooO00o = androidx.datastore.core.R7N8DF4OVS.OooO00o(r7n8df4ovs2, true, eyd3oxazgv);
                return OooO00o == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO00o : Unit.INSTANCE;
        }
    }
}
