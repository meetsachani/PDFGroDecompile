package oOOO0O0O.oO0oOoo;

import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.internal.eyd3OXAZgV;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oOoo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8440Wja3o2vx62 {
    public static final C8569OooOOOo DxDJysLV5r = new C8569OooOOOo("DONE");
    public static final C9872eyd3OXAZgV[] HISPj7KHQ7 = new C9872eyd3OXAZgV[0];
    public static final C8569OooOOOo Wja3o2vx62 = new C8569OooOOOo("NULL");
    public static final C8569OooOOOo eyd3OXAZgV = new C8569OooOOOo("UNINITIALIZED");

    public static /* synthetic */ C8507R7N8DF4OVS HISPj7KHQ7(SJowARcXwM sJowARcXwM, C9869SJowARcXwM sJowARcXwM2, int i, BufferOverflow bufferOverflow, int i2) {
        if ((i2 & 1) != 0) {
            sJowARcXwM2 = EmptyCoroutineContext.INSTANCE;
        }
        if ((i2 & 2) != 0) {
            i = -3;
        }
        if ((i2 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return sJowARcXwM.Wja3o2vx62(sJowARcXwM2, i, bufferOverflow);
    }

    /* JADX INFO: finally extract failed */
    public static final Object Wja3o2vx62(C9869SJowARcXwM sJowARcXwM, Object obj, Object obj2, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        Object obj3;
        Object eyd3OXAZgV2 = eyd3OXAZgV.eyd3OXAZgV(sJowARcXwM, obj2);
        try {
            C8438OooO0Oo oooO0Oo = new C8438OooO0Oo(eyd3oxazgv, sJowARcXwM);
            if (!(function2 instanceof BaseContinuationImpl)) {
                obj3 = C8275HISPj7KHQ7.OoooOOO(function2, obj, oooO0Oo);
            } else {
                C8259OooOO0O.OooO0OO(2, function2);
                obj3 = function2.invoke(obj, oooO0Oo);
            }
            eyd3OXAZgV.HISPj7KHQ7(sJowARcXwM, eyd3OXAZgV2);
            if (obj3 == CoroutineSingletons.COROUTINE_SUSPENDED) {
                HISPj7KHQ7.OooOo(eyd3oxazgv);
            }
            return obj3;
        } catch (Throwable th) {
            eyd3OXAZgV.HISPj7KHQ7(sJowARcXwM, eyd3OXAZgV2);
            throw th;
        }
    }
}
