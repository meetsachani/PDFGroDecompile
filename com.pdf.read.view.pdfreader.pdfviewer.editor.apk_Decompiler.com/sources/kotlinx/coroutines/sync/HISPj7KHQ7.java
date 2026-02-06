package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.o000000;
import oOOO0O0O.oO0oo00O.C8566OooOOO;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

public final class HISPj7KHQ7 implements C8346OooO00o, o000000 {
    public final Object o0000OO;
    public final C8347OooO0O0 o0000OO0;
    public final /* synthetic */ Wja3o2vx62 o0000OOO;

    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C8347OooO0O0 oooO0O0, Object obj) {
        this.o0000OOO = wja3o2vx62;
        this.o0000OO0 = oooO0O0;
        this.o0000OO = obj;
    }

    public final boolean DxDJysLV5r(Throwable th) {
        return this.o0000OO0.DxDJysLV5r(th);
    }

    public final void HISPj7KHQ7(C8566OooOOO oooOOO, int i) {
        this.o0000OO0.HISPj7KHQ7(oooOOO, i);
    }

    public final C8569OooOOOo OooO00o(Function1 function1, Object obj) {
        Wja3o2vx62 wja3o2vx62 = this.o0000OOO;
        MutexImpl$CancellableContinuationWithOwner$tryResume$token$1 mutexImpl$CancellableContinuationWithOwner$tryResume$token$1 = new MutexImpl$CancellableContinuationWithOwner$tryResume$token$1(wja3o2vx62, this);
        C8569OooOOOo OooOo = this.o0000OO0.OooOo(mutexImpl$CancellableContinuationWithOwner$tryResume$token$1, (Unit) obj);
        if (OooOo != null) {
            Wja3o2vx62.owner$volatile$FU.set(wja3o2vx62, this.o0000OO);
        }
        return OooOo;
    }

    public final C8569OooOOOo OooO0OO(Throwable th) {
        return this.o0000OO0.OooO0OO(th);
    }

    public final void OooOO0O(Function1 function1, Object obj) {
        AtomicReferenceFieldUpdater OooO0OO = Wja3o2vx62.owner$volatile$FU;
        Wja3o2vx62 wja3o2vx62 = this.o0000OOO;
        OooO0OO.set(wja3o2vx62, this.o0000OO);
        MutexImpl$CancellableContinuationWithOwner$resume$2 mutexImpl$CancellableContinuationWithOwner$resume$2 = new MutexImpl$CancellableContinuationWithOwner$resume$2(wja3o2vx62, this);
        this.o0000OO0.OooOO0O(mutexImpl$CancellableContinuationWithOwner$resume$2, (Unit) obj);
    }

    public final void OooOO0o(eyd3OXAZgV eyd3oxazgv, Object obj) {
        this.o0000OO0.OooOO0o(eyd3oxazgv, (Unit) obj);
    }

    public final void OooOoo0(Object obj) {
        this.o0000OO0.OooOoo0(obj);
    }

    public final void cWbN6pumKk(Function1 function1) {
        this.o0000OO0.cWbN6pumKk(function1);
    }

    public final C9869SJowARcXwM getContext() {
        return this.o0000OO0.getContext();
    }

    public final boolean isActive() {
        return this.o0000OO0.isActive();
    }

    public final void resumeWith(Object obj) {
        this.o0000OO0.resumeWith(obj);
    }
}
