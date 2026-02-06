package oOOO0O0O.oO0oOoo0;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.C7031OooOo0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoo.C8437HISPj7KHQ7;
import oOOO0O0O.oO0oOoo.C8440Wja3o2vx62;
import oOOO0O0O.oO0oOoo.C8441eyd3OXAZgV;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.oO0oOoo0.Oooooo  reason: case insensitive filesystem */
public final class C8502Oooooo extends C8441eyd3OXAZgV {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _state$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(C8502Oooooo.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    public final boolean BsUTWEAMAI() {
        Object andSet = _state$volatile$FU.getAndSet(this, C8503Oooooo0.NONE);
        C8255OooO0o0.OooOO0(andSet);
        return andSet == C8503Oooooo0.PENDING;
    }

    public final void DxDJysLV5r() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null && obj != C8503Oooooo0.PENDING) {
                if (obj == C8503Oooooo0.NONE) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _state$volatile$FU;
                    C8569OooOOOo eyd3OXAZgV = C8503Oooooo0.PENDING;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, eyd3OXAZgV)) {
                        if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        }
                    }
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = _state$volatile$FU;
                C8569OooOOOo Wja3o2vx62 = C8503Oooooo0.NONE;
                while (!atomicReferenceFieldUpdater3.compareAndSet(this, obj, Wja3o2vx62)) {
                    if (atomicReferenceFieldUpdater3.get(this) != obj) {
                    }
                }
                ((C8347OooO0O0) obj).resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
                return;
            }
            return;
        }
    }

    public final boolean HISPj7KHQ7(C8437HISPj7KHQ7 hISPj7KHQ7) {
        C7031OooOo0o oooOo0o = (C7031OooOo0o) hISPj7KHQ7;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        if (atomicReferenceFieldUpdater.get(this) != null) {
            return false;
        }
        atomicReferenceFieldUpdater.set(this, C8503Oooooo0.NONE);
        return true;
    }

    public final C9872eyd3OXAZgV[] Wja3o2vx62(C8437HISPj7KHQ7 hISPj7KHQ7) {
        C7031OooOo0o oooOo0o = (C7031OooOo0o) hISPj7KHQ7;
        _state$volatile$FU.set(this, (Object) null);
        return C8440Wja3o2vx62.HISPj7KHQ7;
    }

    public final Object eyd3OXAZgV(C9872eyd3OXAZgV eyd3oxazgv) {
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O0.OooOO0();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _state$volatile$FU;
        C8569OooOOOo Wja3o2vx62 = C8503Oooooo0.NONE;
        while (true) {
            if (!atomicReferenceFieldUpdater.compareAndSet(this, Wja3o2vx62, oooO0O0)) {
                if (atomicReferenceFieldUpdater.get(this) != Wja3o2vx62) {
                    oooO0O0.resumeWith(Result.m4391constructorimpl(Unit.INSTANCE));
                    break;
                }
            } else {
                break;
            }
        }
        Object OooO = oooO0O0.OooO();
        return OooO == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO : Unit.INSTANCE;
    }
}
