package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.o000000;
import oOOO0O0O.oO0oo00O.C8552DxDJysLV5r;
import oOOO0O0O.oO0oo00O.C8553HISPj7KHQ7;
import oOOO0O0O.oO0oo00O.C8566OooOOO;
import oOOO0O0O.oO0oo00O.C8569OooOOOo;
import oOOO0O0O.oO0oo0O0.C8586R7N8DF4OVS;
import oOOO0O0O.oO0oo0OO.C8591BsUTWEAMAI;
import oOOO0O0O.oO0oo0OO.C8592DxDJysLV5r;
import oOOO0O0O.oO0oo0OO.C8594R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;

public class eyd3OXAZgV implements C8592DxDJysLV5r {
    private static final /* synthetic */ AtomicIntegerFieldUpdater _availablePermits$volatile$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater deqIdx$volatile$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater enqIdx$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater head$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater tail$volatile$FU;
    private volatile /* synthetic */ int _availablePermits$volatile;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    @NotNull
    private final Function1<Throwable, Unit> onCancellationRelease;
    private final int permits;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Class<eyd3OXAZgV> cls = eyd3OXAZgV.class;
        Class<Object> cls2 = Object.class;
        head$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "head$volatile");
        deqIdx$volatile$FU = AtomicLongFieldUpdater.newUpdater(cls, "deqIdx$volatile");
        tail$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "tail$volatile");
        enqIdx$volatile$FU = AtomicLongFieldUpdater.newUpdater(cls, "enqIdx$volatile");
        _availablePermits$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "_availablePermits$volatile");
    }

    public eyd3OXAZgV(int i, int i2) {
        this.permits = i;
        if (i <= 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Semaphore should have at least 1 permit, but had ").toString());
        } else if (i2 < 0 || i2 > i) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "The number of acquired permits should be in 0..").toString());
        } else {
            C8594R7N8DF4OVS r7n8df4ovs = new C8594R7N8DF4OVS(0, (C8594R7N8DF4OVS) null, 2);
            this.head$volatile = r7n8df4ovs;
            this.tail$volatile = r7n8df4ovs;
            this._availablePermits$volatile = i - i2;
            this.onCancellationRelease = new SemaphoreImpl$onCancellationRelease$1(this);
        }
    }

    public final void BsUTWEAMAI(C8346OooO00o oooO00o) {
        while (cWbN6pumKk() <= 0) {
            if (R7N8DF4OVS((o000000) oooO00o)) {
                return;
            }
        }
        oooO00o.OooOO0O(this.onCancellationRelease, Unit.INSTANCE);
    }

    public final Object HISPj7KHQ7(ContinuationImpl continuationImpl) {
        if (cWbN6pumKk() > 0) {
            return Unit.INSTANCE;
        }
        C8347OooO0O0 Oooo000 = C8275HISPj7KHQ7.Oooo000(C8275HISPj7KHQ7.Oooo0o0(continuationImpl));
        try {
            if (!R7N8DF4OVS(Oooo000)) {
                BsUTWEAMAI(Oooo000);
            }
            Object OooO = Oooo000.OooO();
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (OooO != coroutineSingletons) {
                OooO = Unit.INSTANCE;
            }
            return OooO == coroutineSingletons ? OooO : Unit.INSTANCE;
        } catch (Throwable th) {
            Oooo000.OooOo00();
            throw th;
        }
    }

    public final void OooO00o() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        int i2;
        Object eyd3OXAZgV;
        boolean z;
        do {
            int andIncrement = _availablePermits$volatile$FU.getAndIncrement(this);
            if (andIncrement >= this.permits) {
                do {
                    atomicIntegerFieldUpdater = _availablePermits$volatile$FU;
                    i = atomicIntegerFieldUpdater.get(this);
                    i2 = this.permits;
                    if (i <= i2 || atomicIntegerFieldUpdater.compareAndSet(this, i, i2)) {
                    }
                    atomicIntegerFieldUpdater = _availablePermits$volatile$FU;
                    i = atomicIntegerFieldUpdater.get(this);
                    i2 = this.permits;
                    break;
                } while (atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
                throw new IllegalStateException(("The number of released permits cannot be greater than " + this.permits).toString());
            } else if (andIncrement < 0) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = head$volatile$FU;
                C8594R7N8DF4OVS r7n8df4ovs = (C8594R7N8DF4OVS) atomicReferenceFieldUpdater.get(this);
                long andIncrement2 = deqIdx$volatile$FU.getAndIncrement(this);
                long BsUTWEAMAI = andIncrement2 / ((long) C8591BsUTWEAMAI.SEGMENT_SIZE);
                SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
                while (true) {
                    eyd3OXAZgV = C8552DxDJysLV5r.eyd3OXAZgV(r7n8df4ovs, BsUTWEAMAI, semaphoreImpl$tryResumeNextFromQueue$createNewSegment$1);
                    if (C8553HISPj7KHQ7.DxDJysLV5r(eyd3OXAZgV)) {
                        break;
                    }
                    C8566OooOOO Wja3o2vx62 = C8553HISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV);
                    while (true) {
                        C8566OooOOO oooOOO = (C8566OooOOO) atomicReferenceFieldUpdater.get(this);
                        if (oooOOO.o0000OO0 >= Wja3o2vx62.o0000OO0) {
                            break;
                        } else if (Wja3o2vx62.OooO0Oo()) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, oooOOO, Wja3o2vx62)) {
                                if (atomicReferenceFieldUpdater.get(this) != oooOOO) {
                                    if (Wja3o2vx62.OyIbF7L6XB()) {
                                        Wja3o2vx62.cWbN6pumKk();
                                    }
                                }
                            }
                            if (oooOOO.OyIbF7L6XB()) {
                                oooOOO.cWbN6pumKk();
                            }
                        }
                    }
                }
                C8594R7N8DF4OVS r7n8df4ovs2 = (C8594R7N8DF4OVS) C8553HISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV);
                r7n8df4ovs2.Wja3o2vx62();
                int i3 = (r7n8df4ovs2.o0000OO0 > BsUTWEAMAI ? 1 : (r7n8df4ovs2.o0000OO0 == BsUTWEAMAI ? 0 : -1));
                z = false;
                if (i3 <= 0) {
                    int BsUTWEAMAI2 = (int) (andIncrement2 % ((long) C8591BsUTWEAMAI.SEGMENT_SIZE));
                    Object andSet = r7n8df4ovs2.OooO0o0().getAndSet(BsUTWEAMAI2, C8591BsUTWEAMAI.PERMIT);
                    if (andSet == null) {
                        int eyd3OXAZgV2 = C8591BsUTWEAMAI.MAX_SPIN_CYCLES;
                        int i4 = 0;
                        while (true) {
                            if (i4 >= eyd3OXAZgV2) {
                                C8569OooOOOo DxDJysLV5r = C8591BsUTWEAMAI.PERMIT;
                                C8569OooOOOo HISPj7KHQ7 = C8591BsUTWEAMAI.BROKEN;
                                AtomicReferenceArray OooO0o0 = r7n8df4ovs2.OooO0o0();
                                while (true) {
                                    if (!OooO0o0.compareAndSet(BsUTWEAMAI2, DxDJysLV5r, HISPj7KHQ7)) {
                                        if (OooO0o0.get(BsUTWEAMAI2) != DxDJysLV5r) {
                                            break;
                                        }
                                    } else {
                                        z = true;
                                        break;
                                    }
                                }
                                z = !z;
                                continue;
                            } else if (r7n8df4ovs2.OooO0o0().get(BsUTWEAMAI2) == C8591BsUTWEAMAI.TAKEN) {
                                break;
                            } else {
                                i4++;
                            }
                        }
                    } else if (andSet == C8591BsUTWEAMAI.CANCELLED) {
                        continue;
                    } else if (andSet instanceof C8346OooO00o) {
                        C8346OooO00o oooO00o = (C8346OooO00o) andSet;
                        C8569OooOOOo OooO00o = oooO00o.OooO00o(this.onCancellationRelease, Unit.INSTANCE);
                        if (OooO00o != null) {
                            oooO00o.OooOoo0(OooO00o);
                        } else {
                            continue;
                        }
                    } else if (andSet instanceof C8586R7N8DF4OVS) {
                        z = ((C8586R7N8DF4OVS) andSet).DxDJysLV5r(this, Unit.INSTANCE);
                        continue;
                    } else {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    z = true;
                    continue;
                }
            } else {
                return;
            }
        } while (!z);
    }

    public final boolean OooO0O0() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        int i2;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = _availablePermits$volatile$FU;
            int i3 = atomicIntegerFieldUpdater2.get(this);
            if (i3 > this.permits) {
                do {
                    atomicIntegerFieldUpdater = _availablePermits$volatile$FU;
                    i = atomicIntegerFieldUpdater.get(this);
                    i2 = this.permits;
                    if (i <= i2) {
                        break;
                    }
                } while (atomicIntegerFieldUpdater.compareAndSet(this, i, i2));
            } else if (i3 <= 0) {
                return false;
            } else {
                if (atomicIntegerFieldUpdater2.compareAndSet(this, i3, i3 - 1)) {
                    return true;
                }
            }
        }
    }

    public final boolean R7N8DF4OVS(o000000 o000000) {
        Object eyd3OXAZgV;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = tail$volatile$FU;
        C8594R7N8DF4OVS r7n8df4ovs = (C8594R7N8DF4OVS) atomicReferenceFieldUpdater.get(this);
        long andIncrement = enqIdx$volatile$FU.getAndIncrement(this);
        SemaphoreImpl$addAcquireToQueue$createNewSegment$1 semaphoreImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
        long BsUTWEAMAI = andIncrement / ((long) C8591BsUTWEAMAI.SEGMENT_SIZE);
        loop0:
        while (true) {
            eyd3OXAZgV = C8552DxDJysLV5r.eyd3OXAZgV(r7n8df4ovs, BsUTWEAMAI, semaphoreImpl$addAcquireToQueue$createNewSegment$1);
            if (C8553HISPj7KHQ7.DxDJysLV5r(eyd3OXAZgV)) {
                break;
            }
            C8566OooOOO Wja3o2vx62 = C8553HISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV);
            while (true) {
                C8566OooOOO oooOOO = (C8566OooOOO) atomicReferenceFieldUpdater.get(this);
                if (oooOOO.o0000OO0 >= Wja3o2vx62.o0000OO0) {
                    break loop0;
                } else if (Wja3o2vx62.OooO0Oo()) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, oooOOO, Wja3o2vx62)) {
                        if (atomicReferenceFieldUpdater.get(this) != oooOOO) {
                            if (Wja3o2vx62.OyIbF7L6XB()) {
                                Wja3o2vx62.cWbN6pumKk();
                            }
                        }
                    }
                    if (oooOOO.OyIbF7L6XB()) {
                        oooOOO.cWbN6pumKk();
                    }
                }
            }
        }
        C8594R7N8DF4OVS r7n8df4ovs2 = (C8594R7N8DF4OVS) C8553HISPj7KHQ7.Wja3o2vx62(eyd3OXAZgV);
        int BsUTWEAMAI2 = (int) (andIncrement % ((long) C8591BsUTWEAMAI.SEGMENT_SIZE));
        AtomicReferenceArray OooO0o0 = r7n8df4ovs2.OooO0o0();
        while (!OooO0o0.compareAndSet(BsUTWEAMAI2, (Object) null, o000000)) {
            if (OooO0o0.get(BsUTWEAMAI2) != null) {
                C8569OooOOOo DxDJysLV5r = C8591BsUTWEAMAI.PERMIT;
                C8569OooOOOo R7N8DF4OVS = C8591BsUTWEAMAI.TAKEN;
                AtomicReferenceArray OooO0o02 = r7n8df4ovs2.OooO0o0();
                while (!OooO0o02.compareAndSet(BsUTWEAMAI2, DxDJysLV5r, R7N8DF4OVS)) {
                    if (OooO0o02.get(BsUTWEAMAI2) != DxDJysLV5r) {
                        return false;
                    }
                }
                if (o000000 instanceof C8346OooO00o) {
                    ((C8346OooO00o) o000000).OooOO0O(this.onCancellationRelease, Unit.INSTANCE);
                } else if (o000000 instanceof C8586R7N8DF4OVS) {
                    ((C8586R7N8DF4OVS) o000000).eyd3OXAZgV(Unit.INSTANCE);
                } else {
                    throw new IllegalStateException(("unexpected: " + o000000).toString());
                }
                return true;
            }
        }
        o000000.HISPj7KHQ7(r7n8df4ovs2, BsUTWEAMAI2);
        return true;
    }

    public final int SJowARcXwM() {
        return Math.max(_availablePermits$volatile$FU.get(this), 0);
    }

    public final int cWbN6pumKk() {
        int andDecrement;
        do {
            andDecrement = _availablePermits$volatile$FU.getAndDecrement(this);
        } while (andDecrement > this.permits);
        return andDecrement;
    }
}
