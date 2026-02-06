package oOOO0O0O.o00OoOO0;

import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00OO0o.C2264OooO0o0;
import oOOO0O0O.oOo00OoO.C9863BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9871cWbN6pumKk;

/* renamed from: oOOO0O0O.o00OoOO0.Oooo00o  reason: case insensitive filesystem */
public final class C2487Oooo00o implements C9868R7N8DF4OVS {
    public static final C2264OooO0o0 o0000OO0 = new C2264OooO0o0(6);
    private final AtomicInteger referenceCount = new AtomicInteger(0);
    private final C9863BsUTWEAMAI transactionDispatcher;

    public C2487Oooo00o(C9863BsUTWEAMAI bsUTWEAMAI) {
        this.transactionDispatcher = bsUTWEAMAI;
    }

    public final void DxDJysLV5r() {
        if (this.referenceCount.decrementAndGet() < 0) {
            throw new IllegalStateException("Transaction was never started or was already released.");
        }
    }

    public final void HISPj7KHQ7() {
        this.referenceCount.incrementAndGet();
    }

    public final C9863BsUTWEAMAI eyd3OXAZgV() {
        return this.transactionDispatcher;
    }

    public final Object fold(Object obj, Function2 function2) {
        return HISPj7KHQ7.OooOOO0(this, obj, function2);
    }

    public final C9868R7N8DF4OVS get(C9871cWbN6pumKk cwbn6pumkk) {
        return HISPj7KHQ7.OooOOO(this, cwbn6pumkk);
    }

    public final C9871cWbN6pumKk getKey() {
        return o0000OO0;
    }

    public final C9869SJowARcXwM minusKey(C9871cWbN6pumKk cwbn6pumkk) {
        return HISPj7KHQ7.OooOo0O(this, cwbn6pumkk);
    }

    public final C9869SJowARcXwM plus(C9869SJowARcXwM sJowARcXwM) {
        return HISPj7KHQ7.OooOo0o(sJowARcXwM, this);
    }
}
