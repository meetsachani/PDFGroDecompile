package androidx.compose.runtime;

import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C2995BsUTWEAMAI;
import oOOO0O0O.o00oO0o.Oooo0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class Wja3o2vx62 implements Oooo0 {
    /* access modifiers changed from: private */
    public List<C2995BsUTWEAMAI> awaiters = new ArrayList();
    private Throwable failureCause;
    /* access modifiers changed from: private */
    public final AtomicInt hasAwaitersUnlocked = new AtomicInt(0);
    /* access modifiers changed from: private */
    public final Object lock = new Object();
    private final Function0<Unit> onNewAwaiters;
    private List<C2995BsUTWEAMAI> spareList = new ArrayList();

    public Wja3o2vx62(Function0 function0) {
        this.onNewAwaiters = function0;
    }

    public final boolean BsUTWEAMAI() {
        return this.hasAwaitersUnlocked.get() != 0;
    }

    public final void R7N8DF4OVS(long j) {
        synchronized (this.lock) {
            try {
                List<C2995BsUTWEAMAI> list = this.awaiters;
                this.awaiters = this.spareList;
                this.spareList = list;
                this.hasAwaitersUnlocked.set(0);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    list.get(i).Wja3o2vx62(j);
                }
                list.clear();
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Object fold(Object obj, Function2 function2) {
        return HISPj7KHQ7.OooOOO0(this, obj, function2);
    }

    public final C9868R7N8DF4OVS get(C9871cWbN6pumKk cwbn6pumkk) {
        return HISPj7KHQ7.OooOOO(this, cwbn6pumkk);
    }

    public final C9869SJowARcXwM minusKey(C9871cWbN6pumKk cwbn6pumkk) {
        return HISPj7KHQ7.OooOo0O(this, cwbn6pumkk);
    }

    public final Object o0Oo0oo(Function1 function1, C9872eyd3OXAZgV eyd3oxazgv) {
        Function0<Unit> function0;
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        C2995BsUTWEAMAI bsUTWEAMAI = new C2995BsUTWEAMAI(function1, oooO0O0);
        synchronized (this.lock) {
            Throwable th = this.failureCause;
            if (th != null) {
                oooO0O0.resumeWith(Result.m4391constructorimpl(kotlin.Wja3o2vx62.HISPj7KHQ7(th)));
            } else {
                boolean isEmpty = this.awaiters.isEmpty();
                boolean z = !isEmpty;
                this.awaiters.add(bsUTWEAMAI);
                if (!z) {
                    this.hasAwaitersUnlocked.set(1);
                }
                oooO0O0.cWbN6pumKk(new BroadcastFrameClock$withFrameNanos$2$1(this, bsUTWEAMAI));
                if (isEmpty && (function0 = this.onNewAwaiters) != null) {
                    try {
                        function0.invoke();
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }
        Object OooO = oooO0O0.OooO();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return OooO;
    }

    public final C9869SJowARcXwM plus(C9869SJowARcXwM sJowARcXwM) {
        return HISPj7KHQ7.OooOo0o(sJowARcXwM, this);
    }
}
