package oOOO0O0O.oO0oo00O;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8240Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8357OooOOO;
import oOOO0O0O.oO0oOoO0.C8358OooOOO0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oOoO0.C8373OooOoo0;
import oOOO0O0O.oO0oOoO0.C8381Oooo0O0;
import oOOO0O0O.oO0oOoO0.o0Oo0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oo00O.SJowARcXwM  reason: case insensitive filesystem */
public final class C8578SJowARcXwM extends C8373OooOoo0 implements C8240Wja3o2vx62, C9872eyd3OXAZgV {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _reusableCancellableContinuation$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(C8578SJowARcXwM.class, Object.class, "_reusableCancellableContinuation$volatile");
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final eyd3OXAZgV o0000OOo;
    public Object o0000Oo = C8576OyIbF7L6XB.UNDEFINED;
    public final C9872eyd3OXAZgV o0000Oo0;
    public final Object o0000OoO;

    public C8578SJowARcXwM(eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV eyd3oxazgv2) {
        super(-1);
        this.o0000OOo = eyd3oxazgv;
        this.o0000Oo0 = eyd3oxazgv2;
        this.o0000OoO = kotlinx.coroutines.internal.eyd3OXAZgV.Wja3o2vx62(eyd3oxazgv2.getContext());
    }

    public final C8347OooO0O0 OooO0O0() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _reusableCancellableContinuation$volatile$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C8569OooOOOo oooOOOo = C8576OyIbF7L6XB.HISPj7KHQ7;
            if (obj == null) {
                _reusableCancellableContinuation$volatile$FU.set(this, oooOOOo);
                return null;
            } else if (obj instanceof C8347OooO0O0) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _reusableCancellableContinuation$volatile$FU;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, oooOOOo)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                    }
                }
                return (C8347OooO0O0) obj;
            } else if (obj != oooOOOo && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final boolean OooO0Oo() {
        return _reusableCancellableContinuation$volatile$FU.get(this) != null;
    }

    public final void OooO0o() {
        do {
        } while (_reusableCancellableContinuation$volatile$FU.get(this) == C8576OyIbF7L6XB.HISPj7KHQ7);
        Object obj = _reusableCancellableContinuation$volatile$FU.get(this);
        C8347OooO0O0 oooO0O0 = obj instanceof C8347OooO0O0 ? (C8347OooO0O0) obj : null;
        if (oooO0O0 != null) {
            oooO0O0.OooO0o();
        }
    }

    public final boolean OooO0o0(Throwable th) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _reusableCancellableContinuation$volatile$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C8569OooOOOo oooOOOo = C8576OyIbF7L6XB.HISPj7KHQ7;
            if (C8255OooO0o0.OooO0o(obj, oooOOOo)) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _reusableCancellableContinuation$volatile$FU;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, oooOOOo, th)) {
                    if (atomicReferenceFieldUpdater2.get(this) != oooOOOo) {
                    }
                }
                return true;
            } else if (obj instanceof Throwable) {
                return true;
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = _reusableCancellableContinuation$volatile$FU;
                while (!atomicReferenceFieldUpdater3.compareAndSet(this, obj, (Object) null)) {
                    if (atomicReferenceFieldUpdater3.get(this) != obj) {
                    }
                }
                return false;
            }
        }
    }

    public final Throwable OooO0oO(C8346OooO00o oooO00o) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _reusableCancellableContinuation$volatile$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            C8569OooOOOo oooOOOo = C8576OyIbF7L6XB.HISPj7KHQ7;
            if (obj == oooOOOo) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _reusableCancellableContinuation$volatile$FU;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, oooOOOo, oooO00o)) {
                        return null;
                    }
                    if (atomicReferenceFieldUpdater2.get(this) != oooOOOo) {
                    }
                }
            } else if (obj instanceof Throwable) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = _reusableCancellableContinuation$volatile$FU;
                while (!atomicReferenceFieldUpdater3.compareAndSet(this, obj, (Object) null)) {
                    if (atomicReferenceFieldUpdater3.get(this) != obj) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                }
                return (Throwable) obj;
            } else {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
    }

    public final Object OyIbF7L6XB() {
        Object obj = this.o0000Oo;
        this.o0000Oo = C8576OyIbF7L6XB.UNDEFINED;
        return obj;
    }

    public final void Wja3o2vx62(Object obj, CancellationException cancellationException) {
        if (obj instanceof C8357OooOOO) {
            ((C8357OooOOO) obj).Wja3o2vx62.invoke(cancellationException);
        }
    }

    public final C9872eyd3OXAZgV eyd3OXAZgV() {
        return this;
    }

    public final C8240Wja3o2vx62 getCallerFrame() {
        C9872eyd3OXAZgV eyd3oxazgv = this.o0000Oo0;
        if (eyd3oxazgv instanceof C8240Wja3o2vx62) {
            return (C8240Wja3o2vx62) eyd3oxazgv;
        }
        return null;
    }

    public final C9869SJowARcXwM getContext() {
        return this.o0000Oo0.getContext();
    }

    public final void resumeWith(Object obj) {
        C9869SJowARcXwM context;
        Object eyd3OXAZgV;
        C9872eyd3OXAZgV eyd3oxazgv = this.o0000Oo0;
        C9869SJowARcXwM context2 = eyd3oxazgv.getContext();
        Throwable r2 = Result.m4394exceptionOrNullimpl(obj);
        Object oooOOO0 = r2 == null ? obj : new C8358OooOOO0(false, r2);
        eyd3OXAZgV eyd3oxazgv2 = this.o0000OOo;
        if (eyd3oxazgv2.isDispatchNeeded(context2)) {
            this.o0000Oo = oooOOO0;
            this.o0000OOO = 0;
            eyd3oxazgv2.dispatch(context2, this);
            return;
        }
        C8381Oooo0O0 Wja3o2vx62 = o0Oo0oo.Wja3o2vx62();
        if (Wja3o2vx62.o000oOoO()) {
            this.o0000Oo = oooOOO0;
            this.o0000OOO = 0;
            Wja3o2vx62.OooOoOO(this);
            return;
        }
        Wja3o2vx62.OoooO00(true);
        try {
            context = eyd3oxazgv.getContext();
            eyd3OXAZgV = kotlinx.coroutines.internal.eyd3OXAZgV.eyd3OXAZgV(context, this.o0000OoO);
            eyd3oxazgv.resumeWith(obj);
            Unit unit = Unit.INSTANCE;
            kotlinx.coroutines.internal.eyd3OXAZgV.HISPj7KHQ7(context, eyd3OXAZgV);
            do {
            } while (Wja3o2vx62.o0O0O00());
        } catch (Throwable th) {
            Wja3o2vx62.OooO0O0(true);
            throw th;
        }
        Wja3o2vx62.OooO0O0(true);
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.o0000OOo + ", " + C8368OooOo0o.OooooOo(this.o0000Oo0) + ']';
    }
}
