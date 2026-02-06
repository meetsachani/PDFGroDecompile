package retrofit2;

import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oo0Oo.C8598Wja3o2vx62;
import oOOO0O0O.oOOOOo0o.BsUTWEAMAI;
import oOOO0O0O.oOOOOo0o.C9265OooO0o0;
import oOOO0O0O.oOOOOo0o.C9288Oooo0o;
import oOOO0O0O.oOOOOo0o.C9300eyd3OXAZgV;
import oOOO0O0O.oOOOOo0o.OooO;
import oOOO0O0O.oOOOOo0o.OooOOO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import okhttp3.Call;

public final class HISPj7KHQ7 extends OooO {
    private final BsUTWEAMAI callAdapter;
    private final boolean isNullable = false;

    public HISPj7KHQ7(C9288Oooo0o oooo0o, Call.Factory factory, C9265OooO0o0 oooO0o0, BsUTWEAMAI bsUTWEAMAI) {
        super(oooo0o, factory, oooO0o0);
        this.callAdapter = bsUTWEAMAI;
    }

    public final Object eyd3OXAZgV(OooOOO oooOOO, Object[] objArr) {
        C9300eyd3OXAZgV eyd3oxazgv = (C9300eyd3OXAZgV) this.callAdapter.OooO0oo(oooOOO);
        C9872eyd3OXAZgV eyd3oxazgv2 = objArr[objArr.length - 1];
        try {
            if (this.isNullable) {
                C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv2));
                oooO0O0.cWbN6pumKk(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$2(eyd3oxazgv));
                eyd3oxazgv.Oooo000(new C8598Wja3o2vx62(oooO0O0, 2));
                Object OooO = oooO0O0.OooO();
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return OooO;
            }
            C8347OooO0O0 oooO0O02 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv2));
            oooO0O02.cWbN6pumKk(new KotlinExtensions$await$$inlined$suspendCancellableCoroutine$lambda$1(eyd3oxazgv));
            eyd3oxazgv.Oooo000(new C8598Wja3o2vx62(oooO0O02, 1));
            Object OooO2 = oooO0O02.OooO();
            CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
            return OooO2;
        } catch (Exception e) {
            return eyd3OXAZgV.HISPj7KHQ7(e, eyd3oxazgv2);
        }
    }
}
